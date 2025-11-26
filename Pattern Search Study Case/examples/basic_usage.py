"""
Basic usage examples for pattern search algorithms.

This file demonstrates simple usage of each algorithm.
"""

from algorithms import naive_search, kmp_search, boyer_moore_search, rabin_karp_search


def example_1_simple_search():
    """Example 1: Simple pattern search."""
    print("="*80)
    print("EXAMPLE 1: Simple Pattern Search")
    print("="*80)
    
    text = "AABAACAADAABAABA"
    pattern = "AABA"
    
    print(f"Text:    {text}")
    print(f"Pattern: {pattern}\n")
    
    # Using KMP algorithm
    matches = kmp_search(text, pattern)
    print(f"KMP found matches at indices: {matches}")
    
    # Show the matches
    for idx in matches:
        print(f"  Position {idx}: {text[idx:idx+len(pattern)]}")
    print()


def example_2_compare_algorithms():
    """Example 2: Compare all algorithms."""
    print("="*80)
    print("EXAMPLE 2: Compare All Algorithms")
    print("="*80)
    
    text = "THE QUICK BROWN FOX JUMPS OVER THE LAZY DOG"
    pattern = "THE"
    
    print(f"Text:    {text}")
    print(f"Pattern: {pattern}\n")
    
    algorithms = {
        'Naive': naive_search,
        'KMP': kmp_search,
        'Boyer-Moore': boyer_moore_search,
        'Rabin-Karp': rabin_karp_search
    }
    
    for name, algo in algorithms.items():
        matches = algo(text, pattern)
        print(f"{name:15} found matches at: {matches}")
    print()


def example_3_dna_sequence():
    """Example 3: DNA sequence matching."""
    print("="*80)
    print("EXAMPLE 3: DNA Sequence Matching")
    print("="*80)
    
    dna_sequence = "GATCGATCGATCGAAATCGATCG"
    motif = "GATCG"
    
    print(f"DNA Sequence: {dna_sequence}")
    print(f"Motif:        {motif}\n")
    
    # KMP is good for DNA sequences
    matches = kmp_search(dna_sequence, motif)
    print(f"Found {len(matches)} occurrence(s) of motif:")
    for idx in matches:
        print(f"  Position {idx}: {dna_sequence[idx:idx+len(motif)]}")
    print()


def example_4_multiple_patterns():
    """Example 4: Search for multiple patterns (Rabin-Karp advantage)."""
    print("="*80)
    print("EXAMPLE 4: Multiple Pattern Search")
    print("="*80)
    
    from algorithms.rabin_karp import rabin_karp_multiple_patterns
    
    text = "AABAACAADAABAABA"
    patterns = ["AABA", "AAC", "BAA", "CAA"]
    
    print(f"Text:     {text}")
    print(f"Patterns: {patterns}\n")
    
    results = rabin_karp_multiple_patterns(text, patterns)
    
    for pattern, matches in results.items():
        if matches:
            print(f"'{pattern}' found at indices: {matches}")
        else:
            print(f"'{pattern}' not found")
    print()


def example_5_lps_array():
    """Example 5: Understanding KMP's LPS array."""
    print("="*80)
    print("EXAMPLE 5: KMP LPS Array")
    print("="*80)
    
    from algorithms.kmp import compute_lps_array
    
    patterns = ["AABAAA", "ABABC", "AAAA", "ABCDE"]
    
    print("The LPS (Longest Proper Prefix which is also Suffix) array")
    print("shows how KMP algorithm efficiently skips comparisons:\n")
    
    for pattern in patterns:
        lps = compute_lps_array(pattern)
        print(f"Pattern: {pattern}")
        print(f"LPS:     {lps}")
        print()


def example_6_real_world_text():
    """Example 6: Real-world text search."""
    print("="*80)
    print("EXAMPLE 6: Real-world Text Search")
    print("="*80)
    
    text = """
    Python is a high-level programming language. Python is known for its
    simple syntax and readability. Many developers choose Python for their
    projects because Python has a large ecosystem of libraries.
    """
    
    pattern = "Python"
    
    print(f"Searching for '{pattern}' in text...\n")
    
    # Boyer-Moore is excellent for natural language text
    matches = boyer_moore_search(text, pattern)
    
    print(f"Found {len(matches)} occurrence(s):")
    for idx in matches:
        # Show context
        start = max(0, idx - 20)
        end = min(len(text), idx + len(pattern) + 20)
        context = text[start:end].replace('\n', ' ')
        print(f"  Position {idx}: ...{context}...")
    print()


def main():
    """Run all examples."""
    examples = [
        example_1_simple_search,
        example_2_compare_algorithms,
        example_3_dna_sequence,
        example_4_multiple_patterns,
        example_5_lps_array,
        example_6_real_world_text
    ]
    
    print("\n" + "="*80)
    print(" "*20 + "PATTERN SEARCH EXAMPLES")
    print("="*80 + "\n")
    
    for example in examples:
        example()
        input("Press Enter to continue...")
        print("\n")


if __name__ == "__main__":
    main()

