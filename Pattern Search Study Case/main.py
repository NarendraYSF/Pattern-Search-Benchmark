#!/usr/bin/env python3
"""
Main entry point for Pattern Search Algorithm Study Case.

Provides an interactive CLI for testing, visualizing, and benchmarking
pattern search algorithms.
"""

import sys
import argparse
from typing import Optional
from colorama import Fore, Style, init

from algorithms import naive_search, kmp_search, boyer_moore_search, rabin_karp_search
from algorithms.naive import naive_search_with_steps
from algorithms.kmp import kmp_search_with_steps, compute_lps_array
from algorithms.boyer_moore import boyer_moore_search_with_steps
from algorithms.rabin_karp import rabin_karp_search_with_steps, rabin_karp_multiple_patterns
from utils.visualizer import visualize_search, print_algorithm_steps
from utils.benchmark import run_full_benchmark, compare_algorithms, BenchmarkCase

# Initialize colorama
init(autoreset=True)


# Algorithm registry
ALGORITHMS = {
    'naive': naive_search,
    'kmp': kmp_search,
    'boyer-moore': boyer_moore_search,
    'rabin-karp': rabin_karp_search,
    'all': None  # Special case for running all algorithms
}


def print_banner():
    """Print welcome banner."""
    banner = f"""
{Fore.CYAN}{'='*80}
{Fore.CYAN}║                                                                              ║
{Fore.CYAN}║              PATTERN SEARCH ALGORITHM STUDY CASE                             ║
{Fore.CYAN}║                                                                              ║
{Fore.CYAN}║  A comprehensive implementation and comparison of string matching algorithms ║
{Fore.CYAN}║                                                                              ║
{Fore.CYAN}{'='*80}{Style.RESET_ALL}

Available Algorithms:
  • Naive Search        - Simple brute-force approach
  • KMP                 - Knuth-Morris-Pratt algorithm
  • Boyer-Moore         - Efficient right-to-left scanning
  • Rabin-Karp          - Rolling hash-based matching

Commands:
  • search              - Search for pattern in text
  • visualize           - Visualize algorithm execution step-by-step
  • benchmark           - Compare algorithm performance
  • info                - Learn about a specific algorithm
  • interactive         - Interactive mode
  • quit                - Exit the program
"""
    print(banner)


def search_command(text: str, pattern: str, algorithm: str, verbose: bool = False):
    """
    Execute a search command.
    
    Args:
        text: Text to search in
        pattern: Pattern to search for
        algorithm: Algorithm to use
        verbose: Whether to show detailed output
    """
    if algorithm == 'all':
        # Run all algorithms and compare
        print(f"\n{Fore.YELLOW}Running all algorithms...{Style.RESET_ALL}\n")
        
        for algo_name, algo_func in ALGORITHMS.items():
            if algo_name == 'all':
                continue
            
            matches = algo_func(text, pattern)
            visualize_search(text, pattern, algo_name, matches)
    else:
        # Run specific algorithm
        if algorithm not in ALGORITHMS or algorithm == 'all':
            print(f"{Fore.RED}Error: Unknown algorithm '{algorithm}'{Style.RESET_ALL}")
            print(f"Available: {', '.join([k for k in ALGORITHMS.keys() if k != 'all'])}")
            return
        
        algo_func = ALGORITHMS[algorithm]
        matches = algo_func(text, pattern)
        visualize_search(text, pattern, algorithm, matches)


def visualize_command(text: str, pattern: str, algorithm: str):
    """
    Visualize algorithm execution step-by-step.
    
    Args:
        text: Text to search in
        pattern: Pattern to search for
        algorithm: Algorithm to visualize
    """
    if algorithm == 'naive':
        matches, steps = naive_search_with_steps(text, pattern)
        print_algorithm_steps('Naive', steps, text, pattern)
        visualize_search(text, pattern, 'Naive', matches)
    
    elif algorithm == 'kmp':
        matches, steps, lps = kmp_search_with_steps(text, pattern)
        
        # Show LPS array
        print(f"\n{Fore.CYAN}KMP Preprocessing:{Style.RESET_ALL}")
        print(f"Pattern: {pattern}")
        print(f"LPS:     {lps}")
        print(f"\nLPS[i] = length of longest proper prefix of pattern[0..i] that is also a suffix\n")
        
        print_algorithm_steps('KMP', steps, text, pattern)
        visualize_search(text, pattern, 'KMP', matches)
    
    elif algorithm == 'boyer-moore':
        matches, steps = boyer_moore_search_with_steps(text, pattern)
        print_algorithm_steps('Boyer-Moore', steps, text, pattern)
        visualize_search(text, pattern, 'Boyer-Moore', matches)
    
    elif algorithm == 'rabin-karp':
        matches, steps = rabin_karp_search_with_steps(text, pattern)
        print_algorithm_steps('Rabin-Karp', steps, text, pattern)
        visualize_search(text, pattern, 'Rabin-Karp', matches)
    
    else:
        print(f"{Fore.RED}Error: Unknown algorithm '{algorithm}'{Style.RESET_ALL}")


def benchmark_command(quick: bool = False):
    """
    Run benchmark comparisons.
    
    Args:
        quick: Whether to run quick benchmark (fewer test cases)
    """
    algorithms = {
        'Naive': naive_search,
        'KMP': kmp_search,
        'Boyer-Moore': boyer_moore_search,
        'Rabin-Karp': rabin_karp_search
    }
    
    if quick:
        print(f"{Fore.YELLOW}Running quick benchmark...{Style.RESET_ALL}\n")
        test_case = BenchmarkCase(
            "Quick Test",
            text="AABAACAADAABAABA" * 100,
            pattern="AABA"
        )
        results = compare_algorithms(algorithms, test_case, iterations=5)
        
        from tabulate import tabulate
        table_data = []
        for algo_name, result in results.items():
            table_data.append([
                algo_name,
                f"{result['time_mean']*1000:.4f}",
                result['match_count']
            ])
        
        headers = ["Algorithm", "Time (ms)", "Matches"]
        print(tabulate(table_data, headers=headers, tablefmt="grid"))
    else:
        print(f"{Fore.YELLOW}Running comprehensive benchmark suite...{Style.RESET_ALL}")
        print(f"{Fore.YELLOW}This may take a minute...{Style.RESET_ALL}\n")
        run_full_benchmark(algorithms, verbose=True)


def info_command(algorithm: str):
    """
    Display information about an algorithm.
    
    Args:
        algorithm: Algorithm name
    """
    info_text = {
        'naive': """
╔════════════════════════════════════════════════════════════════════════════╗
║                          NAIVE SEARCH ALGORITHM                            ║
╚════════════════════════════════════════════════════════════════════════════╝

DESCRIPTION:
The simplest pattern matching algorithm. Checks pattern at every position
by comparing character by character.

TIME COMPLEXITY:
  • Best Case:    O(n)   - Pattern found immediately
  • Average Case: O(m*n) - Need to check most positions
  • Worst Case:   O(m*n) - Many partial matches

SPACE COMPLEXITY: O(1)

ADVANTAGES:
  ✓ Simple to understand and implement
  ✓ No preprocessing required
  ✓ Works well for very short patterns

DISADVANTAGES:
  ✗ Slow for long patterns
  ✗ Many redundant comparisons
  ✗ Poor performance on repetitive text

BEST FOR:
  • Educational purposes
  • Very short patterns (1-2 characters)
  • When preprocessing overhead must be avoided
""",
        'kmp': """
╔════════════════════════════════════════════════════════════════════════════╗
║                    KNUTH-MORRIS-PRATT (KMP) ALGORITHM                      ║
╚════════════════════════════════════════════════════════════════════════════╝

DESCRIPTION:
Efficient algorithm that avoids redundant comparisons using a failure function
(LPS array). Never moves backwards in the text.

TIME COMPLEXITY:
  • Preprocessing: O(m)
  • Search:        O(n)
  • Total:         O(m + n) - LINEAR!

SPACE COMPLEXITY: O(m) for LPS array

KEY CONCEPT:
The LPS (Longest Proper Prefix which is also Suffix) array tells us how far
to skip when a mismatch occurs, utilizing information from partial matches.

ADVANTAGES:
  ✓ Linear time complexity - guaranteed!
  ✓ Never backtracks in text
  ✓ Excellent for real-time processing
  ✓ Works well with repetitive patterns

DISADVANTAGES:
  ✗ Requires preprocessing
  ✗ Extra space for LPS array
  ✗ May not be fastest in practice for short patterns

BEST FOR:
  • Long texts with long patterns
  • Real-time string matching
  • DNA sequence analysis
  • When guaranteed linear time is needed
""",
        'boyer-moore': """
╔════════════════════════════════════════════════════════════════════════════╗
║                        BOYER-MOORE ALGORITHM                               ║
╚════════════════════════════════════════════════════════════════════════════╝

DESCRIPTION:
One of the most efficient algorithms in practice. Scans pattern from right
to left and uses heuristics to skip large sections of text.

TIME COMPLEXITY:
  • Preprocessing: O(m + σ) where σ is alphabet size
  • Best Case:     O(n/m) - SUBLINEAR!
  • Average Case:  O(n)
  • Worst Case:    O(m*n)

SPACE COMPLEXITY: O(m + σ)

KEY CONCEPTS:
  1. Bad Character Rule - Skip based on mismatched character
  2. Good Suffix Rule - Skip based on matched suffix

ADVANTAGES:
  ✓ Often fastest in practice
  ✓ Sublinear performance possible
  ✓ Excellent for natural language text
  ✓ Works best with large alphabets

DISADVANTAGES:
  ✗ Complex preprocessing
  ✗ Worst case still O(m*n)
  ✗ Less efficient for small alphabets (e.g., DNA)

BEST FOR:
  • Large texts (documents, books)
  • Natural language processing
  • Text editors and search tools
  • Long patterns
""",
        'rabin-karp': """
╔════════════════════════════════════════════════════════════════════════════╗
║                        RABIN-KARP ALGORITHM                                ║
╚════════════════════════════════════════════════════════════════════════════╝

DESCRIPTION:
Uses rolling hash function to compare pattern with text windows. Compares
hash values instead of characters directly.

TIME COMPLEXITY:
  • Preprocessing: O(m)
  • Average Case:  O(m + n)
  • Worst Case:    O(m*n) - with many hash collisions

SPACE COMPLEXITY: O(1)

KEY CONCEPT:
Rolling Hash - Hash for next window can be computed in O(1) from current hash.
When hashes match, verify with character comparison.

ADVANTAGES:
  ✓ Can search multiple patterns simultaneously
  ✓ Simple to implement
  ✓ Good average case performance
  ✓ Excellent for plagiarism detection

DISADVANTAGES:
  ✗ Hash collisions require verification
  ✗ Worst case can be slow
  ✗ Performance depends on hash function quality

BEST FOR:
  • Multiple pattern search
  • Plagiarism detection
  • DNA sequence matching
  • When searching for many patterns at once

SPECIAL FEATURE:
Can search for multiple patterns in one pass - a unique advantage!
""",
    }
    
    if algorithm in info_text:
        print(f"{Fore.CYAN}{info_text[algorithm]}{Style.RESET_ALL}")
    else:
        print(f"{Fore.RED}Error: Unknown algorithm '{algorithm}'{Style.RESET_ALL}")
        print(f"Available: {', '.join(info_text.keys())}")


def interactive_mode():
    """Run in interactive mode with menu."""
    print_banner()
    
    while True:
        print(f"\n{Fore.CYAN}{'─'*80}{Style.RESET_ALL}")
        print(f"{Fore.YELLOW}Interactive Mode{Style.RESET_ALL}")
        print("1. Search for pattern")
        print("2. Visualize algorithm")
        print("3. Run benchmark")
        print("4. Algorithm information")
        print("5. Quick demo")
        print("6. Exit")
        print(f"{Fore.CYAN}{'─'*80}{Style.RESET_ALL}")
        
        choice = input(f"\n{Fore.GREEN}Enter choice (1-6): {Style.RESET_ALL}").strip()
        
        if choice == '1':
            text = input(f"{Fore.GREEN}Enter text: {Style.RESET_ALL}")
            pattern = input(f"{Fore.GREEN}Enter pattern: {Style.RESET_ALL}")
            print(f"{Fore.GREEN}Algorithm (naive/kmp/boyer-moore/rabin-karp/all): {Style.RESET_ALL}", end="")
            algorithm = input().strip().lower()
            search_command(text, pattern, algorithm or 'all')
        
        elif choice == '2':
            text = input(f"{Fore.GREEN}Enter text: {Style.RESET_ALL}")
            pattern = input(f"{Fore.GREEN}Enter pattern: {Style.RESET_ALL}")
            print(f"{Fore.GREEN}Algorithm (naive/kmp/boyer-moore/rabin-karp): {Style.RESET_ALL}", end="")
            algorithm = input().strip().lower()
            visualize_command(text, pattern, algorithm or 'kmp')
        
        elif choice == '3':
            print(f"{Fore.GREEN}Quick benchmark (y/n)? {Style.RESET_ALL}", end="")
            quick = input().strip().lower() == 'y'
            benchmark_command(quick=quick)
        
        elif choice == '4':
            print(f"{Fore.GREEN}Algorithm (naive/kmp/boyer-moore/rabin-karp): {Style.RESET_ALL}", end="")
            algorithm = input().strip().lower()
            info_command(algorithm)
        
        elif choice == '5':
            run_demo()
        
        elif choice == '6':
            print(f"\n{Fore.CYAN}Thank you for using Pattern Search Study Case!{Style.RESET_ALL}\n")
            break
        
        else:
            print(f"{Fore.RED}Invalid choice. Please enter 1-6.{Style.RESET_ALL}")


def run_demo():
    """Run a quick demo of all algorithms."""
    print(f"\n{Fore.CYAN}{'='*80}")
    print(f"{Fore.CYAN}RUNNING QUICK DEMO")
    print(f"{Fore.CYAN}{'='*80}{Style.RESET_ALL}\n")
    
    demo_text = "AABAACAADAABAABA"
    demo_pattern = "AABA"
    
    print(f"Demo Text:    {demo_text}")
    print(f"Demo Pattern: {demo_pattern}\n")
    
    for algo_name in ['naive', 'kmp', 'boyer-moore', 'rabin-karp']:
        algo_func = ALGORITHMS[algo_name]
        matches = algo_func(demo_text, demo_pattern)
        print(f"{Fore.YELLOW}{algo_name.upper():15}{Style.RESET_ALL} found matches at: {matches}")
    
    print(f"\n{Fore.GREEN}All algorithms agree!{Style.RESET_ALL} ✓")
    print(f"\nFor step-by-step visualization, use option 2 in the menu.\n")


def main():
    """Main entry point."""
    parser = argparse.ArgumentParser(
        description='Pattern Search Algorithm Study Case',
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog="""
Examples:
  # Interactive mode
  python main.py
  
  # Search for pattern
  python main.py --text "AABAACAADAABAABA" --pattern "AABA" --algorithm kmp
  
  # Visualize algorithm
  python main.py --text "HELLO WORLD" --pattern "WORLD" --visualize --algorithm kmp
  
  # Run benchmark
  python main.py --benchmark
  
  # Get algorithm info
  python main.py --info kmp
        """
    )
    
    parser.add_argument('--text', type=str, help='Text to search in')
    parser.add_argument('--pattern', type=str, help='Pattern to search for')
    parser.add_argument('--algorithm', type=str, choices=list(ALGORITHMS.keys()), 
                       default='kmp', help='Algorithm to use')
    parser.add_argument('--visualize', action='store_true', 
                       help='Show step-by-step visualization')
    parser.add_argument('--benchmark', action='store_true', 
                       help='Run performance benchmark')
    parser.add_argument('--quick-benchmark', action='store_true',
                       help='Run quick benchmark')
    parser.add_argument('--info', type=str, choices=['naive', 'kmp', 'boyer-moore', 'rabin-karp'],
                       help='Show information about algorithm')
    parser.add_argument('--demo', action='store_true',
                       help='Run quick demo')
    
    args = parser.parse_args()
    
    # Handle different modes
    if args.info:
        info_command(args.info)
    
    elif args.benchmark or args.quick_benchmark:
        benchmark_command(quick=args.quick_benchmark)
    
    elif args.demo:
        run_demo()
    
    elif args.text and args.pattern:
        if args.visualize:
            visualize_command(args.text, args.pattern, args.algorithm)
        else:
            search_command(args.text, args.pattern, args.algorithm)
    
    else:
        # No arguments provided, run interactive mode
        interactive_mode()


if __name__ == "__main__":
    try:
        main()
    except KeyboardInterrupt:
        print(f"\n\n{Fore.CYAN}Interrupted by user. Goodbye!{Style.RESET_ALL}\n")
        sys.exit(0)
    except Exception as e:
        print(f"\n{Fore.RED}Error: {e}{Style.RESET_ALL}\n")
        sys.exit(1)

