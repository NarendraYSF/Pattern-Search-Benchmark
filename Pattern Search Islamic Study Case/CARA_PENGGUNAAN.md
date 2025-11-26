# 🚀 Cara Penggunaan - Studi Kasus Islami: Pattern Matching

## 📋 Prasyarat

Pastikan Anda sudah menginstall:
- **Java Development Kit (JDK) 8 atau lebih tinggi**
- Text editor atau IDE (opsional, tapi recommended)

### Cek Instalasi Java

```bash
java -version
javac -version
```

## 🔧 Langkah-Langkah Instalasi

### 1. Download/Clone Project
```bash
# Jika dari Git
git clone [repository-url]

# Atau extract dari ZIP file
```

### 2. Masuk ke Directory Project
```bash
cd "Pattern Search Islamic Study Case"
```

### 3. Compile Project

#### Windows:
```batch
compile.bat
```

#### Linux/Mac:
```bash
chmod +x compile.sh
./compile.sh
```

Output yang diharapkan:
```
✅ Compilation successful!
```

## ▶️ Menjalankan Aplikasi

### Menjalankan Aplikasi Utama

#### Windows:
```batch
run.bat
```

#### Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```

Atau manual:
```bash
java -cp bin Main
```

### Menjalankan Test Suite

#### Windows:
```batch
test.bat
```

#### Linux/Mac:
```bash
chmod +x test.sh
./test.sh
```

Atau manual:
```bash
java -cp bin TestAlgorithms
```

## 📱 Menu Aplikasi

Setelah aplikasi berjalan, Anda akan melihat menu:

```
═════════════════════════════════════════════════════════════
                         MENU UTAMA                          
═════════════════════════════════════════════════════════════
1. 🔍 Demo Pencarian Kata "Rahman"
2. ⚡ Demo Perbandingan Algoritma
3. 🎯 Demo Pencarian Tema "Kesabaran"
4. 📊 Demo Analisis Frekuensi Kata
5. 💬 Pencarian Custom
0. 🚪 Keluar
═════════════════════════════════════════════════════════════
```

### Demo 1: Pencarian Kata "Rahman"
- Mencari semua kemunculan kata "Rahman" dalam sample Al-Quran
- Menggunakan algoritma KMP
- Menampilkan ayat-ayat yang mengandung kata tersebut

**Contoh Output:**
```
QS 1:1
بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ
Bismillahir Rahmanir Rahim
Terjemahan: Dengan nama Allah Yang Maha Pengasih, Maha Penyayang
```

### Demo 2: Perbandingan Algoritma
- Membandingkan performa KMP, Rabin-Karp, dan Boyer-Moore
- Mencari kata "Allah" menggunakan ketiga algoritma
- Menampilkan waktu eksekusi masing-masing

**Contoh Output:**
```
╔════════════════════════════════════════════════════════════╗
║ Algoritma: KMP
║ Ayat ditemukan: 5
║ Waktu eksekusi: 0.2345 ms
╚════════════════════════════════════════════════════════════╝
```

### Demo 3: Pencarian Tema "Kesabaran"
- Mencari ayat tentang kesabaran dengan multiple keywords
- Keywords: "sabar", "sabirin", "patience"
- Menggunakan algoritma Rabin-Karp (optimal untuk multiple patterns)

### Demo 4: Analisis Frekuensi Kata
- Menganalisis frekuensi kata-kata penting: Allah, Rahman, Rahim, sabar, iman
- Menampilkan berapa kali masing-masing kata muncul
- Memberikan insight tentang emphasis dalam Al-Quran

**Contoh Output:**
```
╔════════════════════╦═══════════════╗
║ Kata               ║ Frekuensi     ║
╠════════════════════╬═══════════════╣
║ Allah              ║            12 ║
║ Rahman             ║             5 ║
║ Rahim              ║             4 ║
╚════════════════════╩═══════════════╝
```

### Demo 5: Pencarian Custom
- Input kata sendiri yang ingin dicari
- Pilih algoritma yang ingin digunakan
- Lihat hasil pencarian secara detail

## 🎓 Contoh Penggunaan Lengkap

### Skenario 1: Mencari Kata Tertentu

```java
// Di custom search, masukkan:
Masukkan kata: rahman
Pilih algoritma: 1 (KMP)

// Output akan menampilkan:
// - Jumlah ayat yang ditemukan
// - Detail ayat-ayat tersebut
// - Waktu eksekusi
```

### Skenario 2: Membandingkan Performa

```java
// Pilih menu 2 untuk melihat perbandingan
// Sistem akan otomatis membandingkan:
// - KMP Algorithm
// - Rabin-Karp Algorithm
// - Boyer-Moore Algorithm

// Anda akan melihat algoritma mana yang tercepat
// untuk dataset yang digunakan
```

### Skenario 3: Analisis Tema

```java
// Pilih menu 3 untuk analisis tema kesabaran
// Sistem akan mencari berbagai variasi kata:
// - "sabar" (bahasa Indonesia)
// - "sabirin" (bahasa Arab)
// - "patience" (bahasa Inggris)

// Menampilkan semua ayat yang relevan
```

## 🔍 Tips Penggunaan

### 1. Pencarian Case-Insensitive
Semua pencarian otomatis case-insensitive, jadi:
- "Rahman" = "rahman" = "RAHMAN"

### 2. Pencarian dalam Multiple Bahasa
Anda bisa mencari dalam:
- **Arabic text**: الرحمن
- **Transliteration**: Rahman
- **Translation**: Pengasih

### 3. Performance Tips
- **KMP**: Terbaik untuk single pattern, short text
- **Rabin-Karp**: Terbaik untuk multiple patterns
- **Boyer-Moore**: Terbaik untuk long patterns, long text

## 📊 Memahami Output

### Informasi yang Ditampilkan

1. **Reference**: Format QS Surah:Ayah (contoh: QS 1:1)
2. **Arabic Text**: Teks Arab asli dari ayat
3. **Transliteration**: Pelafalan dalam huruf Latin
4. **Translation**: Terjemahan dalam Bahasa Indonesia
5. **Execution Time**: Waktu yang dibutuhkan algoritma (dalam milliseconds)

### Interpretasi Performa

- **< 1 ms**: Sangat cepat
- **1-5 ms**: Cepat
- **5-10 ms**: Normal
- **> 10 ms**: Mungkin perlu optimasi (untuk dataset kecil)

## 🐛 Troubleshooting

### Error: "Could not find or load main class"

**Solusi:**
```bash
# Pastikan Anda di directory yang benar
cd "Pattern Search Islamic Study Case"

# Compile ulang
compile.bat  # atau ./compile.sh
```

### Error: "javac is not recognized"

**Solusi:**
- Install JDK
- Tambahkan Java ke PATH environment variable

### Karakter Arab Tidak Muncul dengan Benar

**Solusi:**
- Pastikan terminal/console support UTF-8
- Di Windows: `chcp 65001`
- Gunakan terminal yang mendukung Unicode

### Tests Gagal

**Solusi:**
```bash
# Hapus folder bin dan compile ulang
rmdir /s bin  # Windows
rm -rf bin    # Linux/Mac

# Compile ulang
compile.bat   # atau ./compile.sh
```

## 📚 Untuk Pembelajaran Lebih Lanjut

### File-file Penting untuk Dipelajari

1. **README.md**: Overview project
2. **DOCUMENTATION.md**: Dokumentasi teknis lengkap
3. **src/algorithms/**: Implementasi algoritma
4. **src/services/**: Business logic
5. **src/Main.java**: Entry point aplikasi

### Modifikasi dan Ekstensi

#### Menambah Data Al-Quran:
Edit file: `src/utils/QuranDataLoader.java`

#### Menambah Algoritma Baru:
1. Buat class baru di `src/algorithms/`
2. Implement method `search(String text, String pattern)`
3. Tambahkan ke `QuranSearchService`

#### Customize Menu:
Edit file: `src/Main.java`

## 🤲 Nilai Islami

Proyek ini dibuat untuk:
1. **Mempermudah studi Al-Quran** dengan teknologi
2. **Mengintegrasikan ilmu komputer dengan Islamic studies**
3. **Memahami patterns dan themes** dalam Al-Quran
4. **Mendekatkan diri kepada Allah** melalui analisis ayat-ayat-Nya

---

## 📞 Support

Jika ada pertanyaan atau masalah:
1. Baca DOCUMENTATION.md untuk detail teknis
2. Cek troubleshooting guide di atas
3. Review source code untuk memahami implementasi

## 🎯 Next Steps

Setelah berhasil menjalankan aplikasi:
1. ✅ Coba semua menu demo (1-4)
2. ✅ Lakukan pencarian custom dengan kata pilihan Anda
3. ✅ Pelajari source code untuk memahami algoritma
4. ✅ Modifikasi dan tambahkan fitur baru
5. ✅ Tambahkan lebih banyak data Al-Quran

---

**بارك الله فيكم - Barakallahu Fiikum**  
**Semoga bermanfaat untuk pembelajaran dan studi Islam**

