"""
Benchmark Comparison: Manual Algorithms vs Third-Party Libraries
================================================================
Membandingkan performa algoritma pencarian string buatan sendiri
dengan library pihak ketiga yang tersedia di Python.

Libraries yang dibandingkan:
- pyahocorasick: Implementasi Aho-Corasick dalam C (sangat cepat)
- ahocorapy: Pure Python Aho-Corasick
- regex: Alternatif regex yang lebih cepat dari re standar
- python-Levenshtein: Untuk fuzzy/approximate matching

Install libraries:
    pip install pyahocorasick ahocorapy regex python-Levenshtein

Author: Pattern Search Benchmark
"""

import time
import random
import string
from typing import List, Dict, Callable, Tuple, Optional
from collections import defaultdict

# Import algoritma manual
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
    aho_corasick_search,
)

# ============================================================================
# CHECK AVAILABLE LIBRARIES
# ============================================================================

AVAILABLE_LIBRARIES = {
    "pyahocorasick": False,
    "ahocorapy": False,
    "regex": False,
    "Levenshtein": False,
    "flashtext": False,
}

# Try importing libraries
try:
    import ahocorasick as pyahocorasick_lib
    AVAILABLE_LIBRARIES["pyahocorasick"] = True
except ImportError:
    print("⚠️  pyahocorasick tidak tersedia. Install: pip install pyahocorasick")

try:
    from ahocorapy.keywordtree import KeywordTree
    AVAILABLE_LIBRARIES["ahocorapy"] = True
except ImportError:
    print("⚠️  ahocorapy tidak tersedia. Install: pip install ahocorapy")

try:
    import regex as regex_lib
    AVAILABLE_LIBRARIES["regex"] = True
except ImportError:
    print("⚠️  regex tidak tersedia. Install: pip install regex")

try:
    import Levenshtein
    AVAILABLE_LIBRARIES["Levenshtein"] = True
except ImportError:
    print("⚠️  python-Levenshtein tidak tersedia. Install: pip install python-Levenshtein")

try:
    from flashtext import KeywordProcessor
    AVAILABLE_LIBRARIES["flashtext"] = True
except ImportError:
    print("⚠️  flashtext tidak tersedia. Install: pip install flashtext")

print(f"\n📦 Available Libraries: {[k for k, v in AVAILABLE_LIBRARIES.items() if v]}")
print()


# ============================================================================
# LIBRARY-BASED SEARCH FUNCTIONS
# ============================================================================

# Built-in Python
def python_find_search(text: str, pattern: str) -> List[int]:
    """Menggunakan str.find() bawaan Python."""
    result = []
    start = 0
    while True:
        pos = text.find(pattern, start)
        if pos == -1:
            break
        result.append(pos)
        start = pos + 1
    return result


def python_re_search(text: str, pattern: str) -> List[int]:
    """Menggunakan modul re bawaan Python."""
    import re
    result = []
    escaped_pattern = re.escape(pattern)
    for match in re.finditer(f'(?={escaped_pattern})', text):
        result.append(match.start())
    return result


# pyahocorasick library
def pyahocorasick_search(text: str, pattern: str) -> List[int]:
    """Menggunakan pyahocorasick library (C implementation)."""
    if not AVAILABLE_LIBRARIES["pyahocorasick"]:
        return []
    
    A = pyahocorasick_lib.Automaton()
    A.add_word(pattern, pattern)
    A.make_automaton()
    
    result = []
    for end_idx, _ in A.iter(text):
        result.append(end_idx - len(pattern) + 1)
    return result


def pyahocorasick_multi_search(text: str, patterns: List[str]) -> Dict[str, List[int]]:
    """Menggunakan pyahocorasick untuk multiple patterns."""
    if not AVAILABLE_LIBRARIES["pyahocorasick"]:
        return {}
    
    A = pyahocorasick_lib.Automaton()
    for pattern in patterns:
        A.add_word(pattern, pattern)
    A.make_automaton()
    
    result = defaultdict(list)
    for end_idx, found_pattern in A.iter(text):
        result[found_pattern].append(end_idx - len(found_pattern) + 1)
    return dict(result)


# ahocorapy library
def ahocorapy_search(text: str, pattern: str) -> List[int]:
    """Menggunakan ahocorapy library (Pure Python)."""
    if not AVAILABLE_LIBRARIES["ahocorapy"]:
        return []
    
    kwtree = KeywordTree(case_insensitive=False)
    kwtree.add(pattern)
    kwtree.finalize()
    
    result = []
    for match in kwtree.search_all(text):
        result.append(match[1])
    return result


def ahocorapy_multi_search(text: str, patterns: List[str]) -> Dict[str, List[int]]:
    """Menggunakan ahocorapy untuk multiple patterns."""
    if not AVAILABLE_LIBRARIES["ahocorapy"]:
        return {}
    
    kwtree = KeywordTree(case_insensitive=False)
    for pattern in patterns:
        kwtree.add(pattern)
    kwtree.finalize()
    
    result = defaultdict(list)
    for match in kwtree.search_all(text):
        result[match[0]].append(match[1])
    return dict(result)


# regex library (faster alternative to re)
def regex_lib_search(text: str, pattern: str) -> List[int]:
    """Menggunakan regex library (faster than re)."""
    if not AVAILABLE_LIBRARIES["regex"]:
        return []
    
    result = []
    escaped_pattern = regex_lib.escape(pattern)
    for match in regex_lib.finditer(f'(?={escaped_pattern})', text):
        result.append(match.start())
    return result


# flashtext library (for keyword extraction)
def flashtext_search(text: str, pattern: str) -> List[int]:
    """Menggunakan flashtext library."""
    if not AVAILABLE_LIBRARIES["flashtext"]:
        return []
    
    processor = KeywordProcessor()
    processor.add_keyword(pattern)
    
    # flashtext returns keywords found, need to find positions manually
    # Note: flashtext is more for keyword extraction than position finding
    result = []
    keywords = processor.extract_keywords(text, span_info=True)
    for _, start, end in keywords:
        result.append(start)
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


def measure_time(func: Callable, *args, iterations: int = 5) -> Tuple[float, any]:
    """Mengukur waktu eksekusi rata-rata dalam milidetik."""
    total_time = 0
    result = None
    for _ in range(iterations):
        start = time.perf_counter()
        result = func(*args)
        end = time.perf_counter()
        total_time += (end - start)
    return (total_time / iterations) * 1000, result


def print_separator(char: str = "=", length: int = 75):
    """Print separator line."""
    print(char * length)


# ============================================================================
# SINGLE PATTERN BENCHMARK
# ============================================================================

def run_single_pattern_benchmark(text: str, pattern: str, iterations: int = 5):
    """Benchmark untuk pencarian single pattern."""
    
    print_separator()
    print(" SINGLE PATTERN SEARCH BENCHMARK")
    print_separator()
    print(f"\n📝 Text length: {len(text):,} characters")
    print(f"🔍 Pattern: '{pattern[:50]}{'...' if len(pattern) > 50 else ''}' (length: {len(pattern)})")
    print()
    
    # Define algorithms
    algorithms = {}
    
    # Manual algorithms
    algorithms["Naive (Manual)"] = lambda: naive_search(text, pattern)
    algorithms["KMP (Manual)"] = lambda: kmp_search(text, pattern)
    algorithms["Boyer-Moore (Manual)"] = lambda: boyer_moore_search(text, pattern)
    algorithms["Rabin-Karp (Manual)"] = lambda: rabin_karp_search(text, pattern)
    algorithms["Z Algorithm (Manual)"] = lambda: z_algorithm_search(text, pattern)
    algorithms["Horspool (Manual)"] = lambda: horspool_search(text, pattern)
    algorithms["Sunday (Manual)"] = lambda: sunday_search(text, pattern)
    algorithms["Two-Way (Manual)"] = lambda: two_way_search(text, pattern)
    if len(pattern) <= 63:
        algorithms["Bitap (Manual)"] = lambda: bitap_search(text, pattern)
    
    # Built-in Python
    algorithms["str.find() (Built-in)"] = lambda: python_find_search(text, pattern)
    algorithms["re.finditer() (Built-in)"] = lambda: python_re_search(text, pattern)
    
    # Third-party libraries
    if AVAILABLE_LIBRARIES["pyahocorasick"]:
        algorithms["pyahocorasick (Library)"] = lambda: pyahocorasick_search(text, pattern)
    
    if AVAILABLE_LIBRARIES["ahocorapy"]:
        algorithms["ahocorapy (Library)"] = lambda: ahocorapy_search(text, pattern)
    
    if AVAILABLE_LIBRARIES["regex"]:
        algorithms["regex lib (Library)"] = lambda: regex_lib_search(text, pattern)
    
    if AVAILABLE_LIBRARIES["flashtext"]:
        algorithms["flashtext (Library)"] = lambda: flashtext_search(text, pattern)
    
    # Run benchmarks
    results = {}
    reference_result = None
    
    for name, func in algorithms.items():
        try:
            time_ms, result = measure_time(func, iterations=iterations)
            results[name] = time_ms
            
            if reference_result is None:
                reference_result = sorted(result) if result else []
            else:
                # Verify correctness (some libraries might not support overlapping)
                current = sorted(result) if result else []
                if current != reference_result and "flashtext" not in name.lower():
                    print(f"⚠️  {name}: Different result count ({len(current)} vs {len(reference_result)})")
                    
        except Exception as e:
            print(f"❌ {name}: Error - {e}")
            results[name] = float('inf')
    
    # Print results grouped by category
    categories = {
        "Manual": [k for k in results if "(Manual)" in k],
        "Built-in": [k for k in results if "(Built-in)" in k],
        "Library": [k for k in results if "(Library)" in k],
    }
    
    print(f"📊 Found {len(reference_result)} matches\n")
    
    all_sorted = sorted(results.items(), key=lambda x: x[1])
    
    for category, algos in categories.items():
        if not algos:
            continue
        
        emoji = {"Manual": "🔵", "Built-in": "🟡", "Library": "🟢"}[category]
        print(f"{emoji} {category.upper()} ALGORITHMS:")
        print("-" * 55)
        
        cat_results = [(k, results[k]) for k in algos]
        cat_results.sort(key=lambda x: x[1])
        
        for name, time_ms in cat_results:
            short_name = name.replace(f" ({category})", "")
            bar_len = min(int(time_ms * 5), 25)
            bar = "█" * bar_len
            print(f"  {short_name:25s} │ {time_ms:10.4f} ms │ {bar}")
        print()
    
    # Overall ranking
    print("🏆 OVERALL RANKING (Top 5):")
    print("-" * 55)
    for i, (name, time_ms) in enumerate(all_sorted[:5], 1):
        medal = ["🥇", "🥈", "🥉", "4️⃣", "5️⃣"][i-1]
        print(f"  {medal} {name:35s} │ {time_ms:.4f} ms")
    
    return results


# ============================================================================
# MULTIPLE PATTERN BENCHMARK
# ============================================================================

def run_multi_pattern_benchmark(text: str, patterns: List[str], iterations: int = 5):
    """Benchmark untuk pencarian multiple patterns."""
    
    print_separator()
    print(" MULTIPLE PATTERN SEARCH BENCHMARK")
    print_separator()
    print(f"\n📝 Text length: {len(text):,} characters")
    print(f"🔍 Number of patterns: {len(patterns)}")
    print(f"   Patterns: {patterns[:5]}{'...' if len(patterns) > 5 else ''}")
    print()
    
    algorithms = {}
    
    # Manual (Aho-Corasick)
    algorithms["Aho-Corasick (Manual)"] = lambda: aho_corasick_search(text, patterns)
    
    # Library implementations
    if AVAILABLE_LIBRARIES["pyahocorasick"]:
        algorithms["pyahocorasick (Library)"] = lambda: pyahocorasick_multi_search(text, patterns)
    
    if AVAILABLE_LIBRARIES["ahocorapy"]:
        algorithms["ahocorapy (Library)"] = lambda: ahocorapy_multi_search(text, patterns)
    
    # Run benchmarks
    results = {}
    
    for name, func in algorithms.items():
        try:
            time_ms, result = measure_time(func, iterations=iterations)
            results[name] = time_ms
            total_matches = sum(len(v) for v in result.values()) if result else 0
            print(f"  {name:30s} │ {time_ms:10.4f} ms │ {total_matches} total matches")
        except Exception as e:
            print(f"❌ {name}: Error - {e}")
            results[name] = float('inf')
    
    print()
    
    # Print winner
    if results:
        winner = min(results, key=results.get)
        print(f"🏆 Winner: {winner} ({results[winner]:.4f} ms)")
    
    return results


# ============================================================================
# COMPREHENSIVE BENCHMARK
# ============================================================================

def run_comprehensive_benchmark():
    """Run comprehensive benchmark dengan berbagai skenario."""
    
    print("\n")
    print_separator("=", 75)
    print(" COMPREHENSIVE BENCHMARK: Manual vs Libraries")
    print_separator("=", 75)
    
    random.seed(42)
    all_results = {}
    
    # Scenario 1: Small text
    print("\n\n📊 SCENARIO 1: Small Text (1KB)")
    text1 = generate_random_text(1000)
    pattern1 = generate_pattern_from_text(text1, 5)
    all_results["Small (1KB)"] = run_single_pattern_benchmark(text1, pattern1)
    
    # Scenario 2: Medium text
    print("\n\n📊 SCENARIO 2: Medium Text (50KB)")
    text2 = generate_random_text(50000)
    pattern2 = generate_pattern_from_text(text2, 10)
    all_results["Medium (50KB)"] = run_single_pattern_benchmark(text2, pattern2)
    
    # Scenario 3: Large text
    print("\n\n📊 SCENARIO 3: Large Text (500KB)")
    text3 = generate_random_text(500000)
    pattern3 = generate_pattern_from_text(text3, 15)
    all_results["Large (500KB)"] = run_single_pattern_benchmark(text3, pattern3)
    
    # Scenario 4: Multiple patterns
    print("\n\n📊 SCENARIO 4: Multiple Patterns Search")
    text4 = generate_random_text(100000)
    patterns4 = [generate_pattern_from_text(text4, random.randint(3, 8)) for _ in range(20)]
    run_multi_pattern_benchmark(text4, patterns4)
    
    # Scenario 5: Many patterns
    print("\n\n📊 SCENARIO 5: Many Patterns (100 patterns)")
    text5 = generate_random_text(100000)
    patterns5 = [generate_pattern_from_text(text5, random.randint(4, 10)) for _ in range(100)]
    run_multi_pattern_benchmark(text5, patterns5)
    
    # Summary
    print("\n")
    print_separator("=", 75)
    print(" SUMMARY")
    print_separator("=", 75)
    
    print("""
📝 KESIMPULAN:

┌─────────────────────────────────────────────────────────────────────────┐
│  LIBRARY                  │  USE CASE                                   │
├─────────────────────────────────────────────────────────────────────────┤
│  str.find() (Built-in)    │  Single pattern, simple use cases           │
│  pyahocorasick            │  Multiple patterns, high performance (C)    │
│  ahocorapy                │  Multiple patterns, pure Python             │
│  regex                    │  Complex patterns with regex features       │
│  flashtext                │  Keyword extraction, word boundaries        │
└─────────────────────────────────────────────────────────────────────────┘

🎯 REKOMENDASI:

1. Untuk SINGLE PATTERN sederhana:
   → Gunakan str.find() bawaan Python (paling cepat!)

2. Untuk MULTIPLE PATTERNS:
   → pyahocorasick (jika performa kritis, implementasi C)
   → ahocorapy (jika butuh pure Python)

3. Untuk FUZZY/APPROXIMATE matching:
   → python-Levenshtein
   → fuzzywuzzy / rapidfuzz

4. Untuk REGEX kompleks:
   → regex library (lebih cepat dari re bawaan)

5. Untuk KEYWORD EXTRACTION:
   → flashtext (sangat cepat untuk banyak keywords)
""")


# ============================================================================
# LIBRARY INFO
# ============================================================================

def print_library_info():
    """Print informasi tentang library yang tersedia."""
    
    print_separator("=", 75)
    print(" AVAILABLE PATTERN SEARCH LIBRARIES FOR PYTHON")
    print_separator("=", 75)
    
    libraries = [
        {
            "name": "pyahocorasick",
            "install": "pip install pyahocorasick",
            "description": "Aho-Corasick algorithm implemented in C. Very fast!",
            "use_case": "Multiple pattern search, high performance",
            "available": AVAILABLE_LIBRARIES["pyahocorasick"]
        },
        {
            "name": "ahocorapy",
            "install": "pip install ahocorapy",
            "description": "Pure Python Aho-Corasick implementation",
            "use_case": "Multiple pattern search, no C dependencies",
            "available": AVAILABLE_LIBRARIES["ahocorapy"]
        },
        {
            "name": "regex",
            "install": "pip install regex",
            "description": "Alternative regex module, faster than built-in re",
            "use_case": "Complex pattern matching with better performance",
            "available": AVAILABLE_LIBRARIES["regex"]
        },
        {
            "name": "python-Levenshtein",
            "install": "pip install python-Levenshtein",
            "description": "Fast Levenshtein distance calculation",
            "use_case": "Fuzzy/approximate string matching",
            "available": AVAILABLE_LIBRARIES["Levenshtein"]
        },
        {
            "name": "flashtext",
            "install": "pip install flashtext",
            "description": "Fast keyword extraction and replacement",
            "use_case": "Extract/replace keywords from text",
            "available": AVAILABLE_LIBRARIES["flashtext"]
        },
    ]
    
    for lib in libraries:
        status = "✅" if lib["available"] else "❌"
        print(f"\n{status} {lib['name']}")
        print(f"   Install: {lib['install']}")
        print(f"   Description: {lib['description']}")
        print(f"   Use case: {lib['use_case']}")
    
    print("\n" + "-" * 75)
    print("\n📌 OTHER USEFUL LIBRARIES:")
    print("""
   • rapidfuzz     - Fast fuzzy string matching (faster than fuzzywuzzy)
   • fuzzywuzzy    - Fuzzy string matching using Levenshtein distance  
   • jellyfish     - Approximate and phonetic string matching
   • textdistance  - 30+ algorithms for string distance
   • whoosh        - Full-text search engine in pure Python
   • elasticsearch - Distributed search (requires server)
""")


# ============================================================================
# MAIN
# ============================================================================

if __name__ == "__main__":
    # Print library info
    print_library_info()
    
    # Run benchmark
    print("\n")
    run_comprehensive_benchmark()
    
    print("\n" + "=" * 75)
    print(" BENCHMARK COMPLETED!")
    print("=" * 75)

