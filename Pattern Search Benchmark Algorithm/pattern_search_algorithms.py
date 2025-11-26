"""
Pattern/String Search Algorithms Collection
============================================
Koleksi algoritma pencarian pola/string yang paling umum digunakan.

Author: Pattern Search Benchmark
"""

from typing import List, Dict, Tuple
from collections import defaultdict


# ============================================================================
# 1. BRUTE FORCE / NAIVE ALGORITHM
# ============================================================================
def naive_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Naive/Brute Force untuk pencarian pola.
    
    Kompleksitas Waktu: O(n * m) - worst case
    Kompleksitas Ruang: O(1)
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    for i in range(n - m + 1):
        match = True
        for j in range(m):
            if text[i + j] != pattern[j]:
                match = False
                break
        if match:
            result.append(i)
    
    return result


# ============================================================================
# 2. KNUTH-MORRIS-PRATT (KMP) ALGORITHM
# ============================================================================
def compute_lps(pattern: str) -> List[int]:
    """
    Menghitung array Longest Proper Prefix which is also Suffix (LPS).
    
    Args:
        pattern: Pola yang akan dihitung LPS-nya
    
    Returns:
        Array LPS
    """
    m = len(pattern)
    lps = [0] * m
    length = 0
    i = 1
    
    while i < m:
        if pattern[i] == pattern[length]:
            length += 1
            lps[i] = length
            i += 1
        else:
            if length != 0:
                length = lps[length - 1]
            else:
                lps[i] = 0
                i += 1
    
    return lps


def kmp_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Knuth-Morris-Pratt (KMP) untuk pencarian pola.
    
    Kompleksitas Waktu: O(n + m)
    Kompleksitas Ruang: O(m)
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    lps = compute_lps(pattern)
    
    i = 0  # index untuk text
    j = 0  # index untuk pattern
    
    while i < n:
        if pattern[j] == text[i]:
            i += 1
            j += 1
        
        if j == m:
            result.append(i - j)
            j = lps[j - 1]
        elif i < n and pattern[j] != text[i]:
            if j != 0:
                j = lps[j - 1]
            else:
                i += 1
    
    return result


# ============================================================================
# 3. BOYER-MOORE ALGORITHM
# ============================================================================
def bad_character_table(pattern: str) -> Dict[str, int]:
    """
    Membuat tabel Bad Character untuk Boyer-Moore.
    
    Args:
        pattern: Pola yang akan dibuat tabelnya
    
    Returns:
        Dictionary dengan karakter sebagai key dan posisi terakhir sebagai value
    """
    table = {}
    m = len(pattern)
    
    for i in range(m - 1):
        table[pattern[i]] = i
    
    return table


def good_suffix_table(pattern: str) -> List[int]:
    """
    Membuat tabel Good Suffix untuk Boyer-Moore.
    
    Args:
        pattern: Pola yang akan dibuat tabelnya
    
    Returns:
        Array good suffix
    """
    m = len(pattern)
    good_suffix = [0] * (m + 1)
    border_pos = [0] * (m + 1)
    
    i = m
    j = m + 1
    border_pos[i] = j
    
    while i > 0:
        while j <= m and pattern[i - 1] != pattern[j - 1]:
            if good_suffix[j] == 0:
                good_suffix[j] = j - i
            j = border_pos[j]
        i -= 1
        j -= 1
        border_pos[i] = j
    
    j = border_pos[0]
    for i in range(m + 1):
        if good_suffix[i] == 0:
            good_suffix[i] = j
        if i == j:
            j = border_pos[j]
    
    return good_suffix


def boyer_moore_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Boyer-Moore untuk pencarian pola.
    
    Kompleksitas Waktu: O(n * m) - worst case, O(n/m) - best case
    Kompleksitas Ruang: O(m + σ) di mana σ adalah ukuran alfabet
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    bad_char = bad_character_table(pattern)
    good_suffix = good_suffix_table(pattern)
    
    i = 0
    while i <= n - m:
        j = m - 1
        
        while j >= 0 and pattern[j] == text[i + j]:
            j -= 1
        
        if j < 0:
            result.append(i)
            i += good_suffix[0]
        else:
            bad_char_shift = j - bad_char.get(text[i + j], -1)
            good_suffix_shift = good_suffix[j + 1]
            i += max(bad_char_shift, good_suffix_shift)
    
    return result


# ============================================================================
# 4. RABIN-KARP ALGORITHM
# ============================================================================
def rabin_karp_search(text: str, pattern: str, prime: int = 101) -> List[int]:
    """
    Algoritma Rabin-Karp untuk pencarian pola menggunakan hashing.
    
    Kompleksitas Waktu: O(n + m) - average case, O(n * m) - worst case
    Kompleksitas Ruang: O(1)
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
        prime: Bilangan prima untuk hashing
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    d = 256  # jumlah karakter dalam alfabet
    h = pow(d, m - 1) % prime
    
    pattern_hash = 0
    text_hash = 0
    
    # Hitung hash awal
    for i in range(m):
        pattern_hash = (d * pattern_hash + ord(pattern[i])) % prime
        text_hash = (d * text_hash + ord(text[i])) % prime
    
    # Slide pattern over text
    for i in range(n - m + 1):
        if pattern_hash == text_hash:
            # Verifikasi karakter per karakter untuk menghindari false positive
            if text[i:i + m] == pattern:
                result.append(i)
        
        # Hitung hash untuk window berikutnya
        if i < n - m:
            text_hash = (d * (text_hash - ord(text[i]) * h) + ord(text[i + m])) % prime
            if text_hash < 0:
                text_hash += prime
    
    return result


# ============================================================================
# 5. Z ALGORITHM
# ============================================================================
def compute_z_array(s: str) -> List[int]:
    """
    Menghitung Z-array untuk string s.
    Z[i] = panjang substring terpanjang mulai dari s[i] yang juga prefix dari s.
    
    Args:
        s: String yang akan dihitung Z-array-nya
    
    Returns:
        Z-array
    """
    n = len(s)
    z = [0] * n
    z[0] = n
    
    l, r = 0, 0
    for i in range(1, n):
        if i > r:
            l, r = i, i
            while r < n and s[r - l] == s[r]:
                r += 1
            z[i] = r - l
            r -= 1
        else:
            k = i - l
            if z[k] < r - i + 1:
                z[i] = z[k]
            else:
                l = i
                while r < n and s[r - l] == s[r]:
                    r += 1
                z[i] = r - l
                r -= 1
    
    return z


def z_algorithm_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Z untuk pencarian pola.
    
    Kompleksitas Waktu: O(n + m)
    Kompleksitas Ruang: O(n + m)
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    m = len(pattern)
    n = len(text)
    
    if m == 0 or m > n:
        return result
    
    # Gabungkan pattern dan text dengan separator khusus
    concat = pattern + "$" + text
    z = compute_z_array(concat)
    
    for i in range(m + 1, len(concat)):
        if z[i] == m:
            result.append(i - m - 1)
    
    return result


# ============================================================================
# 6. HORSPOOL ALGORITHM (Simplified Boyer-Moore)
# ============================================================================
def horspool_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Horspool (Boyer-Moore-Horspool) untuk pencarian pola.
    Versi sederhana dari Boyer-Moore yang hanya menggunakan bad character rule.
    
    Kompleksitas Waktu: O(n * m) - worst case, O(n/m) - best case
    Kompleksitas Ruang: O(σ) di mana σ adalah ukuran alfabet
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    # Buat tabel shift
    shift = defaultdict(lambda: m)
    for i in range(m - 1):
        shift[pattern[i]] = m - 1 - i
    
    i = 0
    while i <= n - m:
        j = m - 1
        while j >= 0 and pattern[j] == text[i + j]:
            j -= 1
        
        if j < 0:
            result.append(i)
            i += shift[text[i + m - 1]] if i + m < n else 1
        else:
            i += shift[text[i + m - 1]]
    
    return result


# ============================================================================
# 7. SUNDAY ALGORITHM
# ============================================================================
def sunday_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Sunday untuk pencarian pola.
    Mirip dengan Boyer-Moore tapi melihat karakter setelah window.
    
    Kompleksitas Waktu: O(n * m) - worst case, O(n/m) - best case
    Kompleksitas Ruang: O(σ) di mana σ adalah ukuran alfabet
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    # Buat tabel shift
    shift = defaultdict(lambda: m + 1)
    for i in range(m):
        shift[pattern[i]] = m - i
    
    i = 0
    while i <= n - m:
        j = 0
        while j < m and pattern[j] == text[i + j]:
            j += 1
        
        if j == m:
            result.append(i)
        
        if i + m < n:
            i += shift[text[i + m]]
        else:
            break
    
    return result


# ============================================================================
# 8. AHO-CORASICK ALGORITHM (Multiple Pattern Search)
# ============================================================================
class AhoCorasick:
    """
    Algoritma Aho-Corasick untuk pencarian multiple pattern.
    
    Kompleksitas Waktu: O(n + m + z) di mana z adalah jumlah matches
    Kompleksitas Ruang: O(m * σ) di mana m adalah total panjang patterns
    """
    
    def __init__(self):
        self.goto = [{}]
        self.fail = [0]
        self.output = [[]]
    
    def build(self, patterns: List[str]) -> None:
        """
        Membangun automaton dari list patterns.
        
        Args:
            patterns: List pola yang akan dicari
        """
        # Build goto function
        for pattern in patterns:
            state = 0
            for char in pattern:
                if char not in self.goto[state]:
                    self.goto.append({})
                    self.fail.append(0)
                    self.output.append([])
                    self.goto[state][char] = len(self.goto) - 1
                state = self.goto[state][char]
            self.output[state].append(pattern)
        
        # Build failure function menggunakan BFS
        from collections import deque
        queue = deque()
        
        for char, state in self.goto[0].items():
            queue.append(state)
        
        while queue:
            r = queue.popleft()
            for char, s in self.goto[r].items():
                queue.append(s)
                state = self.fail[r]
                while state != 0 and char not in self.goto[state]:
                    state = self.fail[state]
                self.fail[s] = self.goto[state].get(char, 0)
                self.output[s] = self.output[s] + self.output[self.fail[s]]
    
    def search(self, text: str) -> List[Tuple[int, str]]:
        """
        Mencari semua patterns dalam text.
        
        Args:
            text: String teks yang akan dicari
        
        Returns:
            List tuple (indeks, pattern) di mana pattern ditemukan
        """
        result = []
        state = 0
        
        for i, char in enumerate(text):
            while state != 0 and char not in self.goto[state]:
                state = self.fail[state]
            state = self.goto[state].get(char, 0)
            
            for pattern in self.output[state]:
                result.append((i - len(pattern) + 1, pattern))
        
        return result


def aho_corasick_search(text: str, patterns: List[str]) -> Dict[str, List[int]]:
    """
    Wrapper function untuk Aho-Corasick algorithm.
    
    Args:
        text: String teks yang akan dicari
        patterns: List pola yang dicari
    
    Returns:
        Dictionary dengan pattern sebagai key dan list indeks sebagai value
    """
    ac = AhoCorasick()
    ac.build(patterns)
    matches = ac.search(text)
    
    result = defaultdict(list)
    for idx, pattern in matches:
        result[pattern].append(idx)
    
    return dict(result)


# ============================================================================
# 9. BITAP ALGORITHM (Shift-Or / Shift-And)
# ============================================================================
def bitap_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Bitap (Shift-Or) untuk pencarian pola.
    Efektif untuk pattern pendek (< 64 karakter).
    
    Kompleksitas Waktu: O(n * m / w) di mana w adalah word size
    Kompleksitas Ruang: O(σ) di mana σ adalah ukuran alfabet
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n or m > 63:  # Batasan untuk integer 64-bit
        return result
    
    # Buat pattern bitmask untuk setiap karakter
    pattern_mask = defaultdict(lambda: ~0)
    for i, char in enumerate(pattern):
        pattern_mask[char] &= ~(1 << i)
    
    R = ~0  # Initial state (semua bit 1)
    
    for i, char in enumerate(text):
        R = (R << 1) | pattern_mask[char]
        
        if (R & (1 << (m - 1))) == 0:
            result.append(i - m + 1)
    
    return result


# ============================================================================
# 10. TWO-WAY ALGORITHM
# ============================================================================
def two_way_search(text: str, pattern: str) -> List[int]:
    """
    Algoritma Two-Way untuk pencarian pola.
    Digunakan dalam implementasi strstr() di glibc.
    
    Kompleksitas Waktu: O(n) - dengan preprocessing O(m)
    Kompleksitas Ruang: O(1)
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        List indeks di mana pola ditemukan
    """
    result = []
    n = len(text)
    m = len(pattern)
    
    if m == 0 or m > n:
        return result
    
    def max_suffix(pattern: str, reverse: bool = False) -> Tuple[int, int]:
        """Mencari maximal suffix dan periodnya."""
        m = len(pattern)
        ms = -1
        p = 1
        k = 1
        j = 0
        
        while j + k < m:
            a = pattern[j + k] if not reverse else pattern[m - 1 - (j + k)]
            b = pattern[ms + k] if not reverse else pattern[m - 1 - (ms + k)]
            
            if a < b:
                j += k
                k = 1
                p = j - ms
            elif a == b:
                if k == p:
                    j += p
                    k = 1
                else:
                    k += 1
            else:
                ms = j
                j = ms + 1
                p = 1
                k = 1
        
        return ms, p
    
    # Hitung critical position
    ms1, p1 = max_suffix(pattern, False)
    ms2, p2 = max_suffix(pattern, True)
    
    if ms1 >= ms2:
        ms, p = ms1, p1
    else:
        ms, p = ms2, p2
    
    # Tentukan apakah pattern periodik
    if pattern[:ms + 1] == pattern[p:p + ms + 1]:
        # Pattern periodik
        memory = -1
        i = 0
        while i <= n - m:
            j = max(ms, memory) + 1
            while j < m and pattern[j] == text[i + j]:
                j += 1
            
            if j < m:
                i += j - ms
                memory = -1
            else:
                j = ms
                while j > memory and pattern[j] == text[i + j]:
                    j -= 1
                
                if j <= memory:
                    result.append(i)
                
                i += p
                memory = m - p - 1
    else:
        # Pattern tidak periodik
        i = 0
        while i <= n - m:
            j = ms + 1
            while j < m and pattern[j] == text[i + j]:
                j += 1
            
            if j < m:
                i += j - ms
            else:
                j = ms
                while j >= 0 and pattern[j] == text[i + j]:
                    j -= 1
                
                if j < 0:
                    result.append(i)
                
                i += ms + 1
    
    return result


# ============================================================================
# UTILITY FUNCTIONS
# ============================================================================
def benchmark_algorithms(text: str, pattern: str) -> Dict[str, float]:
    """
    Membandingkan waktu eksekusi semua algoritma.
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        Dictionary dengan nama algoritma dan waktu eksekusi (ms)
    """
    import time
    
    algorithms = {
        "Naive": naive_search,
        "KMP": kmp_search,
        "Boyer-Moore": boyer_moore_search,
        "Rabin-Karp": rabin_karp_search,
        "Z Algorithm": z_algorithm_search,
        "Horspool": horspool_search,
        "Sunday": sunday_search,
        "Bitap": bitap_search,
        "Two-Way": two_way_search,
    }
    
    results = {}
    
    for name, func in algorithms.items():
        start = time.perf_counter()
        func(text, pattern)
        end = time.perf_counter()
        results[name] = (end - start) * 1000  # Convert to ms
    
    return results


def verify_algorithms(text: str, pattern: str) -> bool:
    """
    Verifikasi bahwa semua algoritma menghasilkan output yang sama.
    
    Args:
        text: String teks yang akan dicari
        pattern: Pola yang dicari
    
    Returns:
        True jika semua algoritma menghasilkan hasil yang sama
    """
    algorithms = [
        naive_search,
        kmp_search,
        boyer_moore_search,
        rabin_karp_search,
        z_algorithm_search,
        horspool_search,
        sunday_search,
        bitap_search,
        two_way_search,
    ]
    
    results = [sorted(func(text, pattern)) for func in algorithms]
    return all(r == results[0] for r in results)


# ============================================================================
# DEMO / EXAMPLE USAGE
# ============================================================================
if __name__ == "__main__":
    print("=" * 60)
    print("Pattern/String Search Algorithms Demo")
    print("=" * 60)
    
    # Test data
    text = "ABABDABACDABABCABAB"
    pattern = "ABABCABAB"
    
    print(f"\nText: {text}")
    print(f"Pattern: {pattern}")
    print("-" * 60)
    
    # Test each algorithm
    print("\n1. Naive Search:")
    print(f"   Positions: {naive_search(text, pattern)}")
    
    print("\n2. KMP Search:")
    print(f"   Positions: {kmp_search(text, pattern)}")
    
    print("\n3. Boyer-Moore Search:")
    print(f"   Positions: {boyer_moore_search(text, pattern)}")
    
    print("\n4. Rabin-Karp Search:")
    print(f"   Positions: {rabin_karp_search(text, pattern)}")
    
    print("\n5. Z Algorithm Search:")
    print(f"   Positions: {z_algorithm_search(text, pattern)}")
    
    print("\n6. Horspool Search:")
    print(f"   Positions: {horspool_search(text, pattern)}")
    
    print("\n7. Sunday Search:")
    print(f"   Positions: {sunday_search(text, pattern)}")
    
    print("\n8. Bitap Search:")
    print(f"   Positions: {bitap_search(text, pattern)}")
    
    print("\n9. Two-Way Search:")
    print(f"   Positions: {two_way_search(text, pattern)}")
    
    # Test Aho-Corasick (multiple patterns)
    print("\n10. Aho-Corasick (Multiple Patterns):")
    patterns = ["ABAB", "AB", "BAB"]
    print(f"    Patterns: {patterns}")
    ac_result = aho_corasick_search(text, patterns)
    for p, positions in ac_result.items():
        print(f"    '{p}' found at: {positions}")
    
    # Verify all algorithms produce same result
    print("\n" + "-" * 60)
    print("Verification: ", end="")
    if verify_algorithms(text, pattern):
        print("✓ All algorithms produce the same result!")
    else:
        print("✗ Algorithms produce different results!")
    
    # Benchmark
    print("\n" + "-" * 60)
    print("Benchmark Results:")
    benchmark = benchmark_algorithms(text, pattern)
    for name, time_ms in sorted(benchmark.items(), key=lambda x: x[1]):
        print(f"   {name:15s}: {time_ms:.4f} ms")
    
    print("\n" + "=" * 60)
    print("Demo completed!")

