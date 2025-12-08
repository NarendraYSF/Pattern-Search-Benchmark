# 🌐 Quran Search Web Application

Aplikasi Web untuk Pencarian Al-Quran dengan Pattern Matching Algorithms dan Enhanced Data Types

## 📋 Daftar Isi
- [Tentang](#tentang)
- [Fitur](#fitur)
- [Teknologi](#teknologi)
- [Instalasi](#instalasi)
- [Menjalankan Aplikasi](#menjalankan-aplikasi)
- [API Documentation](#api-documentation)
- [Struktur Proyek](#struktur-proyek)

---

## 🎯 Tentang

Aplikasi web untuk mencari dan menganalisis teks Al-Quran menggunakan 5 algoritma pattern matching yang berbeda. Dilengkapi dengan 50+ enhanced data types untuk analisis mendalam.

**Versi**: 2.0 (Web-based)  
**Tanggal**: 8 Desember 2025  
**Status**: Production Ready ✅

---

## ✨ Fitur

### 1. Pencarian Pattern Matching
- **5 Algoritma Tersedia:**
  - KMP (Knuth-Morris-Pratt)
  - Boyer-Moore
  - Rabin-Karp
  - Aho-Corasick
  - Suffix Array

### 2. Enhanced Data Types
- **50+ field data** untuk setiap ayat dan surah
- **Lokasi**: Juz, Halaman, Hizb, Manzil
- **Tematik**: Tema, Kata Kunci
- **Ritual**: Sajdah, Basmalah
- **Statistik**: Jumlah kata, huruf, waktu baca

### 3. Pencarian Multi-dimensi
- Pencarian teks (transliterasi, terjemahan, Arab)
- Pencarian berdasarkan Juz
- Pencarian berdasarkan Tema
- Pencarian berdasarkan Kata Kunci
- Pencarian ayat Sajdah

### 4. Analisis & Statistik
- Statistik keseluruhan Al-Quran
- Analisis frekuensi tema
- Analisis frekuensi kata kunci
- Visualisasi data

### 5. UI Modern
- Desain responsif (mobile-friendly)
- Antarmuka dalam Bahasa Indonesia
- Dark mode support (coming soon)
- Real-time search

---

## 🛠️ Teknologi

### Backend
- **Java 8+**
- **Spring Boot 2.7.14**
- **Maven** - Build tool
- **Jackson** - JSON processing

### Frontend
- **HTML5**
- **CSS3** (Modern layouts dengan Grid & Flexbox)
- **JavaScript ES6+** (Vanilla JS)
- **Font Awesome** - Icons

### Algorithms
- KMP Algorithm
- Boyer-Moore Algorithm
- Rabin-Karp Algorithm
- Aho-Corasick Algorithm
- Suffix Array Algorithm

---

## 📦 Instalasi

### Prerequisites
- Java Development Kit (JDK) 8 atau lebih tinggi
- Maven 3.6 atau lebih tinggi
- Git

### Langkah Instalasi

1. **Clone Repository**
```bash
cd "Pattern Search Islamic Study Case/web"
```

2. **Install Dependencies dengan Maven**
```bash
mvn clean install
```

3. **Verifikasi Installation**
```bash
mvn dependency:tree
```

---

## 🚀 Menjalankan Aplikasi

### Metode 1: Menggunakan Maven

```bash
mvn spring-boot:run
```

### Metode 2: Menggunakan JAR

```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/quran-search-web-2.0.0.jar
```

### Metode 3: Development Mode (dengan hot reload)

```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dspring.devtools.restart.enabled=true"
```

### Akses Aplikasi

Setelah aplikasi berjalan, buka browser dan akses:

```
http://localhost:8080
```

---

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/quran
```

### Endpoints

#### 1. Get All Surahs
```http
GET /api/quran/surahs
```

**Response:**
```json
[
  {
    "number": 1,
    "nameArabic": "الفاتحة",
    "nameEnglish": "Al-Fatihah",
    "meaning": "The Opening",
    "revelationType": "Makkiyah",
    "numberOfAyats": 7,
    "revelationOrder": 5,
    "primaryTheme": "Prayer and Guidance",
    "startJuz": 1,
    "endJuz": 1
  }
]
```

#### 2. Get Surah by Number
```http
GET /api/quran/surahs/{number}
```

**Example:**
```http
GET /api/quran/surahs/1
```

#### 3. Search Text
```http
POST /api/quran/search
Content-Type: application/json

{
  "query": "Allah",
  "algorithm": "kmp",
  "searchIn": "transliteration"
}
```

**Response:**
```json
{
  "query": "Allah",
  "algorithm": "kmp",
  "resultCount": 25,
  "results": [
    {
      "surahNumber": 1,
      "ayatNumber": 1,
      "arabicText": "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
      "transliteration": "Bismillahir Rahmanir Rahim",
      "translation": "Dengan nama Allah...",
      "reference": "1:1",
      "juzNumber": 1,
      "pageNumber": 1,
      "themes": ["Basmalah", "Divine Names"],
      "keywords": ["Allah", "Rahman", "Rahim"]
    }
  ]
}
```

#### 4. Search by Juz
```http
GET /api/quran/search/juz/{juzNumber}
```

**Example:**
```http
GET /api/quran/search/juz/1
```

#### 5. Search by Theme
```http
GET /api/quran/search/theme/{theme}
```

**Example:**
```http
GET /api/quran/search/theme/Tawhid
```

#### 6. Search by Keyword
```http
GET /api/quran/search/keyword/{keyword}
```

**Example:**
```http
GET /api/quran/search/keyword/Rahman
```

#### 7. Get Sajdah Verses
```http
GET /api/quran/search/sajdah
```

#### 8. Get Statistics
```http
GET /api/quran/statistics
```

**Response:**
```json
{
  "totalSurahs": 17,
  "totalAyats": 120,
  "totalWords": 500,
  "totalLetters": 2500,
  "estimatedReadingTime": 250.0,
  "makkiSurahs": 10,
  "madaniSurahs": 7,
  "sajdahCount": 0
}
```

#### 9. Get Theme Analysis
```http
GET /api/quran/themes
```

**Response:**
```json
{
  "topThemes": [
    {"theme": "Tawhid", "count": 15},
    {"theme": "Worship", "count": 12}
  ],
  "topKeywords": [
    {"keyword": "Allah", "count": 45},
    {"keyword": "Rahman", "count": 30}
  ]
}
```

---

## 📂 Struktur Proyek

```
web/
├── pom.xml                          # Maven configuration
├── src/
│   └── main/
│       ├── java/
│       │   └── com/islamic/study/
│       │       ├── QuranSearchWebApplication.java  # Main application
│       │       ├── controllers/
│       │       │   └── QuranSearchController.java  # REST API
│       │       ├── services/
│       │       │   ├── QuranDataService.java       # Business logic
│       │       │   └── QuranDataLoader.java        # Data loader
│       │       ├── models/
│       │       │   ├── Ayat.java                   # Ayat model
│       │       │   └── Surah.java                  # Surah model
│       │       ├── algorithms/
│       │       │   ├── KMPAlgorithm.java
│       │       │   ├── BoyerMooreAlgorithm.java
│       │       │   ├── RabinKarpAlgorithm.java
│       │       │   ├── AhoCorasickAlgorithm.java
│       │       │   └── SuffixArrayAlgorithm.java
│       │       └── dto/
│       │           ├── SearchRequestDTO.java
│       │           ├── SearchResponseDTO.java
│       │           ├── AyatDTO.java
│       │           ├── SurahDTO.java
│       │           └── StatisticsDTO.java
│       └── resources/
│           ├── application.properties              # Configuration
│           └── static/
│               ├── index.html                      # Main HTML
│               ├── css/
│               │   └── styles.css                  # Stylesheet
│               └── js/
│                   └── app.js                      # JavaScript
└── README_WEB_APLIKASI.md                          # This file
```

---

## 🎨 Fitur UI

### Halaman Utama
- **Pencarian**: Form pencarian dengan pilihan algoritma
- **Pencarian Lanjutan**: Quick filters (Juz, Tema, Kata Kunci, Sajdah)
- **Hasil Pencarian**: Menampilkan ayat dengan format yang indah

### Halaman Statistik
- Menampilkan statistik keseluruhan Al-Quran
- Visualisasi data dalam card format
- Real-time updates

### Halaman Tema
- Daftar tema teratas
- Daftar kata kunci teratas
- Clickable untuk search

### Halaman Tentang
- Informasi aplikasi
- Fitur-fitur yang tersedia
- Versi dan status

---

## 🔧 Konfigurasi

### application.properties

```properties
# Server Configuration
server.port=8080

# Encoding
server.servlet.encoding.charset=UTF-8

# JSON
spring.jackson.serialization.indent_output=true

# Logging
logging.level.com.islamic.study=DEBUG
```

### Custom Port

Untuk mengubah port, edit `application.properties`:

```properties
server.port=9090
```

Atau jalankan dengan parameter:

```bash
java -jar target/quran-search-web-2.0.0.jar --server.port=9090
```

---

## 🐛 Troubleshooting

### Port Already in Use

**Error**: `Port 8080 is already in use`

**Solusi**:
1. Ganti port di `application.properties`
2. Atau hentikan aplikasi yang menggunakan port 8080

### CORS Issues

Jika mengalami CORS errors, pastikan konfigurasi CORS di `QuranSearchWebApplication.java` sudah benar.

### API Not Responding

**Checklist**:
1. Pastikan backend berjalan di `http://localhost:8080`
2. Check console untuk error messages
3. Verifikasi API endpoint di browser: `http://localhost:8080/api/quran/surahs`

---

## 🚀 Deployment

### Build Production JAR

```bash
mvn clean package -DskipTests
```

### Run in Production

```bash
java -jar target/quran-search-web-2.0.0.jar
```

### Docker (Optional)

```dockerfile
FROM openjdk:8-jdk-alpine
COPY target/quran-search-web-2.0.0.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

```bash
docker build -t quran-search-web .
docker run -p 8080:8080 quran-search-web
```

---

## 📝 Development

### Hot Reload

Spring DevTools sudah dikonfigurasi untuk hot reload. Setiap perubahan akan otomatis restart aplikasi.

### Adding New Features

1. **Backend**: Tambah endpoint di `QuranSearchController.java`
2. **Frontend**: Update `app.js` untuk API calls
3. **UI**: Update `index.html` dan `styles.css`

---

## 🤝 Contributing

Untuk berkontribusi:
1. Fork repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

---

## 📄 License

Sama dengan proyek utama.

---

## 👥 Authors

- **Pattern Search Islamic Study Case Team**
- Versi Web: 2.0 (8 Desember 2025)

---

## 🙏 Acknowledgments

- Spring Boot Documentation
- Al-Quran Digital Resources
- Islamic Study Community

---

## 📞 Support

Untuk pertanyaan atau masalah:
1. Baca dokumentasi ini
2. Check API documentation
3. Review code examples
4. Create GitHub issue

---

**Selamat Menggunakan! 🎉**

Aplikasi ini menyediakan cara modern untuk mempelajari dan menganalisis Al-Quran dengan teknologi terkini.
