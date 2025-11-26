"""
Pattern Search Algorithms Module

This module contains implementations of various string pattern matching algorithms.
Each algorithm is optimized and documented with complexity analysis.
"""

from .naive import naive_search
from .kmp import kmp_search
from .boyer_moore import boyer_moore_search
from .rabin_karp import rabin_karp_search

__all__ = [
    'naive_search',
    'kmp_search',
    'boyer_moore_search',
    'rabin_karp_search'
]

