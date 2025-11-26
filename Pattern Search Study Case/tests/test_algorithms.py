"""
Comprehensive test suite for pattern search algorithms.

Tests all algorithms for:
- Correctness
- Edge cases
- Various input types
- Consistency across algorithms
"""

import pytest
from algorithms import naive_search, kmp_search, boyer_moore_search, rabin_karp_search


# Collect all algorithms to test
ALGORITHMS = {
    'naive': naive_search,
    'kmp': kmp_search,
    'boyer_moore': boyer_moore_search,
    'rabin_karp': rabin_karp_search
}


class TestBasicFunctionality:
    """Test basic pattern matching functionality."""
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_simple_match(self, algorithm):
        """Test simple pattern match."""
        text = "AABAACAADAABAABA"
        pattern = "AABA"
        result = algorithm(text, pattern)
        assert result == [0, 9, 12], f"Expected [0, 9, 12], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_no_match(self, algorithm):
        """Test when pattern is not found."""
        text = "AABAACAADAABAABA"
        pattern = "XYZ"
        result = algorithm(text, pattern)
        assert result == [], f"Expected [], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_single_character_pattern(self, algorithm):
        """Test single character pattern."""
        text = "AABAACAADAABAABA"
        pattern = "A"
        result = algorithm(text, pattern)
        assert result == [0, 1, 3, 4, 6, 9, 10, 12, 13, 15], f"Got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_pattern_at_start(self, algorithm):
        """Test pattern at the beginning."""
        text = "PATTERN IN TEXT"
        pattern = "PATTERN"
        result = algorithm(text, pattern)
        assert result == [0], f"Expected [0], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_pattern_at_end(self, algorithm):
        """Test pattern at the end."""
        text = "TEXT WITH PATTERN"
        pattern = "PATTERN"
        result = algorithm(text, pattern)
        assert result == [10], f"Expected [10], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_overlapping_matches(self, algorithm):
        """Test overlapping pattern matches."""
        text = "AAAAA"
        pattern = "AA"
        result = algorithm(text, pattern)
        assert result == [0, 1, 2, 3], f"Expected [0, 1, 2, 3], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_entire_text_is_pattern(self, algorithm):
        """Test when pattern is the entire text."""
        text = "PATTERN"
        pattern = "PATTERN"
        result = algorithm(text, pattern)
        assert result == [0], f"Expected [0], got {result}"


class TestEdgeCases:
    """Test edge cases and boundary conditions."""
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_empty_pattern(self, algorithm):
        """Test with empty pattern."""
        text = "SOME TEXT"
        pattern = ""
        result = algorithm(text, pattern)
        assert result == [], f"Expected [], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_empty_text(self, algorithm):
        """Test with empty text."""
        text = ""
        pattern = "PATTERN"
        result = algorithm(text, pattern)
        assert result == [], f"Expected [], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_pattern_longer_than_text(self, algorithm):
        """Test when pattern is longer than text."""
        text = "SHORT"
        pattern = "VERY LONG PATTERN"
        result = algorithm(text, pattern)
        assert result == [], f"Expected [], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_single_character_text(self, algorithm):
        """Test with single character text."""
        text = "A"
        pattern = "A"
        result = algorithm(text, pattern)
        assert result == [0], f"Expected [0], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_repeated_characters(self, algorithm):
        """Test with text of repeated characters."""
        text = "AAAAAAAAAA"
        pattern = "AAA"
        result = algorithm(text, pattern)
        assert result == [0, 1, 2, 3, 4, 5, 6, 7], f"Got {result}"


class TestSpecialCases:
    """Test special cases and different character types."""
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_case_sensitive(self, algorithm):
        """Test that search is case-sensitive."""
        text = "AbCdEf aBcDeF"
        pattern = "AbC"
        result = algorithm(text, pattern)
        assert result == [0], f"Expected [0], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_special_characters(self, algorithm):
        """Test with special characters."""
        text = "Hello, World! How are you?"
        pattern = ", "
        result = algorithm(text, pattern)
        assert 5 in result, f"Expected 5 in {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_numbers(self, algorithm):
        """Test with numeric patterns."""
        text = "123456789012345"
        pattern = "123"
        result = algorithm(text, pattern)
        assert result == [0, 9], f"Expected [0, 9], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_whitespace(self, algorithm):
        """Test patterns with whitespace."""
        text = "word1 word2 word3"
        pattern = " word"
        result = algorithm(text, pattern)
        assert result == [5, 11], f"Expected [5, 11], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_unicode_characters(self, algorithm):
        """Test with Unicode characters."""
        text = "Hello 世界 World"
        pattern = "世界"
        result = algorithm(text, pattern)
        assert result == [6], f"Expected [6], got {result}"


class TestDNASequences:
    """Test with DNA-like sequences (common use case)."""
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_dna_simple(self, algorithm):
        """Test simple DNA pattern."""
        text = "ATCGATCGATCG"
        pattern = "ATCG"
        result = algorithm(text, pattern)
        assert result == [0, 4, 8], f"Expected [0, 4, 8], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_dna_no_match(self, algorithm):
        """Test DNA pattern not found."""
        text = "ATATATATAT"
        pattern = "GC"
        result = algorithm(text, pattern)
        assert result == [], f"Expected [], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_dna_long_sequence(self, algorithm):
        """Test with longer DNA sequence."""
        text = "GATCGATCGATCGAAATCG" * 10
        pattern = "GATCG"
        result = algorithm(text, pattern)
        # Should find multiple matches
        assert len(result) >= 30, f"Expected at least 30 matches, got {len(result)}"


class TestConsistency:
    """Test that all algorithms produce the same results."""
    
    def test_all_algorithms_agree_simple(self):
        """Verify all algorithms return same results for simple case."""
        text = "AABAACAADAABAABA"
        pattern = "AABA"
        
        results = [algo(text, pattern) for algo in ALGORITHMS.values()]
        
        # All results should be identical
        first_result = results[0]
        for result in results[1:]:
            assert result == first_result, f"Algorithms disagree: {results}"
    
    def test_all_algorithms_agree_complex(self):
        """Verify all algorithms agree on complex case."""
        text = "THE QUICK BROWN FOX JUMPS OVER THE LAZY DOG" * 5
        pattern = "THE"
        
        results = [algo(text, pattern) for algo in ALGORITHMS.values()]
        
        first_result = results[0]
        for result in results[1:]:
            assert result == first_result, f"Algorithms disagree: {results}"
    
    def test_all_algorithms_agree_no_match(self):
        """Verify all algorithms agree when no match."""
        text = "ABCDEFGHIJKLMNOP"
        pattern = "XYZ"
        
        results = [algo(text, pattern) for algo in ALGORITHMS.values()]
        
        for result in results:
            assert result == [], f"Expected empty list, got {result}"


class TestPerformanceCharacteristics:
    """Test that algorithms have expected performance characteristics."""
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_worst_case_input(self, algorithm):
        """Test with worst-case input pattern."""
        # Worst case: many partial matches
        text = "A" * 1000 + "B"
        pattern = "A" * 10 + "B"
        result = algorithm(text, pattern)
        assert result == [991], f"Expected [991], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_large_text(self, algorithm):
        """Test with large text."""
        text = "ABC" * 1000
        pattern = "ABC"
        result = algorithm(text, pattern)
        assert len(result) == 1000, f"Expected 1000 matches, got {len(result)}"


class TestRealWorldScenarios:
    """Test real-world use cases."""
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_word_in_sentence(self, algorithm):
        """Test finding words in sentences."""
        text = "The quick brown fox jumps over the lazy dog"
        pattern = "quick"
        result = algorithm(text, pattern)
        assert result == [4], f"Expected [4], got {result}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_email_pattern(self, algorithm):
        """Test finding pattern in email-like text."""
        text = "user@example.com and admin@example.com"
        pattern = "@example.com"
        result = algorithm(text, pattern)
        assert len(result) == 2, f"Expected 2 matches, got {len(result)}"
    
    @pytest.mark.parametrize("algorithm", ALGORITHMS.values(), ids=ALGORITHMS.keys())
    def test_repeated_word(self, algorithm):
        """Test finding repeated words."""
        text = "test test test"
        pattern = "test"
        result = algorithm(text, pattern)
        assert result == [0, 5, 10], f"Expected [0, 5, 10], got {result}"


# Additional helper tests for specific algorithms

class TestKMPSpecific:
    """Tests specific to KMP algorithm."""
    
    def test_lps_array_computation(self):
        """Test LPS array computation."""
        from algorithms.kmp import compute_lps_array
        
        # Test case 1
        pattern = "AABAAA"
        lps = compute_lps_array(pattern)
        assert lps == [0, 1, 0, 1, 2, 2], f"Expected [0, 1, 0, 1, 2, 2], got {lps}"
        
        # Test case 2
        pattern = "ABABC"
        lps = compute_lps_array(pattern)
        assert lps == [0, 0, 1, 2, 0], f"Expected [0, 0, 1, 2, 0], got {lps}"
        
        # Test case 3
        pattern = "AAAA"
        lps = compute_lps_array(pattern)
        assert lps == [0, 1, 2, 3], f"Expected [0, 1, 2, 3], got {lps}"


class TestBoyerMooreSpecific:
    """Tests specific to Boyer-Moore algorithm."""
    
    def test_bad_character_table(self):
        """Test bad character table construction."""
        from algorithms.boyer_moore import build_bad_character_table
        
        pattern = "EXAMPLE"
        bad_char = build_bad_character_table(pattern)
        
        assert bad_char['E'] == 6, f"Expected E at position 6"
        assert bad_char['X'] == 1, f"Expected X at position 1"
        assert bad_char['A'] == 2, f"Expected A at position 2"


class TestRabinKarpSpecific:
    """Tests specific to Rabin-Karp algorithm."""
    
    def test_multiple_patterns(self):
        """Test multiple pattern search."""
        from algorithms.rabin_karp import rabin_karp_multiple_patterns
        
        text = "AABAACAADAABAABA"
        patterns = ["AABA", "AAC", "BAA"]
        results = rabin_karp_multiple_patterns(text, patterns)
        
        assert results["AABA"] == [0, 9, 12]
        assert results["AAC"] == [3]
        assert "BAA" in results  # Should find at least once


if __name__ == "__main__":
    # Run tests with pytest
    pytest.main([__file__, "-v"])

