"""
Naive String Search Algorithm

The simplest pattern matching algorithm that checks for pattern at every position.

Algorithm:
1. Iterate through each position in text where pattern could start
2. For each position, compare pattern character by character
3. If all characters match, record the position
4. Continue until end of text

Time Complexity: O(m * n) where m = len(pattern), n = len(text)
Space Complexity: O(1)

Best for:
- Very short patterns
- Educational purposes
- When preprocessing overhead is not acceptable
"""

from typing import List


def naive_search(text: str, pattern: str) -> List[int]:
    """
    Find all occurrences of pattern in text using naive approach.
    
    Args:
        text: The text to search in
        pattern: The pattern to search for
        
    Returns:
        List of starting indices where pattern is found
        
    Example:
        >>> naive_search("AABAACAADAABAABA", "AABA")
        [0, 9, 12]
    """
    matches = []
    n = len(text)
    m = len(pattern)
    
    # Edge cases
    if m == 0 or m > n:
        return matches
    
    # Try every possible starting position
    for i in range(n - m + 1):
        # Check if pattern matches at position i
        match = True
        for j in range(m):
            if text[i + j] != pattern[j]:
                match = False
                break
        
        if match:
            matches.append(i)
    
    return matches


def naive_search_with_steps(text: str, pattern: str) -> tuple[List[int], List[dict]]:
    """
    Naive search with step-by-step tracking for visualization.
    
    Returns:
        Tuple of (matches, steps) where steps contains detailed execution info
    """
    matches = []
    steps = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return matches, steps
    
    for i in range(n - m + 1):
        comparisons = 0
        match = True
        
        for j in range(m):
            comparisons += 1
            step = {
                'text_pos': i + j,
                'pattern_pos': j,
                'text_char': text[i + j],
                'pattern_char': pattern[j],
                'match': text[i + j] == pattern[j],
                'window_start': i,
                'comparisons': comparisons
            }
            steps.append(step)
            
            if text[i + j] != pattern[j]:
                match = False
                break
        
        if match:
            matches.append(i)
    
    return matches, steps


if __name__ == "__main__":
    # Test the algorithm
    text = "AABAACAADAABAABA"
    pattern = "AABA"
    
    print(f"Text: {text}")
    print(f"Pattern: {pattern}")
    print(f"Matches found at indices: {naive_search(text, pattern)}")
    
    # Another test case
    text2 = "THIS IS A TEST TEXT FOR TESTING"
    pattern2 = "TEST"
    print(f"\nText: {text2}")
    print(f"Pattern: {pattern2}")
    print(f"Matches found at indices: {naive_search(text2, pattern2)}")

