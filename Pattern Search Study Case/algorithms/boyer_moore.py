"""
Boyer-Moore String Search Algorithm

One of the most efficient string searching algorithms in practice.
It scans the pattern from right to left and uses two heuristics to skip sections.

Heuristics:
1. Bad Character Rule: Skip alignments based on character mismatch
2. Good Suffix Rule: Skip based on matched suffix information

Algorithm:
1. Preprocess pattern to build bad character and good suffix tables
2. Align pattern with text and scan from right to left
3. On mismatch, use heuristics to skip positions
4. Can skip multiple characters in text

Time Complexity: 
- Best Case: O(n/m) - sublinear!
- Average Case: O(n)
- Worst Case: O(m*n)

Space Complexity: O(m + σ) where σ is alphabet size

Best for:
- Large texts (especially when alphabet is large)
- Natural language text search
- When pattern is long
- Real-world text editors and search tools

Reference:
Boyer, R.S. and Moore, J.S. (1977)
"A Fast String Searching Algorithm"
"""

from typing import List, Dict


def build_bad_character_table(pattern: str) -> Dict[str, int]:
    """
    Build the bad character table for Boyer-Moore algorithm.
    
    For each character in the pattern, store the rightmost position.
    This tells us how far we can skip when we encounter a mismatch.
    
    Args:
        pattern: The pattern string
        
    Returns:
        Dictionary mapping each character to its rightmost position in pattern
        
    Example:
        pattern = "EXAMPLE"
        bad_char = {'E': 6, 'X': 1, 'A': 2, 'M': 3, 'P': 4, 'L': 5}
    """
    m = len(pattern)
    bad_char = {}
    
    # Store the rightmost occurrence of each character
    # We use m-1-i to get position from right
    for i in range(m):
        bad_char[pattern[i]] = i
    
    return bad_char


def build_good_suffix_table(pattern: str) -> List[int]:
    """
    Build the good suffix table for Boyer-Moore algorithm.
    
    For each position, stores how far to shift when a mismatch occurs
    but some suffix has matched.
    
    Args:
        pattern: The pattern string
        
    Returns:
        List of shift values for good suffix rule
    """
    m = len(pattern)
    good_suffix = [0] * m
    last_prefix_position = m
    
    # First pass: case 1 - matched suffix occurs elsewhere in pattern
    for i in range(m - 1, -1, -1):
        if is_prefix(pattern, i + 1):
            last_prefix_position = i + 1
        good_suffix[i] = last_prefix_position - i + m - 1
    
    # Second pass: case 2 - part of matched suffix occurs at the beginning
    for i in range(m - 1):
        slen = suffix_length(pattern, i)
        good_suffix[m - 1 - slen] = m - 1 - i + slen
    
    return good_suffix


def is_prefix(pattern: str, p: int) -> bool:
    """Check if pattern[p:] is a prefix of pattern."""
    m = len(pattern)
    for i in range(p, m):
        if pattern[i] != pattern[i - p]:
            return False
    return True


def suffix_length(pattern: str, p: int) -> int:
    """Return the length of the longest suffix ending at p."""
    length = 0
    i = p
    j = len(pattern) - 1
    
    while i >= 0 and pattern[i] == pattern[j]:
        length += 1
        i -= 1
        j -= 1
    
    return length


def boyer_moore_search(text: str, pattern: str) -> List[int]:
    """
    Find all occurrences of pattern in text using Boyer-Moore algorithm.
    
    Args:
        text: The text to search in
        pattern: The pattern to search for
        
    Returns:
        List of starting indices where pattern is found
        
    Example:
        >>> boyer_moore_search("AABAACAADAABAABA", "AABA")
        [0, 9, 12]
    """
    matches = []
    n = len(text)
    m = len(pattern)
    
    # Edge cases
    if m == 0 or m > n:
        return matches
    
    # Preprocess pattern
    bad_char = build_bad_character_table(pattern)
    good_suffix = build_good_suffix_table(pattern)
    
    # Start searching
    i = 0  # Position in text
    while i <= n - m:
        j = m - 1  # Start from end of pattern
        
        # Scan pattern from right to left
        while j >= 0 and pattern[j] == text[i + j]:
            j -= 1
        
        if j < 0:
            # Pattern found
            matches.append(i)
            # Shift pattern using good suffix rule
            i += good_suffix[0]
        else:
            # Mismatch occurred
            # Use both heuristics and take maximum shift
            bad_char_shift = j - bad_char.get(text[i + j], -1)
            good_suffix_shift = good_suffix[j]
            i += max(bad_char_shift, good_suffix_shift)
    
    return matches


def boyer_moore_search_with_steps(text: str, pattern: str) -> tuple[List[int], List[dict]]:
    """
    Boyer-Moore search with step-by-step tracking for visualization.
    
    Returns:
        Tuple of (matches, steps)
    """
    matches = []
    steps = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return matches, steps
    
    bad_char = build_bad_character_table(pattern)
    good_suffix = build_good_suffix_table(pattern)
    
    i = 0
    while i <= n - m:
        j = m - 1
        
        while j >= 0 and pattern[j] == text[i + j]:
            step = {
                'text_pos': i + j,
                'pattern_pos': j,
                'window_start': i,
                'text_char': text[i + j],
                'pattern_char': pattern[j],
                'match': True,
                'action': 'match (scanning right to left)'
            }
            steps.append(step)
            j -= 1
        
        if j < 0:
            matches.append(i)
            step = {
                'text_pos': i,
                'pattern_pos': -1,
                'window_start': i,
                'text_char': None,
                'pattern_char': None,
                'match': True,
                'action': f'found! shift by good_suffix[0]={good_suffix[0]}'
            }
            steps.append(step)
            i += good_suffix[0]
        else:
            bad_char_shift = j - bad_char.get(text[i + j], -1)
            good_suffix_shift = good_suffix[j]
            shift = max(bad_char_shift, good_suffix_shift)
            
            step = {
                'text_pos': i + j,
                'pattern_pos': j,
                'window_start': i,
                'text_char': text[i + j],
                'pattern_char': pattern[j],
                'match': False,
                'action': f'mismatch! bad_char_shift={bad_char_shift}, good_suffix_shift={good_suffix_shift}, shift={shift}'
            }
            steps.append(step)
            i += shift
    
    return matches, steps


if __name__ == "__main__":
    # Test the algorithm
    text = "AABAACAADAABAABA"
    pattern = "AABA"
    
    print(f"Text: {text}")
    print(f"Pattern: {pattern}")
    
    bad_char = build_bad_character_table(pattern)
    print(f"Bad Character Table: {bad_char}")
    
    good_suffix = build_good_suffix_table(pattern)
    print(f"Good Suffix Table: {good_suffix}")
    
    matches = boyer_moore_search(text, pattern)
    print(f"Matches found at indices: {matches}")
    
    # Test with text where Boyer-Moore shows its efficiency
    text2 = "HERE IS A SIMPLE EXAMPLE FOR EXAMPLE MATCHING"
    pattern2 = "EXAMPLE"
    print(f"\nText: {text2}")
    print(f"Pattern: {pattern2}")
    print(f"Matches found at indices: {boyer_moore_search(text2, pattern2)}")

