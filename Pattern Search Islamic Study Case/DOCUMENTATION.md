# 📚 Dokumentasi Teknis - Studi Kasus Islami: Pattern Matching dalam Al-Quran

## 🎯 Overview

Proyek ini mengimplementasikan tiga algoritma pencarian string klasik untuk menganalisis teks Al-Quran:
- **KMP (Knuth-Morris-Pratt)**
- **Rabin-Karp**
- **Boyer-Moore**

## 🏗️ Arsitektur Proyek

### 1. Package Structure

```
src/
├── algorithms/              # Implementasi algoritma
│   ├── KMPAlgorithm.java
│   ├── RabinKarpAlgorithm.java
│   └── BoyerMooreAlgorithm.java
├── models/                  # Data models
│   ├── Ayah.java           # Representasi ayat
│   └── Surah.java          # Representasi surah
├── services/                # Business logic
│   └── QuranSearchService.java
├── utils/                   # Utilities
│   └── QuranDataLoader.java
├── Main.java               # Aplikasi utama
└── TestAlgorithms.java     # Unit tests
```

## 🔬 Algoritma yang Diimplementasikan

### 1. KMP (Knuth-Morris-Pratt)

**Kompleksitas Waktu:** O(n + m)  
**Kompleksitas Space:** O(m)

**Cara Kerja:**
1. Preprocessing: Membuat LPS (Longest Proper Prefix which is also Suffix) array
2. Menggunakan LPS untuk skip karakter yang sudah dicocokkan
3. Tidak pernah mundur pada text, hanya pada pattern

**Keunggulan:**
- Waktu linear yang dijamin
- Efisien untuk single pattern search
- Tidak ada worst case O(nm)

**Implementasi Khusus:**
```java
private static int[] computeLPSArray(String pattern)
```
Menghitung array yang menyimpan panjang longest proper prefix yang juga suffix.

### 2. Rabin-Karp

**Kompleksitas Waktu:** O(n + m) average, O(nm) worst case  
**Kompleksitas Space:** O(1)

**Cara Kerja:**
1. Menghitung hash value dari pattern
2. Rolling hash untuk setiap window di text
3. Jika hash match, verifikasi karakter per karakter

**Keunggulan:**
- Sangat efisien untuk multiple pattern search
- Mudah diparalelkan
- Bagus untuk plagiarism detection

**Implementasi Khusus:**
```java
public static List<PatternMatch> searchMultiplePatterns(String text, String[] patterns)
```
Mencari beberapa pattern sekaligus - ideal untuk pencarian tema.

### 3. Boyer-Moore

**Kompleksitas Waktu:** O(n/m) best case, O(nm) worst case  
**Kompleksitas Space:** O(k) where k = alphabet size

**Cara Kerja:**
1. Membandingkan pattern dari kanan ke kiri
2. Menggunakan Bad Character Rule
3. Menggunakan Good Suffix Rule (versi optimized)

**Keunggulan:**
- Tercepat dalam praktik untuk long patterns
- Skip banyak karakter dengan intelligent shifting
- Standar dalam aplikasi text editor

**Implementasi Khusus:**
```java
public static List<Integer> searchOptimized(String text, String pattern)
```
Versi dengan Good Suffix Rule untuk performa maksimal.

## 📊 Studi Kasus

### Case 1: Pencarian Kata "Rahman"

**Tujuan:** Mencari semua kemunculan kata "Rahman" (الرحمن) dalam Al-Quran

**Pembelajaran:**
- Implementasi basic pattern matching
- Handling case-insensitive search
- Menampilkan hasil dengan konteks ayat

**Code:**
```java
SearchResult result = searchService.searchWithKMP("rahman");
result.printDetails();
```

### Case 2: Perbandingan Algoritma

**Tujuan:** Membandingkan performa ketiga algoritma

**Pembelajaran:**
- Measuring execution time
- Analyzing trade-offs
- Understanding when to use which algorithm

**Hasil yang Diharapkan:**
- Boyer-Moore: Tercepat untuk long patterns
- KMP: Konsisten dan predictable
- Rabin-Karp: Competitive dengan preprocessing overhead

### Case 3: Pencarian Tema "Kesabaran"

**Tujuan:** Mencari ayat-ayat tentang kesabaran dengan multiple keywords

**Pembelajaran:**
- Multiple pattern matching
- Rabin-Karp advantage untuk multiple patterns
- Thematic analysis

**Keywords:** "sabar", "sabirin", "patience"

### Case 4: Analisis Frekuensi Kata

**Tujuan:** Menganalisis frekuensi kata-kata penting dalam Al-Quran

**Pembelajaran:**
- Statistical analysis
- Word frequency counting
- Insight tentang emphasis dalam Al-Quran

## 🎨 Design Patterns yang Digunakan

### 1. Service Layer Pattern
`QuranSearchService` memisahkan business logic dari presentation layer.

### 2. Data Transfer Object (DTO)
`SearchResult` dan `ThemeSearchResult` untuk transfer data.

### 3. Factory Pattern
`QuranDataLoader` sebagai factory untuk data Al-Quran.

### 4. Strategy Pattern (Implicit)
Berbagai algoritma dapat digunakan secara interchangeable.

## 🧪 Testing

### Unit Tests
`TestAlgorithms.java` berisi test cases untuk:

1. **Basic Functionality Tests**
   - Single pattern search
   - Multiple occurrences
   - Pattern not found

2. **Edge Cases**
   - Empty pattern
   - Pattern longer than text
   - Null handling
   - Identical text and pattern

3. **Special Cases**
   - Case insensitive search
   - Arabic text support
   - Multiple pattern search

### Menjalankan Tests
```bash
# Windows
test.bat

# Linux/Mac
./test.sh
```

## 📈 Performance Analysis

### Theoretical Complexity

| Algorithm   | Best Case | Average Case | Worst Case | Space  |
|-------------|-----------|--------------|------------|--------|
| KMP         | O(n)      | O(n+m)       | O(n+m)     | O(m)   |
| Rabin-Karp  | O(n+m)    | O(n+m)       | O(nm)      | O(1)   |
| Boyer-Moore | O(n/m)    | O(n+m)       | O(nm)      | O(k)   |

### Practical Observations

**KMP:**
- Konsisten untuk semua input
- Bagus untuk short patterns
- Overhead preprocessing minimal

**Rabin-Karp:**
- Excellent untuk multiple patterns
- Hash collision jarang terjadi
- Preprocessing ringan

**Boyer-Moore:**
- Dominant untuk long patterns
- Skip mechanism sangat efektif
- Preprocessing lebih complex

## 🌍 Internationalization

### Arabic Text Support

Proyek ini mendukung teks Arab dengan:
1. UTF-8 encoding
2. Right-to-left text handling
3. Transliterasi untuk kemudahan search

### Multilingual Search

Dapat mencari dalam:
- Teks Arab asli
- Transliterasi Latin
- Terjemahan Indonesia

## 🔄 Extensibility

### Adding New Algorithms

Untuk menambah algoritma baru:

1. Create new class in `algorithms/` package
2. Implement static `search()` method dengan signature:
   ```java
   public static List<Integer> search(String text, String pattern)
   ```
3. Add method di `QuranSearchService`
4. Update comparison method

### Adding New Data

Untuk menambah data Al-Quran:

1. Extend `QuranDataLoader.loadSampleQuranData()`
2. Follow the `Surah` and `Ayah` structure
3. Maintain UTF-8 encoding untuk Arabic text

## 🤝 Best Practices yang Diterapkan

### 1. SOLID Principles

- **Single Responsibility:** Each class has one clear purpose
- **Open/Closed:** Easy to extend with new algorithms
- **Dependency Inversion:** Service depends on abstractions

### 2. Clean Code

- Meaningful variable names
- Comprehensive comments
- Consistent formatting
- Self-documenting code

### 3. DRY (Don't Repeat Yourself)

- Reusable utility methods
- Common interfaces
- Shared data structures

### 4. Error Handling

- Null checks
- Empty input validation
- Graceful degradation

## 📖 Referensi

### Algoritma
1. Knuth, D. E., Morris, J. H., & Pratt, V. R. (1977). "Fast Pattern Matching in Strings"
2. Karp, R. M., & Rabin, M. O. (1987). "Efficient Randomized Pattern-Matching Algorithms"
3. Boyer, R. S., & Moore, J. S. (1977). "A Fast String Searching Algorithm"

### Islamic Studies
1. Al-Quran Digital Resources
2. Quranic Arabic Corpus
3. Tanzil Quran Text

## 🚀 Future Enhancements

### Possible Improvements

1. **Database Integration**
   - Full Quran database
   - Hadith corpus
   - Tafsir references

2. **Advanced Features**
   - Fuzzy matching for similar words
   - Root word analysis (Arabic morphology)
   - Semantic search

3. **UI/UX**
   - Web interface
   - Mobile app
   - Interactive visualization

4. **Performance**
   - Parallel processing
   - Caching mechanism
   - Index optimization

5. **Analytics**
   - Word cloud generation
   - Thematic mapping
   - Cross-reference analysis

## 💡 Learning Outcomes

Dari proyek ini, mahasiswa/developer akan belajar:

1. **Algoritma & Data Structures**
   - String matching algorithms
   - Time/space complexity analysis
   - Trade-offs in algorithm selection

2. **Software Engineering**
   - Object-oriented design
   - Clean code principles
   - Testing strategies

3. **Islamic Studies**
   - Structure of Al-Quran
   - Thematic analysis
   - Digital Islamic scholarship

4. **Practical Skills**
   - Java programming
   - UTF-8 and internationalization
   - Performance benchmarking

---

**Dibuat dengan ❤️ untuk pembelajaran dan pengembangan studi Islam**

