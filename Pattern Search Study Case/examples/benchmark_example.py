"""
Benchmark example showing how to compare algorithm performance.
"""

import time
from algorithms import naive_search, kmp_search, boyer_moore_search, rabin_karp_search
from utils.benchmark import (
    benchmark_algorithm, 
    compare_algorithms, 
    BenchmarkCase,
    generate_random_text,
    generate_dna_sequence
)


def simple_benchmark():
    """Simple benchmark example."""
    print("="*80)
    print("SIMPLE BENCHMARK EXAMPLE")
    print("="*80 + "\n")
    
    # Create test case
    text = "AABAACAADAABAABA" * 100  # Repeat for meaningful timing
    pattern = "AABA"
    
    algorithms = {
        'Naive': naive_search,
        'KMP': kmp_search,
        'Boyer-Moore': boyer_moore_search,
        'Rabin-Karp': rabin_karp_search
    }
    
    print(f"Text length: {len(text)}")
    print(f"Pattern: {pattern}\n")
    
    # Benchmark each algorithm
    for name, algo in algorithms.items():
        start = time.perf_counter()
        matches = algo(text, pattern)
        end = time.perf_counter()
        
        time_ms = (end - start) * 1000
        print(f"{name:15} - Time: {time_ms:.4f} ms, Matches: {len(matches)}")
    
    print()


def advanced_benchmark():
    """Advanced benchmark with multiple test cases."""
    print("="*80)
    print("ADVANCED BENCHMARK EXAMPLE")
    print("="*80 + "\n")
    
    algorithms = {
        'Naive': naive_search,
        'KMP': kmp_search,
        'Boyer-Moore': boyer_moore_search,
        'Rabin-Karp': rabin_karp_search
    }
    
    # Test Case 1: Short random text
    test1 = BenchmarkCase(
        "Short Random Text",
        text=generate_random_text(1000),
        pattern="abc"
    )
    
    # Test Case 2: DNA sequence
    test2 = BenchmarkCase(
        "DNA Sequence",
        text=generate_dna_sequence(5000),
        pattern="ATCG"
    )
    
    # Test Case 3: Repeated pattern (best case for some algorithms)
    test3 = BenchmarkCase(
        "Repeated Pattern",
        text="ABC" * 500,
        pattern="ABC",
        expected_matches=500
    )
    
    test_cases = [test1, test2, test3]
    
    for test_case in test_cases:
        print(f"\nTest: {test_case.name}")
        print(f"Text length: {len(test_case.text)}, Pattern: '{test_case.pattern}'")
        print("-" * 80)
        
        results = compare_algorithms(algorithms, test_case, iterations=5)
        
        # Sort by time
        sorted_results = sorted(results.items(), key=lambda x: x[1].get('time_mean', float('inf')))
        
        for name, result in sorted_results:
            if result['success']:
                time_ms = result['time_mean'] * 1000
                matches = result['match_count']
                correct = "✓" if result.get('correct', True) else "✗"
                print(f"  {name:15} - {time_ms:8.4f} ms - {matches:4} matches {correct}")
        
        # Show winner
        winner = sorted_results[0][0]
        print(f"\n  🏆 Fastest: {winner}")
    
    print()


def scaling_test():
    """Test how algorithms scale with text size."""
    print("="*80)
    print("SCALING TEST")
    print("="*80 + "\n")
    
    pattern = "PATTERN"
    text_sizes = [1000, 5000, 10000, 20000]
    
    algorithms = {
        'Naive': naive_search,
        'KMP': kmp_search,
        'Boyer-Moore': boyer_moore_search,
        'Rabin-Karp': rabin_karp_search
    }
    
    print(f"Pattern: {pattern}")
    print(f"Testing text sizes: {text_sizes}\n")
    
    for size in text_sizes:
        text = generate_random_text(size)
        print(f"Text size: {size:,} characters")
        print("-" * 40)
        
        for name, algo in algorithms.items():
            start = time.perf_counter()
            matches = algo(text, pattern)
            end = time.perf_counter()
            
            time_ms = (end - start) * 1000
            print(f"  {name:15} {time_ms:8.4f} ms")
        
        print()


if __name__ == "__main__":
    print("\n" + "="*80)
    print(" "*25 + "BENCHMARK EXAMPLES")
    print("="*80 + "\n")
    
    simple_benchmark()
    input("Press Enter to continue to advanced benchmark...")
    
    advanced_benchmark()
    input("Press Enter to continue to scaling test...")
    
    scaling_test()
    
    print("="*80)
    print("Benchmark complete!")
    print("="*80 + "\n")

