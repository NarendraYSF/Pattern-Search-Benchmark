"""
Knuth-Morris-Pratt (KMP) String Search Algorithm

An efficient algorithm that avoids redundant comparisons by using a failure function
(also called prefix function or LPS array - Longest Proper Prefix which is also Suffix).

Algorithm:
1. Preprocess pattern to build failure function
2. Use failure function to skip positions when mismatch occurs
3. Never move backwards in the text

Time Complexity: O(m + n) where m = len(pattern), n = len(text)
Space Complexity: O(m) for the failure function

Best for:
- Long texts with repeating patterns
- Real-time string matching (no backtracking in text)
- DNA sequence matching
- When preprocessing time is acceptable

Reference:
Knuth, D.E., Morris, J.H., and Pratt, V.R. (1977)
"Fast Pattern Matching in Strings"
"""

from typing import List


def compute_lps_array(pattern: str) -> List[int]:
    """
    Compute the Longest Proper Prefix which is also Suffix (LPS) array.
    
    The LPS array tells us the length of the longest proper prefix of pattern[0..i]
    which is also a suffix of pattern[0..i].
    
    Args:
        pattern: The pattern string
        
    Returns:
        LPS array where lps[i] = length of longest proper prefix of pattern[0..i]
                                 that is also a suffix
                                 
    Example:
        pattern = "AABAAA"
        lps     = [0, 1, 0, 1, 2, 2]
        
        At index 4: "AABAA" has "AA" as both prefix and suffix, length = 2
    """
    m = len(pattern)
    lps = [0] * m
    length = 0  # Length of previous longest prefix suffix
    i = 1
    
    # lps[0] is always 0
    while i < m:
        if pattern[i] == pattern[length]:
            length += 1
            lps[i] = length
            i += 1
        else:
            # This is the key part of KMP
            if length != 0:
                # Try with previous longest prefix suffix
                length = lps[length - 1]
            else:
                lps[i] = 0
                i += 1
    
    return lps


def kmp_search(text: str, pattern: str) -> List[int]:
    """
    Find all occurrences of pattern in text using KMP algorithm.
    
    Args:
        text: The text to search in
        pattern: The pattern to search for
        
    Returns:
        List of starting indices where pattern is found
        
    Example:
        >>> kmp_search("AABAACAADAABAABA", "AABA")
        [0, 9, 12]
    """
    matches = []
    n = len(text)
    m = len(pattern)
    
    # Edge cases
    if m == 0 or m > n:
        return matches
    
    # Preprocess pattern to get LPS array
    lps = compute_lps_array(pattern)
    
    i = 0  # Index for text
    j = 0  # Index for pattern
    
    while i < n:
        if pattern[j] == text[i]:
            i += 1
            j += 1
        
        if j == m:
            # Pattern found at index i - j
            matches.append(i - j)
            j = lps[j - 1]  # Get next position from LPS array
        elif i < n and pattern[j] != text[i]:
            # Mismatch after j matches
            if j != 0:
                # Use LPS to skip characters
                j = lps[j - 1]
            else:
                i += 1
    
    return matches


def kmp_search_with_steps(text: str, pattern: str) -> tuple[List[int], List[dict], List[int]]:
    """
    KMP search with step-by-step tracking for visualization.
    
    Returns:
        Tuple of (matches, steps, lps_array)
    """
    matches = []
    steps = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return matches, steps, []
    
    lps = compute_lps_array(pattern)
    i = 0
    j = 0
    
    while i < n:
        step = {
            'text_pos': i,
            'pattern_pos': j,
            'text_char': text[i] if i < n else None,
            'pattern_char': pattern[j] if j < m else None,
            'match': text[i] == pattern[j] if i < n and j < m else False,
            'lps_value': lps[j - 1] if j > 0 else 0,
            'action': ''
        }
        
        if pattern[j] == text[i]:
            step['action'] = 'match'
            i += 1
            j += 1
        
        if j == m:
            matches.append(i - j)
            step['action'] = 'found'
            j = lps[j - 1]
        elif i < n and pattern[j] != text[i]:
            if j != 0:
                step['action'] = f'skip using LPS[{j-1}]={lps[j-1]}'
                j = lps[j - 1]
            else:
                step['action'] = 'advance'
                i += 1
        
        steps.append(step)
    
    return matches, steps, lps


if __name__ == "__main__":
    # Test the algorithm
    text = "AABAACAADAABAABA"
    pattern = "AABA"
    
    print(f"Text: {text}")
    print(f"Pattern: {pattern}")
    
    lps = compute_lps_array(pattern)
    print(f"LPS Array: {lps}")
    
    matches = kmp_search(text, pattern)
    print(f"Matches found at indices: {matches}")
    
    # Another test case
    text2 = "ABABDABACDABABCABAB"
    pattern2 = "ABABCABAB"
    print(f"\nText: {text2}")
    print(f"Pattern: {pattern2}")
    print(f"LPS Array: {compute_lps_array(pattern2)}")
    print(f"Matches found at indices: {kmp_search(text2, pattern2)}")

