# 📖 Studi Kasus Islami: Analisis Teks Al-Quran Menggunakan Algoritma Pattern Matching

## 🎯 Deskripsi Proyek

Proyek ini merupakan implementasi berbagai algoritma pencarian string (pattern matching) untuk menganalisis teks Al-Quran. Sistem ini mendemonstrasikan penggunaan algoritma-algoritma klasik dalam konteks studi Islam.

## 🧮 Algoritma yang Diimplementasikan

1. **KMP (Knuth-Morris-Pratt)** - Pencarian pattern efisien dengan preprocessing
2. **Rabin-Karp** - Pencarian berbasis hashing untuk multiple patterns
3. **Boyer-Moore** - Algoritma tercepat untuk pencarian string dalam praktik

## 🌟 Fitur Utama

- ✅ Pencarian ayat berdasarkan kata kunci
- ✅ Analisis frekuensi kata dalam Al-Quran
- ✅ Pencarian tema/konsep tertentu
- ✅ Perbandingan kinerja algoritma
- ✅ Case-insensitive search dengan support Arabic text

## 📁 Struktur Proyek

```
src/
├── algorithms/          # Implementasi algoritma pattern matching
│   ├── KMPAlgorithm.java
│   ├── RabinKarpAlgorithm.java
│   └── BoyerMooreAlgorithm.java
├── models/             # Data models
│   ├── Ayah.java
│   └── Surah.java
├── services/           # Business logic
│   └── QuranSearchService.java
├── utils/              # Utility classes
│   └── QuranDataLoader.java
└── Main.java           # Entry point
```

## 🚀 Cara Menjalankan

```bash
# Compile
javac -d bin src/**/*.java

# Run
java -cp bin Main
```

## 📚 Studi Kasus

### 1. Pencarian Kata "Rahman" (الرحمن)
Mencari semua kemunculan kata "Rahman" dalam Al-Quran menggunakan ketiga algoritma.

### 2. Analisis Tema "Patience" (Sabar)
Mencari berbagai variasi kata yang berkaitan dengan kesabaran.

### 3. Perbandingan Performa Algoritma
Membandingkan waktu eksekusi dan efisiensi dari setiap algoritma.

## 💡 Manfaat Pembelajaran

- Memahami kompleksitas waktu O(n+m) dari KMP
- Mempelajari teknik hashing dalam Rabin-Karp
- Memahami konsep bad character dan good suffix dalam Boyer-Moore
- Aplikasi praktis algoritma dalam studi keislaman

## 🤲 Nilai Islami

Proyek ini menunjukkan bagaimana teknologi dan ilmu komputer dapat digunakan untuk mempermudah studi Al-Quran dan memperdalam pemahaman terhadap ayat-ayat suci.

---
**Dibuat untuk keperluan pembelajaran dan studi Islam**

