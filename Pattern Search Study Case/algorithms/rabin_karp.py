"""
Rabin-Karp String Search Algorithm

Uses rolling hash function to efficiently search for patterns.
Instead of comparing characters, compares hash values.

Algorithm:
1. Calculate hash value for pattern
2. Calculate hash for first window of text
3. Roll through text, updating hash efficiently
4. When hash matches, verify with character comparison (to avoid false positives)

Key Concept: Rolling Hash
- Hash for window [i+1, i+m] can be computed from hash of [i, i+m-1]
- This makes computing subsequent hashes O(1)

Time Complexity:
- Average Case: O(m + n)
- Worst Case: O(m * n) - when many hash collisions occur
- Preprocessing: O(m)

Space Complexity: O(1)

Best for:
- Multiple pattern search (can search for multiple patterns simultaneously)
- Plagiarism detection
- DNA sequence matching
- When many patterns need to be searched

Hash Collisions:
- Different strings can have same hash (spurious hits)
- Always verify with character comparison
- Choice of prime number and base affects collision rate

Reference:
Karp, R.M. and Rabin, M.O. (1987)
"Efficient Randomized Pattern-Matching Algorithms"
"""

from typing import List


class RabinKarp:
    """
    Rabin-Karp algorithm implementation using rolling hash.
    """
    
    def __init__(self, base: int = 256, prime: int = 101):
        """
        Initialize Rabin-Karp with hash parameters.
        
        Args:
            base: Base for hash calculation (typically alphabet size)
            prime: Prime number for modulo operation (reduces collisions)
        """
        self.base = base
        self.prime = prime
    
    def calculate_hash(self, string: str, length: int) -> int:
        """
        Calculate hash value for a string.
        
        Hash = (c[0] * base^(m-1) + c[1] * base^(m-2) + ... + c[m-1]) % prime
        
        Args:
            string: Input string
            length: Length of string to hash
            
        Returns:
            Hash value
        """
        hash_value = 0
        for i in range(length):
            hash_value = (hash_value * self.base + ord(string[i])) % self.prime
        return hash_value
    
    def recalculate_hash(self, old_hash: int, old_char: str, new_char: str, 
                        h: int) -> int:
        """
        Recalculate hash using rolling hash technique.
        
        Remove contribution of old_char and add contribution of new_char.
        
        Args:
            old_hash: Previous hash value
            old_char: Character being removed
            new_char: Character being added
            h: base^(m-1) % prime (precomputed)
            
        Returns:
            New hash value
        """
        # Remove old character
        new_hash = (old_hash - ord(old_char) * h) % self.prime
        # Add new character
        new_hash = (new_hash * self.base + ord(new_char)) % self.prime
        # Handle negative values
        new_hash = (new_hash + self.prime) % self.prime
        return new_hash


def rabin_karp_search(text: str, pattern: str, base: int = 256, 
                      prime: int = 101) -> List[int]:
    """
    Find all occurrences of pattern in text using Rabin-Karp algorithm.
    
    Args:
        text: The text to search in
        pattern: The pattern to search for
        base: Base for hash calculation (default 256 for extended ASCII)
        prime: Prime number for modulo operation
        
    Returns:
        List of starting indices where pattern is found
        
    Example:
        >>> rabin_karp_search("AABAACAADAABAABA", "AABA")
        [0, 9, 12]
    """
    matches = []
    n = len(text)
    m = len(pattern)
    
    # Edge cases
    if m == 0 or m > n:
        return matches
    
    rk = RabinKarp(base, prime)
    
    # Calculate hash for pattern and first window of text
    pattern_hash = rk.calculate_hash(pattern, m)
    text_hash = rk.calculate_hash(text, m)
    
    # Precompute base^(m-1) % prime for rolling hash
    h = 1
    for _ in range(m - 1):
        h = (h * base) % prime
    
    # Slide the pattern over text one by one
    for i in range(n - m + 1):
        # Check if hash values match
        if pattern_hash == text_hash:
            # Verify character by character (to handle hash collisions)
            if text[i:i + m] == pattern:
                matches.append(i)
        
        # Calculate hash for next window
        if i < n - m:
            text_hash = rk.recalculate_hash(
                text_hash, text[i], text[i + m], h
            )
    
    return matches


def rabin_karp_search_with_steps(text: str, pattern: str, base: int = 256,
                                 prime: int = 101) -> tuple[List[int], List[dict]]:
    """
    Rabin-Karp search with step-by-step tracking for visualization.
    
    Returns:
        Tuple of (matches, steps)
    """
    matches = []
    steps = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return matches, steps
    
    rk = RabinKarp(base, prime)
    
    pattern_hash = rk.calculate_hash(pattern, m)
    text_hash = rk.calculate_hash(text, m)
    
    h = 1
    for _ in range(m - 1):
        h = (h * base) % prime
    
    for i in range(n - m + 1):
        hash_match = pattern_hash == text_hash
        
        step = {
            'window_start': i,
            'window_end': i + m - 1,
            'text_window': text[i:i + m],
            'pattern_hash': pattern_hash,
            'text_hash': text_hash,
            'hash_match': hash_match,
            'verified': False,
            'action': ''
        }
        
        if hash_match:
            # Verify character by character
            if text[i:i + m] == pattern:
                matches.append(i)
                step['verified'] = True
                step['action'] = 'hash match + verified = FOUND!'
            else:
                step['action'] = 'hash match but verification failed (collision)'
        else:
            step['action'] = 'hash mismatch, rolling hash'
        
        steps.append(step)
        
        if i < n - m:
            text_hash = rk.recalculate_hash(text_hash, text[i], text[i + m], h)
    
    return matches, steps


def rabin_karp_multiple_patterns(text: str, patterns: List[str], 
                                 base: int = 256, prime: int = 101) -> dict:
    """
    Search for multiple patterns simultaneously using Rabin-Karp.
    
    This is one of the key advantages of Rabin-Karp - efficient multiple pattern search.
    
    Args:
        text: The text to search in
        patterns: List of patterns to search for
        base: Base for hash calculation
        prime: Prime number for modulo operation
        
    Returns:
        Dictionary mapping each pattern to list of match indices
        
    Example:
        >>> rabin_karp_multiple_patterns("AABAACAADAABAABA", ["AABA", "AAC", "BAA"])
        {'AABA': [0, 9, 12], 'AAC': [3], 'BAA': [2, 10]}
    """
    results = {pattern: [] for pattern in patterns}
    
    if not patterns:
        return results
    
    n = len(text)
    rk = RabinKarp(base, prime)
    
    # Group patterns by length for efficiency
    patterns_by_length = {}
    for pattern in patterns:
        m = len(pattern)
        if m not in patterns_by_length:
            patterns_by_length[m] = []
        patterns_by_length[m].append(pattern)
    
    # Search for each length group
    for m, pattern_group in patterns_by_length.items():
        if m > n:
            continue
        
        # Calculate hashes for all patterns of this length
        pattern_hashes = {pattern: rk.calculate_hash(pattern, m) 
                         for pattern in pattern_group}
        
        # Calculate hash for first window
        text_hash = rk.calculate_hash(text, m)
        
        # Precompute h
        h = 1
        for _ in range(m - 1):
            h = (h * base) % prime
        
        # Slide window
        for i in range(n - m + 1):
            # Check against all patterns with matching hash
            for pattern, pattern_hash in pattern_hashes.items():
                if text_hash == pattern_hash:
                    if text[i:i + m] == pattern:
                        results[pattern].append(i)
            
            # Roll hash
            if i < n - m:
                text_hash = rk.recalculate_hash(text_hash, text[i], 
                                               text[i + m], h)
    
    return results


if __name__ == "__main__":
    # Test single pattern search
    text = "AABAACAADAABAABA"
    pattern = "AABA"
    
    print(f"Text: {text}")
    print(f"Pattern: {pattern}")
    print(f"Matches found at indices: {rabin_karp_search(text, pattern)}")
    
    # Test multiple pattern search
    print("\n--- Multiple Pattern Search ---")
    patterns = ["AABA", "AAC", "BAA"]
    print(f"Text: {text}")
    print(f"Patterns: {patterns}")
    results = rabin_karp_multiple_patterns(text, patterns)
    for pat, matches in results.items():
        print(f"  '{pat}': {matches}")
    
    # Test with another example
    text2 = "GEEKS FOR GEEKS"
    pattern2 = "GEEK"
    print(f"\nText: {text2}")
    print(f"Pattern: {pattern2}")
    print(f"Matches found at indices: {rabin_karp_search(text2, pattern2)}")

