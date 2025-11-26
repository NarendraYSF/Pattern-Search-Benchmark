"""
Benchmark utilities for comparing pattern search algorithms.

Provides tools to measure and compare performance across different:
- Text sizes
- Pattern lengths
- Character distributions
- Best/average/worst case scenarios
"""

import time
import random
import string
from typing import List, Callable, Dict
from tabulate import tabulate
import matplotlib.pyplot as plt
import numpy as np


class BenchmarkCase:
    """Represents a single benchmark test case."""
    
    def __init__(self, name: str, text: str, pattern: str, 
                 expected_matches: int = None):
        """
        Initialize a benchmark case.
        
        Args:
            name: Description of this test case
            text: The text to search in
            pattern: The pattern to search for
            expected_matches: Expected number of matches (for verification)
        """
        self.name = name
        self.text = text
        self.pattern = pattern
        self.expected_matches = expected_matches


def generate_random_text(length: int, alphabet: str = None) -> str:
    """
    Generate random text for benchmarking.
    
    Args:
        length: Length of text to generate
        alphabet: Character set to use (default: lowercase letters)
        
    Returns:
        Random text string
    """
    if alphabet is None:
        alphabet = string.ascii_lowercase
    return ''.join(random.choice(alphabet) for _ in range(length))


def generate_worst_case_text(pattern: str, repetitions: int) -> str:
    """
    Generate worst-case text for pattern matching algorithms.
    
    For most algorithms, this means many partial matches.
    Example: pattern="AAAB", text="AAAAAA...AAAB"
    
    Args:
        pattern: The pattern
        repetitions: Number of times to repeat the worst-case pattern
        
    Returns:
        Worst-case text
    """
    if len(pattern) <= 1:
        return pattern * repetitions
    
    # Create text with many partial matches
    partial = pattern[:-1]  # All but last character
    return partial * repetitions + pattern[-1]


def generate_best_case_text(pattern: str, length: int) -> str:
    """
    Generate best-case text (quick rejection).
    
    Args:
        pattern: The pattern
        length: Desired text length
        
    Returns:
        Best-case text
    """
    # Use characters not in pattern
    pattern_chars = set(pattern)
    alphabet = string.ascii_uppercase
    different_chars = [c for c in alphabet if c not in pattern_chars]
    
    if not different_chars:
        different_chars = [chr(ord(pattern[0]) + 10)]
    
    return ''.join(random.choice(different_chars) for _ in range(length))


def generate_dna_sequence(length: int, gc_content: float = 0.5) -> str:
    """
    Generate realistic DNA sequence.
    
    Args:
        length: Length of sequence
        gc_content: Proportion of G and C bases (default 0.5)
        
    Returns:
        DNA sequence string
    """
    gc_count = int(length * gc_content)
    at_count = length - gc_count
    
    sequence = ['G'] * (gc_count // 2) + ['C'] * (gc_count // 2) + \
               ['A'] * (at_count // 2) + ['T'] * (at_count // 2)
    
    # Add remaining bases if length is odd
    remaining = length - len(sequence)
    sequence.extend(['A'] * remaining)
    
    random.shuffle(sequence)
    return ''.join(sequence)


def benchmark_algorithm(algorithm: Callable, text: str, pattern: str, 
                       iterations: int = 1) -> Dict:
    """
    Benchmark a single algorithm on given text and pattern.
    
    Args:
        algorithm: The search function to benchmark
        text: Text to search in
        pattern: Pattern to search for
        iterations: Number of times to run (for averaging)
        
    Returns:
        Dictionary with benchmark results
    """
    times = []
    matches = None
    
    for _ in range(iterations):
        start_time = time.perf_counter()
        matches = algorithm(text, pattern)
        end_time = time.perf_counter()
        times.append(end_time - start_time)
    
    return {
        'time_mean': np.mean(times),
        'time_std': np.std(times),
        'time_min': np.min(times),
        'time_max': np.max(times),
        'matches': matches,
        'match_count': len(matches) if matches else 0
    }


def compare_algorithms(algorithms: Dict[str, Callable], 
                      test_case: BenchmarkCase,
                      iterations: int = 1) -> Dict[str, Dict]:
    """
    Compare multiple algorithms on the same test case.
    
    Args:
        algorithms: Dictionary mapping algorithm names to functions
        test_case: The test case to run
        iterations: Number of iterations per algorithm
        
    Returns:
        Dictionary with results for each algorithm
    """
    results = {}
    
    for name, algorithm in algorithms.items():
        try:
            result = benchmark_algorithm(
                algorithm, test_case.text, test_case.pattern, iterations
            )
            result['success'] = True
            
            # Verify correctness if expected matches provided
            if test_case.expected_matches is not None:
                result['correct'] = result['match_count'] == test_case.expected_matches
            else:
                result['correct'] = None
            
            results[name] = result
        except Exception as e:
            results[name] = {
                'success': False,
                'error': str(e),
                'time_mean': float('inf')
            }
    
    return results


def generate_standard_test_cases() -> List[BenchmarkCase]:
    """
    Generate a standard set of benchmark test cases.
    
    Returns:
        List of BenchmarkCase objects
    """
    cases = []
    
    # 1. Small text, simple pattern
    cases.append(BenchmarkCase(
        "Small: Simple Match",
        text="AABAACAADAABAABA",
        pattern="AABA",
        expected_matches=3
    ))
    
    # 2. DNA sequence matching
    dna = generate_dna_sequence(1000)
    cases.append(BenchmarkCase(
        "Medium: DNA Sequence",
        text=dna,
        pattern="ATCG"
    ))
    
    # 3. Text with many partial matches (worst case for naive)
    cases.append(BenchmarkCase(
        "Worst Case: Partial Matches",
        text=generate_worst_case_text("AAAB", 1000),
        pattern="AAAB"
    ))
    
    # 4. Best case: no matches
    cases.append(BenchmarkCase(
        "Best Case: No Matches",
        text=generate_best_case_text("PATTERN", 1000),
        pattern="PATTERN"
    ))
    
    # 5. Large text, short pattern
    large_text = generate_random_text(10000)
    cases.append(BenchmarkCase(
        "Large: Random Text (10KB)",
        text=large_text,
        pattern="abc"
    ))
    
    # 6. Large text, long pattern
    cases.append(BenchmarkCase(
        "Large: Long Pattern",
        text=large_text,
        pattern="abcdefgh"
    ))
    
    # 7. Repeated pattern
    cases.append(BenchmarkCase(
        "Medium: Repeated Pattern",
        text="ABC" * 1000,
        pattern="ABC",
        expected_matches=1000
    ))
    
    # 8. English-like text
    words = ["THE", "QUICK", "BROWN", "FOX", "JUMPS", "OVER", "LAZY", "DOG"]
    english_text = " ".join(random.choices(words, k=500))
    cases.append(BenchmarkCase(
        "Medium: English-like Text",
        text=english_text,
        pattern="QUICK"
    ))
    
    return cases


def run_full_benchmark(algorithms: Dict[str, Callable], 
                      verbose: bool = True) -> Dict:
    """
    Run comprehensive benchmark suite on all algorithms.
    
    Args:
        algorithms: Dictionary of algorithm name -> function
        verbose: Whether to print detailed results
        
    Returns:
        Dictionary with complete benchmark results
    """
    test_cases = generate_standard_test_cases()
    all_results = {}
    
    if verbose:
        print("\n" + "="*80)
        print("COMPREHENSIVE ALGORITHM BENCHMARK")
        print("="*80 + "\n")
    
    for test_case in test_cases:
        if verbose:
            print(f"\n{test_case.name}")
            print(f"  Text length: {len(test_case.text)}")
            print(f"  Pattern length: {len(test_case.pattern)}")
            print(f"  Pattern: '{test_case.pattern[:50]}{'...' if len(test_case.pattern) > 50 else ''}'")
            print("-" * 80)
        
        results = compare_algorithms(algorithms, test_case, iterations=3)
        all_results[test_case.name] = results
        
        if verbose:
            # Create table
            table_data = []
            for algo_name, result in results.items():
                if result['success']:
                    table_data.append([
                        algo_name,
                        f"{result['time_mean']*1000:.4f}",
                        f"{result['time_std']*1000:.4f}",
                        result['match_count'],
                        "✓" if result.get('correct', True) else "✗"
                    ])
                else:
                    table_data.append([
                        algo_name,
                        "ERROR",
                        "-",
                        "-",
                        "✗"
                    ])
            
            headers = ["Algorithm", "Time (ms)", "Std Dev", "Matches", "Correct"]
            print(tabulate(table_data, headers=headers, tablefmt="grid"))
    
    return all_results


def plot_benchmark_results(results: Dict, output_file: str = None):
    """
    Create visualization of benchmark results.
    
    Args:
        results: Results from run_full_benchmark
        output_file: Optional file path to save plot
    """
    # Extract data for plotting
    test_names = list(results.keys())
    algorithms = list(results[test_names[0]].keys())
    
    # Create data matrix
    times = []
    for algo in algorithms:
        algo_times = []
        for test_name in test_names:
            time_val = results[test_name][algo].get('time_mean', float('inf'))
            algo_times.append(time_val * 1000)  # Convert to ms
        times.append(algo_times)
    
    # Create grouped bar chart
    x = np.arange(len(test_names))
    width = 0.8 / len(algorithms)
    
    fig, ax = plt.subplots(figsize=(14, 8))
    
    for i, (algo, algo_times) in enumerate(zip(algorithms, times)):
        offset = width * i - width * len(algorithms) / 2
        ax.bar(x + offset, algo_times, width, label=algo)
    
    ax.set_xlabel('Test Case', fontsize=12)
    ax.set_ylabel('Time (ms)', fontsize=12)
    ax.set_title('Pattern Search Algorithm Performance Comparison', fontsize=14, fontweight='bold')
    ax.set_xticks(x)
    ax.set_xticklabels([name[:20] for name in test_names], rotation=45, ha='right')
    ax.legend()
    ax.grid(axis='y', alpha=0.3)
    
    plt.tight_layout()
    
    if output_file:
        plt.savefig(output_file, dpi=300, bbox_inches='tight')
        print(f"Plot saved to {output_file}")
    
    plt.show()


if __name__ == "__main__":
    # Example usage
    from algorithms import naive_search, kmp_search, boyer_moore_search, rabin_karp_search
    
    algorithms = {
        'Naive': naive_search,
        'KMP': kmp_search,
        'Boyer-Moore': boyer_moore_search,
        'Rabin-Karp': rabin_karp_search
    }
    
    print("Running comprehensive benchmark...")
    results = run_full_benchmark(algorithms, verbose=True)
    
    print("\n" + "="*80)
    print("Benchmark complete!")
    print("="*80)

