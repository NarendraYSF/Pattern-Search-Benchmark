"""
Benchmark Comparison: Manual Algorithms vs Library Functions
============================================================
Membandingkan performa algoritma pencarian string buatan sendiri
dengan fungsi library bawaan Python.

Author: Pattern Search Benchmark
"""

import time
import random
import string
from typing import List, Dict, Callable, Tuple
from collections import defaultdict

# Import algoritma manual dari file sebelumnya
from pattern_search_algorithms import (
    naive_search,
    kmp_search,
    boyer_moore_search,
    rabin_karp_search,
    z_algorithm_search,
    horspool_search,
    sunday_search,
    bitap_search,
    two_way_search,
)

# Coba import matplotlib untuk visualisasi
try:
    import matplotlib.pyplot as plt
    MATPLOTLIB_AVAILABLE = True
except ImportError:
    MATPLOTLIB_AVAILABLE = False
    print("Note: matplotlib tidak tersedia. Visualisasi grafik dinonaktifkan.")
    print("Install dengan: pip install matplotlib\n")


# ============================================================================
# LIBRARY-BASED SEARCH FUNCTIONS
# ============================================================================

def python_find_search(text: str, pattern: str) -> List[int]:
    """
    Menggunakan str.find() bawaan Python.
    Implementasi: Kombinasi dari berbagai algoritma (biasanya Two-Way atau Boyer-Moore variant)
    """
    result = []
    start = 0
    while True:
        pos = text.find(pattern, start)
        if pos == -1:
            break
        result.append(pos)
        start = pos + 1
    return result


def python_index_search(text: str, pattern: str) -> List[int]:
    """
    Menggunakan str.index() bawaan Python (dengan exception handling).
    """
    result = []
    start = 0
    while True:
        try:
            pos = text.index(pattern, start)
            result.append(pos)
            start = pos + 1
        except ValueError:
            break
    return result


def python_in_search(text: str, pattern: str) -> List[int]:
    """
    Menggunakan operator 'in' dengan slicing untuk menemukan semua posisi.
    """
    result = []
    n = len(text)
    m = len(pattern)
    for i in range(n - m + 1):
        if text[i:i+m] == pattern:
            result.append(i)
    return result


def python_count_search(text: str, pattern: str) -> List[int]:
    """
    Menggunakan str.count() untuk menghitung, lalu str.find() untuk posisi.
    (Demonstrasi penggunaan count)
    """
    # count() hanya menghitung non-overlapping occurrences
    # Untuk mendapatkan posisi, tetap gunakan find()
    return python_find_search(text, pattern)


import re

def regex_search(text: str, pattern: str) -> List[int]:
    """
    Menggunakan modul re (Regular Expression) Python.
    Pattern di-escape untuk literal matching.
    """
    result = []
    escaped_pattern = re.escape(pattern)
    for match in re.finditer(f'(?={escaped_pattern})', text):
        result.append(match.start())
    return result


def regex_findall_search(text: str, pattern: str) -> List[int]:
    """
    Menggunakan re.findall() dengan lookahead untuk overlapping matches.
    """
    result = []
    escaped_pattern = re.escape(pattern)
    # Menggunakan lookahead untuk overlapping matches
    matches = re.finditer(f'(?={escaped_pattern})', text)
    result = [m.start() for m in matches]
    return result


# ============================================================================
# BENCHMARK UTILITIES
# ============================================================================

def generate_random_text(length: int, alphabet: str = string.ascii_uppercase) -> str:
    """Generate random text dengan panjang tertentu."""
    return ''.join(random.choices(alphabet, k=length))


def generate_pattern_from_text(text: str, pattern_length: int) -> str:
    """Generate pattern dari substring random dalam text."""
    if pattern_length > len(text):
        return text
    start = random.randint(0, len(text) - pattern_length)
    return text[start:start + pattern_length]


def generate_worst_case_text(length: int, char: str = 'A') -> str:
    """Generate worst case text (semua karakter sama)."""
    return char * length


def generate_worst_case_pattern(length: int, char: str = 'A', end_char: str = 'B') -> str:
    """Generate worst case pattern."""
    return char * (length - 1) + end_char


def measure_time(func: Callable, text: str, pattern: str, iterations: int = 10) -> float:
    """
    Mengukur waktu eksekusi rata-rata dalam milidetik.
    """
    total_time = 0
    for _ in range(iterations):
        start = time.perf_counter()
        func(text, pattern)
        end = time.perf_counter()
        total_time += (end - start)
    return (total_time / iterations) * 1000  # Convert to ms


def verify_results(text: str, pattern: str, functions: Dict[str, Callable]) -> bool:
    """
    Verifikasi bahwa semua fungsi menghasilkan hasil yang sama.
    """
    results = {}
    for name, func in functions.items():
        try:
            results[name] = sorted(func(text, pattern))
        except Exception as e:
            print(f"Error in {name}: {e}")
            results[name] = []
    
    reference = list(results.values())[0]
    all_same = all(r == reference for r in results.values())
    
    if not all_same:
        print("WARNING: Hasil berbeda!")
        for name, result in results.items():
            print(f"  {name}: {result[:5]}..." if len(result) > 5 else f"  {name}: {result}")
    
    return all_same


# ============================================================================
# BENCHMARK FUNCTIONS
# ============================================================================

def run_single_benchmark(
    text: str, 
    pattern: str, 
    iterations: int = 10
) -> Dict[str, float]:
    """
    Menjalankan benchmark untuk satu pasang text-pattern.
    """
    
    # Definisi semua algoritma yang akan dibenchmark
    manual_algorithms = {
        "Naive (Manual)": naive_search,
        "KMP (Manual)": kmp_search,
        "Boyer-Moore (Manual)": boyer_moore_search,
        "Rabin-Karp (Manual)": rabin_karp_search,
        "Z Algorithm (Manual)": z_algorithm_search,
        "Horspool (Manual)": horspool_search,
        "Sunday (Manual)": sunday_search,
        "Two-Way (Manual)": two_way_search,
    }
    
    # Bitap hanya untuk pattern pendek
    if len(pattern) <= 63:
        manual_algorithms["Bitap (Manual)"] = bitap_search
    
    library_functions = {
        "str.find() (Library)": python_find_search,
        "str.index() (Library)": python_index_search,
        "Slice comparison (Library)": python_in_search,
        "re.finditer() (Library)": regex_search,
    }
    
    all_functions = {**manual_algorithms, **library_functions}
    
    # Verifikasi hasil
    verify_results(text, pattern, all_functions)
    
    # Benchmark
    results = {}
    for name, func in all_functions.items():
        try:
            results[name] = measure_time(func, text, pattern, iterations)
        except Exception as e:
            print(f"Error benchmarking {name}: {e}")
            results[name] = float('inf')
    
    return results


def run_comprehensive_benchmark(iterations: int = 5) -> Dict[str, Dict[str, float]]:
    """
    Menjalankan benchmark komprehensif dengan berbagai skenario.
    """
    scenarios = {}
    
    # Scenario 1: Small text, short pattern
    print("\n📊 Scenario 1: Small text (1KB), short pattern (5 chars)")
    text1 = generate_random_text(1000)
    pattern1 = generate_pattern_from_text(text1, 5)
    scenarios["Small text (1KB)"] = run_single_benchmark(text1, pattern1, iterations)
    
    # Scenario 2: Medium text, medium pattern
    print("\n📊 Scenario 2: Medium text (10KB), medium pattern (10 chars)")
    text2 = generate_random_text(10000)
    pattern2 = generate_pattern_from_text(text2, 10)
    scenarios["Medium text (10KB)"] = run_single_benchmark(text2, pattern2, iterations)
    
    # Scenario 3: Large text, long pattern
    print("\n📊 Scenario 3: Large text (100KB), long pattern (20 chars)")
    text3 = generate_random_text(100000)
    pattern3 = generate_pattern_from_text(text3, 20)
    scenarios["Large text (100KB)"] = run_single_benchmark(text3, pattern3, iterations)
    
    # Scenario 4: Very large text
    print("\n📊 Scenario 4: Very large text (1MB), pattern (15 chars)")
    text4 = generate_random_text(1000000)
    pattern4 = generate_pattern_from_text(text4, 15)
    scenarios["Very large text (1MB)"] = run_single_benchmark(text4, pattern4, iterations)
    
    # Scenario 5: Worst case (repetitive text)
    print("\n📊 Scenario 5: Worst case - repetitive text (10KB)")
    text5 = generate_worst_case_text(10000)
    pattern5 = generate_worst_case_pattern(10)
    scenarios["Worst case (10KB)"] = run_single_benchmark(text5, pattern5, iterations)
    
    # Scenario 6: DNA-like sequence (4 character alphabet)
    print("\n📊 Scenario 6: DNA sequence (100KB), pattern (12 chars)")
    text6 = generate_random_text(100000, "ACGT")
    pattern6 = generate_pattern_from_text(text6, 12)
    scenarios["DNA sequence (100KB)"] = run_single_benchmark(text6, pattern6, iterations)
    
    # Scenario 7: Binary-like (2 character alphabet)
    print("\n📊 Scenario 7: Binary text (50KB), pattern (8 chars)")
    text7 = generate_random_text(50000, "01")
    pattern7 = generate_pattern_from_text(text7, 8)
    scenarios["Binary text (50KB)"] = run_single_benchmark(text7, pattern7, iterations)
    
    return scenarios


def print_results(results: Dict[str, float], title: str = "Benchmark Results"):
    """
    Menampilkan hasil benchmark dalam format tabel.
    """
    print(f"\n{'='*70}")
    print(f" {title}")
    print(f"{'='*70}")
    
    # Pisahkan manual dan library
    manual_results = {k: v for k, v in results.items() if "(Manual)" in k}
    library_results = {k: v for k, v in results.items() if "(Library)" in k}
    
    # Sort by time
    sorted_manual = sorted(manual_results.items(), key=lambda x: x[1])
    sorted_library = sorted(library_results.items(), key=lambda x: x[1])
    
    print("\n📘 MANUAL ALGORITHMS:")
    print("-" * 50)
    for name, time_ms in sorted_manual:
        bar = "█" * min(int(time_ms * 10), 30)
        print(f"  {name:30s} │ {time_ms:10.4f} ms │ {bar}")
    
    print("\n📗 LIBRARY FUNCTIONS:")
    print("-" * 50)
    for name, time_ms in sorted_library:
        bar = "█" * min(int(time_ms * 10), 30)
        print(f"  {name:30s} │ {time_ms:10.4f} ms │ {bar}")
    
    # Comparison
    fastest_manual = sorted_manual[0] if sorted_manual else ("N/A", float('inf'))
    fastest_library = sorted_library[0] if sorted_library else ("N/A", float('inf'))
    
    print("\n📈 COMPARISON:")
    print("-" * 50)
    print(f"  Fastest Manual:  {fastest_manual[0]} ({fastest_manual[1]:.4f} ms)")
    print(f"  Fastest Library: {fastest_library[0]} ({fastest_library[1]:.4f} ms)")
    
    if fastest_manual[1] < fastest_library[1]:
        speedup = fastest_library[1] / fastest_manual[1]
        print(f"\n  🏆 Manual algorithm is {speedup:.2f}x FASTER than library!")
    else:
        speedup = fastest_manual[1] / fastest_library[1]
        print(f"\n  🏆 Library function is {speedup:.2f}x FASTER than manual!")


def print_comprehensive_summary(scenarios: Dict[str, Dict[str, float]]):
    """
    Menampilkan ringkasan dari semua skenario.
    """
    print("\n")
    print("=" * 80)
    print(" COMPREHENSIVE BENCHMARK SUMMARY")
    print("=" * 80)
    
    # Collect wins
    manual_wins = 0
    library_wins = 0
    
    summary_data = []
    
    for scenario_name, results in scenarios.items():
        manual_results = {k: v for k, v in results.items() if "(Manual)" in k}
        library_results = {k: v for k, v in results.items() if "(Library)" in k}
        
        fastest_manual = min(manual_results.values()) if manual_results else float('inf')
        fastest_library = min(library_results.values()) if library_results else float('inf')
        
        fastest_manual_name = min(manual_results, key=manual_results.get) if manual_results else "N/A"
        fastest_library_name = min(library_results, key=library_results.get) if library_results else "N/A"
        
        if fastest_manual < fastest_library:
            winner = "MANUAL"
            manual_wins += 1
            speedup = fastest_library / fastest_manual
        else:
            winner = "LIBRARY"
            library_wins += 1
            speedup = fastest_manual / fastest_library
        
        summary_data.append({
            "scenario": scenario_name,
            "fastest_manual": fastest_manual_name.replace(" (Manual)", ""),
            "manual_time": fastest_manual,
            "fastest_library": fastest_library_name.replace(" (Library)", ""),
            "library_time": fastest_library,
            "winner": winner,
            "speedup": speedup
        })
    
    # Print table header
    print(f"\n{'Scenario':<25} │ {'Best Manual':<15} │ {'Best Library':<20} │ {'Winner':<10} │ {'Speedup':<10}")
    print("-" * 95)
    
    for data in summary_data:
        winner_emoji = "🔵" if data["winner"] == "MANUAL" else "🟢"
        print(f"{data['scenario']:<25} │ {data['fastest_manual']:<15} │ {data['fastest_library']:<20} │ {winner_emoji} {data['winner']:<7} │ {data['speedup']:.2f}x")
    
    print("-" * 95)
    print(f"\n📊 FINAL SCORE:")
    print(f"   🔵 Manual Algorithms: {manual_wins} wins")
    print(f"   🟢 Library Functions: {library_wins} wins")
    
    if manual_wins > library_wins:
        print(f"\n   🏆 Manual algorithms menang di lebih banyak skenario!")
    elif library_wins > manual_wins:
        print(f"\n   🏆 Library functions menang di lebih banyak skenario!")
    else:
        print(f"\n   🤝 Seri! Keduanya sama baiknya.")


def plot_results(scenarios: Dict[str, Dict[str, float]]):
    """
    Membuat visualisasi grafik dari hasil benchmark.
    """
    if not MATPLOTLIB_AVAILABLE:
        print("\n⚠️  matplotlib tidak tersedia. Skip visualisasi.")
        return
    
    fig, axes = plt.subplots(2, 2, figsize=(14, 10))
    fig.suptitle('Pattern Search Algorithm Benchmark: Manual vs Library', fontsize=14, fontweight='bold')
    
    # Color scheme
    manual_color = '#3498db'
    library_color = '#2ecc71'
    
    # Plot 1: Bar chart for first scenario
    ax1 = axes[0, 0]
    scenario_name = list(scenarios.keys())[0]
    results = scenarios[scenario_name]
    
    manual = {k.replace(" (Manual)", ""): v for k, v in results.items() if "(Manual)" in k}
    library = {k.replace(" (Library)", ""): v for k, v in results.items() if "(Library)" in k}
    
    all_names = list(manual.keys()) + list(library.keys())
    all_values = list(manual.values()) + list(library.values())
    colors = [manual_color] * len(manual) + [library_color] * len(library)
    
    bars = ax1.barh(all_names, all_values, color=colors)
    ax1.set_xlabel('Time (ms)')
    ax1.set_title(f'{scenario_name}')
    ax1.legend([plt.Rectangle((0,0),1,1, color=manual_color), 
                plt.Rectangle((0,0),1,1, color=library_color)],
               ['Manual', 'Library'], loc='lower right')
    
    # Plot 2: Comparison across scenarios (fastest only)
    ax2 = axes[0, 1]
    scenario_names = list(scenarios.keys())
    manual_times = []
    library_times = []
    
    for s_name in scenario_names:
        results = scenarios[s_name]
        manual = {k: v for k, v in results.items() if "(Manual)" in k}
        library = {k: v for k, v in results.items() if "(Library)" in k}
        manual_times.append(min(manual.values()) if manual else 0)
        library_times.append(min(library.values()) if library else 0)
    
    x = range(len(scenario_names))
    width = 0.35
    ax2.bar([i - width/2 for i in x], manual_times, width, label='Best Manual', color=manual_color)
    ax2.bar([i + width/2 for i in x], library_times, width, label='Best Library', color=library_color)
    ax2.set_ylabel('Time (ms)')
    ax2.set_title('Fastest Algorithm Comparison')
    ax2.set_xticks(x)
    ax2.set_xticklabels([s[:15] + "..." if len(s) > 15 else s for s in scenario_names], rotation=45, ha='right')
    ax2.legend()
    
    # Plot 3: Speedup comparison
    ax3 = axes[1, 0]
    speedups = []
    colors_speedup = []
    
    for m, l in zip(manual_times, library_times):
        if m < l:
            speedups.append(l / m)
            colors_speedup.append(manual_color)
        else:
            speedups.append(-(m / l))
            colors_speedup.append(library_color)
    
    bars = ax3.bar(range(len(scenario_names)), speedups, color=colors_speedup)
    ax3.axhline(y=0, color='black', linestyle='-', linewidth=0.5)
    ax3.set_ylabel('Speedup (positive = Manual faster)')
    ax3.set_title('Relative Performance')
    ax3.set_xticks(range(len(scenario_names)))
    ax3.set_xticklabels([s[:15] + "..." if len(s) > 15 else s for s in scenario_names], rotation=45, ha='right')
    
    # Plot 4: Algorithm ranking (average across all scenarios)
    ax4 = axes[1, 1]
    algo_times = defaultdict(list)
    
    for s_name, results in scenarios.items():
        for algo_name, time_ms in results.items():
            short_name = algo_name.replace(" (Manual)", "").replace(" (Library)", "")
            algo_times[short_name].append(time_ms)
    
    avg_times = {k: sum(v)/len(v) for k, v in algo_times.items()}
    sorted_algos = sorted(avg_times.items(), key=lambda x: x[1])
    
    names = [x[0] for x in sorted_algos[:12]]  # Top 12
    times = [x[1] for x in sorted_algos[:12]]
    
    ax4.barh(names, times, color='#9b59b6')
    ax4.set_xlabel('Average Time (ms)')
    ax4.set_title('Algorithm Ranking (Average)')
    
    plt.tight_layout()
    plt.savefig('benchmark_results.png', dpi=150, bbox_inches='tight')
    print("\n📊 Grafik disimpan ke: benchmark_results.png")
    plt.show()


# ============================================================================
# MAIN EXECUTION
# ============================================================================

if __name__ == "__main__":
    print("=" * 70)
    print(" PATTERN SEARCH BENCHMARK: Manual Algorithms vs Library Functions")
    print("=" * 70)
    print("\nMembandingkan performa algoritma pencarian string buatan sendiri")
    print("dengan fungsi library bawaan Python (str.find, re, dll.)")
    print("\n" + "-" * 70)
    
    # Set random seed for reproducibility
    random.seed(42)
    
    # Quick demo benchmark
    print("\n🚀 QUICK DEMO BENCHMARK")
    print("-" * 70)
    
    demo_text = "ABABDABACDABABCABAB" * 1000  # ~19KB
    demo_pattern = "ABABCABAB"
    
    print(f"Text length: {len(demo_text)} characters")
    print(f"Pattern: '{demo_pattern}' (length: {len(demo_pattern)})")
    
    demo_results = run_single_benchmark(demo_text, demo_pattern, iterations=10)
    print_results(demo_results, "Quick Demo Results")
    
    # Comprehensive benchmark
    print("\n\n🔬 COMPREHENSIVE BENCHMARK")
    print("-" * 70)
    print("Running benchmarks across multiple scenarios...")
    
    scenarios = run_comprehensive_benchmark(iterations=5)
    
    # Print individual results
    for scenario_name, results in scenarios.items():
        print_results(results, scenario_name)
    
    # Print summary
    print_comprehensive_summary(scenarios)
    
    # Plot results
    print("\n\n📊 GENERATING VISUALIZATION...")
    plot_results(scenarios)
    
    print("\n" + "=" * 70)
    print(" BENCHMARK COMPLETED!")
    print("=" * 70)
    
    # Conclusions
    print("""
📝 KESIMPULAN:

1. Library functions (str.find, re) biasanya LEBIH CEPAT untuk kasus umum
   karena diimplementasikan dalam C dan sudah sangat dioptimasi.

2. Manual algorithms seperti Boyer-Moore dan Sunday bisa LEBIH CEPAT 
   untuk pattern panjang pada teks besar.

3. Untuk worst case (teks repetitif), KMP dan Boyer-Moore tetap stabil
   sedangkan Naive algorithm sangat lambat.

4. Pilihan algoritma tergantung pada:
   - Ukuran teks dan pattern
   - Karakteristik data (random vs repetitive)
   - Apakah perlu fitur tambahan (fuzzy matching, multiple patterns)

5. Untuk kebanyakan aplikasi, gunakan str.find() atau regex.
   Implementasi manual hanya diperlukan untuk kasus khusus atau pembelajaran.
""")








