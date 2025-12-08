# 🚀 Quick Start Guide

Panduan cepat untuk menjalankan Quran Search Web Application

## ⚡ Langkah Cepat (5 Menit)

### 1. Pastikan Prerequisites Terinstall

```bash
# Check Java
java -version
# Harus Java 8 atau lebih tinggi

# Check Maven
mvn -version
# Harus Maven 3.6 atau lebih tinggi
```

### 2. Masuk ke Direktori Web

```bash
cd "Pattern Search Islamic Study Case/web"
```

### 3. Jalankan Aplikasi

```bash
mvn spring-boot:run
```

**Tunggu sampai muncul pesan:**
```
Tomcat started on port(s): 8080
```

### 4. Buka Browser

```
http://localhost:8080
```

**Selesai! 🎉** Aplikasi sudah berjalan.

---

## 🔥 Cara Alternatif

### Menggunakan JAR File

```bash
# Build
mvn clean package

# Run
java -jar target/quran-search-web-2.0.0.jar
```

---

## 📱 Menggunakan Aplikasi

### 1. Pencarian Teks
1. Ketik kata atau frasa di search box
2. Pilih algoritma (default: KMP)
3. Pilih tipe pencarian (transliterasi/terjemahan/arab)
4. Klik **Cari**

### 2. Pencarian Lanjutan
- **Juz**: Cari berdasarkan Juz (1-30)
- **Tema**: Cari berdasarkan tema (Tawhid, Worship, dll)
- **Kata Kunci**: Cari berdasarkan kata kunci (Allah, Rahman, dll)
- **Sajdah**: Lihat semua ayat sajdah

### 3. Statistik
- Klik tab **Statistik** untuk melihat statistik Al-Quran
- Data real-time dari backend

### 4. Analisis Tema
- Klik tab **Tema** untuk analisis tematik
- Klik tema/kata kunci untuk search

---

## 🛑 Stop Aplikasi

Tekan `Ctrl + C` di terminal

---

## ❓ Masalah?

### Port 8080 Sudah Digunakan

Edit `src/main/resources/application.properties`:

```properties
server.port=9090
```

### Aplikasi Tidak Bisa Diakses

1. Cek apakah backend berjalan di terminal
2. Cek URL: `http://localhost:8080`
3. Cek console untuk error messages

### API Tidak Merespon

Buka browser developer tools (F12) dan cek Console untuk error messages.

---

## 📚 Dokumentasi Lengkap

Lihat `README_WEB_APLIKASI.md` untuk dokumentasi lengkap.

---

**Selamat Menggunakan! 🎉**
