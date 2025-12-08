# 🌐 Quran Search Web Application

## 🚀 Quick Start

### Prerequisites
- Java 8+ installed
- Maven 3.6+ installed

### Install Maven (Windows)

**Option 1: Chocolatey (Recommended)**
```powershell
# Install Chocolatey first (if not already installed)
Set-ExecutionPolicy Bypass -Scope Process -Force
[System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# Install Maven
choco install maven
```

**Option 2: Manual Download**
1. Download from: https://maven.apache.org/download.cgi
2. Extract to: `C:\Program Files\Apache\maven`
3. Add to PATH: `%MAVEN_HOME%\bin`
4. Verify: `mvn -version`

### Run Application

**Method 1: Batch Script**
```bash
# Double-click
run-web.bat
```

**Method 2: Maven**
```bash
cd web
mvn spring-boot:run
```

**Method 3: JAR**
```bash
cd web
mvn clean package
java -jar target/quran-search-web-2.0.0.jar
```

### Access Application
```
http://localhost:8080
```

---

## ✨ Features

### 🔍 Pattern Matching Search
- **5 Algorithms**: KMP, Boyer-Moore, Rabin-Karp, Aho-Corasick, Suffix Array
- **3 Search Modes**: Arabic, Transliteration, Translation
- Real-time results

### 📊 Enhanced Data Types (50+ fields)
- **Location**: Juz, Page, Hizb, Manzil
- **Thematic**: Themes, Keywords
- **Ritual**: Sajdah indicators
- **Statistics**: Word/letter counts, reading time
- **Historical**: Context, Tafsir references

### 🎯 Multi-dimensional Search
- Text search
- Search by Juz
- Search by Theme
- Search by Keyword
- Sajdah verses filter

### 📈 Analytics & Statistics
- Overall Quran statistics
- Theme frequency analysis
- Keyword frequency analysis
- Interactive visualizations

### 🎨 Modern UI
- Responsive design (mobile, tablet, desktop)
- 100% Indonesian interface
- Clean and intuitive
- Smooth animations

---

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/quran
```

### Endpoints

#### Get All Surahs
```http
GET /api/quran/surahs
```

#### Get Surah Detail
```http
GET /api/quran/surahs/1
```

#### Search Text
```http
POST /api/quran/search
Content-Type: application/json

{
  "query": "Allah",
  "algorithm": "kmp",
  "searchIn": "transliteration"
}
```

#### Search by Juz
```http
GET /api/quran/search/juz/1
```

#### Search by Theme
```http
GET /api/quran/search/theme/Tawhid
```

#### Search by Keyword
```http
GET /api/quran/search/keyword/Rahman
```

#### Get Sajdah Verses
```http
GET /api/quran/search/sajdah
```

#### Get Statistics
```http
GET /api/quran/statistics
```

#### Get Theme Analysis
```http
GET /api/quran/themes
```

---

## 🛠️ Technology Stack

**Backend:**
- Java 8+
- Spring Boot 2.7.14
- Maven

**Frontend:**
- HTML5
- CSS3 (Flexbox, Grid, Animations)
- JavaScript ES6+
- Font Awesome 6.0

**Algorithms:**
- KMP Algorithm
- Boyer-Moore Algorithm
- Rabin-Karp Algorithm
- Aho-Corasick Algorithm
- Suffix Array Algorithm

---

## 📂 Project Structure

```
web/
├── pom.xml
├── README.md
├── QUICK_START.md
├── run-web.bat
├── build.bat
└── src/
    └── main/
        ├── java/com/islamic/study/
        │   ├── QuranSearchWebApplication.java
        │   ├── controllers/
        │   ├── services/
        │   ├── models/
        │   └── dto/
        └── resources/
            ├── application.properties
            └── static/
                ├── index.html
                ├── css/styles.css
                └── js/app.js
```

---

## 🎓 Usage Examples

### Search for "Allah"
1. Open `http://localhost:8080`
2. Type "Allah" in search box
3. Select algorithm (default: KMP)
4. Click "Cari"
5. View results

### Search by Juz
1. Click "Cari berdasarkan Juz" button
2. Enter Juz number (1-30)
3. View all verses in that Juz

### View Statistics
1. Click "Statistik" tab
2. View comprehensive Quran statistics

### Theme Analysis
1. Click "Tema" tab
2. Click any theme to search
3. View related verses

---

## 🔧 Configuration

Edit `src/main/resources/application.properties`:

```properties
# Change port
server.port=9090

# Enable debug logging
logging.level.com.islamic.study=DEBUG
```

---

## 🐛 Troubleshooting

**Port already in use:**
```properties
server.port=9090
```

**Maven not found:**
```bash
# Verify installation
mvn -version

# Add to PATH if needed
```

**Application won't start:**
- Check Java version: `java -version`
- Check Maven: `mvn -version`
- Check console for errors

---

## 📞 Support

- Read `README_WEB_APLIKASI.md` for detailed documentation
- Read `QUICK_START.md` for quick guide
- Check `SETUP_LENGKAP.txt` for setup details

---

**Version**: 2.0  
**Date**: December 8, 2025  
**Status**: ✅ Production Ready  
**Language**: Indonesian UI

**Selamat Menggunakan! 🎉**
