import models.Ayat;
import models.Surah;
import utils.QuranDataLoader;
import java.util.List;

/**
 * Demonstrasi penggunaan tipe data yang diperluas dalam study case
 * Demo berbagai fitur baru seperti Juz, Page, Themes, Keywords, dll.
 */
public class EnhancedDataTypesDemo {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("  DEMONSTRASI TIPE DATA YANG DIPERLUAS - Islamic Study Case");
        System.out.println("=".repeat(80));
        System.out.println();
        
        List<Surah> surahs = QuranDataLoader.loadSampleQuranData();
        
        // Demo 1: Informasi Surah dengan Data yang Diperluas
        demonstrateSurahEnhancedData(surahs);
        
        // Demo 2: Informasi Ayat dengan Data yang Diperluas
        demonstrateAyatEnhancedData(surahs);
        
        // Demo 3: Pencarian berdasarkan Juz
        searchByJuz(surahs, 1);
        
        // Demo 4: Pencarian berdasarkan Tema
        searchByTheme(surahs, "Tawhid");
        
        // Demo 5: Pencarian berdasarkan Kata Kunci
        searchByKeyword(surahs, "Rahman");
        
        // Demo 6: Mencari ayat dengan Sajdah
        findSajdahVerses(surahs);
        
        // Demo 7: Ringkasan Statistik
        displayStatistics(surahs);
        
        // Demo 8: Analisis Tematik
        thematicAnalysis(surahs);
    }
    
    /**
     * Demo 1: Menampilkan informasi Surah dengan data yang diperluas
     */
    private static void demonstrateSurahEnhancedData(List<Surah> surahs) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 1: DATA SURAH YANG DIPERLUAS");
        System.out.println("=".repeat(80));
        
        Surah alFatihah = surahs.get(0);
        System.out.println("\n" + alFatihah);
        
        System.out.println("\nInformasi Detail:");
        System.out.println("  - Nama Alternatif: " + String.join(", ", alFatihah.getAlternateNames()));
        System.out.println("  - Pesan Utama: " + alFatihah.getKeyMessage());
        System.out.println("  - Latar Belakang Historis: " + alFatihah.getHistoricalBackground());
        
        if (!alFatihah.getSubThemes().isEmpty()) {
            System.out.println("  - Sub-tema: " + String.join(", ", alFatihah.getSubThemes()));
        }
        
        if (!alFatihah.getFamousAyats().isEmpty()) {
            System.out.println("  - Ayat Terkenal: " + String.join(", ", alFatihah.getFamousAyats()));
        }
    }
    
    /**
     * Demo 2: Menampilkan informasi Ayat dengan data yang diperluas
     */
    private static void demonstrateAyatEnhancedData(List<Surah> surahs) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 2: DATA AYAT YANG DIPERLUAS");
        System.out.println("=".repeat(80));
        
        Surah alBaqarah = surahs.stream()
            .filter(s -> s.getNumber() == 2)
            .findFirst()
            .orElse(null);
        
        if (alBaqarah != null && !alBaqarah.getAyats().isEmpty()) {
            Ayat ayatKursi = alBaqarah.getAyats().get(0); // Ayat 255
            System.out.println("\n" + ayatKursi);
            
            System.out.println("\nMetadata yang Diperluas:");
            System.out.println("  - Lokasi: Juz " + ayatKursi.getJuzNumber() + 
                             ", Halaman " + ayatKursi.getPageNumber());
            System.out.println("  - Tema: " + String.join(", ", ayatKursi.getThemes()));
            System.out.println("  - Kata Kunci: " + String.join(", ", ayatKursi.getKeywords()));
            System.out.println("  - Konteks Historis: " + ayatKursi.getHistoricalContext());
            
            if (!ayatKursi.getTafsirReference().isEmpty()) {
                System.out.println("  - Referensi Tafsir: " + ayatKursi.getTafsirReference());
            }
        }
    }
    
    /**
     * Demo 3: Mencari ayat berdasarkan Juz
     */
    private static void searchByJuz(List<Surah> surahs, int juzNumber) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 3: PENCARIAN BERDASARKAN JUZ - Juz " + juzNumber);
        System.out.println("=".repeat(80));
        
        int count = 0;
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getJuzNumber() == juzNumber) {
                    if (count < 5) { // Batasi tampilan ke 5 hasil
                        System.out.println("\n" + ayat.getReference() + " - " + 
                                         ayat.getTransliteration().substring(0, 
                                         Math.min(50, ayat.getTransliteration().length())) + "...");
                    }
                    count++;
                }
            }
        }
        System.out.println("\nTotal ayat dalam Juz " + juzNumber + ": " + count);
    }
    
    /**
     * Demo 4: Mencari ayat berdasarkan tema
     */
    private static void searchByTheme(List<Surah> surahs, String theme) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 4: PENCARIAN BERDASARKAN TEMA - \"" + theme + "\"");
        System.out.println("=".repeat(80));
        
        int count = 0;
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getThemes().stream()
                    .anyMatch(t -> t.toLowerCase().contains(theme.toLowerCase()))) {
                    System.out.println("\n[" + ayat.getReference() + "] " + 
                                     ayat.getTransliteration());
                    System.out.println("  Tema: " + String.join(", ", ayat.getThemes()));
                    count++;
                }
            }
        }
        System.out.println("\nTotal ayat dengan tema \"" + theme + "\": " + count);
    }
    
    /**
     * Demo 5: Mencari ayat berdasarkan kata kunci
     */
    private static void searchByKeyword(List<Surah> surahs, String keyword) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 5: PENCARIAN BERDASARKAN KATA KUNCI - \"" + keyword + "\"");
        System.out.println("=".repeat(80));
        
        int count = 0;
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getKeywords().stream()
                    .anyMatch(k -> k.toLowerCase().contains(keyword.toLowerCase()))) {
                    System.out.println("\n[" + ayat.getReference() + "] " + 
                                     surah.getNameEnglish());
                    System.out.println("  " + ayat.getTranslation());
                    System.out.println("  Kata Kunci: " + String.join(", ", ayat.getKeywords()));
                    count++;
                    
                    if (count >= 5) break; // Batasi ke 5 hasil
                }
            }
            if (count >= 5) break;
        }
        System.out.println("\nMenampilkan 5 dari banyak ayat dengan kata kunci \"" + keyword + "\"");
    }
    
    /**
     * Demo 6: Mencari ayat yang memiliki sajdah
     */
    private static void findSajdahVerses(List<Surah> surahs) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 6: AYAT DENGAN SAJDAH");
        System.out.println("=".repeat(80));
        
        int count = 0;
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.hasSajdah()) {
                    System.out.println("\n[" + ayat.getReference() + "] " + 
                                     surah.getNameEnglish() + " - " + ayat.getSajdahType());
                    System.out.println("  " + ayat.getTransliteration());
                    count++;
                }
            }
        }
        
        if (count == 0) {
            System.out.println("\nTidak ada ayat sajdah dalam data sampel saat ini.");
            System.out.println("Catatan: Ayat sajdah dapat ditambahkan menggunakan ayat.setSajdah(true, \"recommended\")");
        } else {
            System.out.println("\nTotal ayat sajdah ditemukan: " + count);
        }
    }
    
    /**
     * Demo 7: Menampilkan statistik keseluruhan
     */
    private static void displayStatistics(List<Surah> surahs) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 7: ANALISIS STATISTIK");
        System.out.println("=".repeat(80));
        
        int totalSurahs = surahs.size();
        int totalAyats = 0;
        int totalWords = 0;
        int totalLetters = 0;
        double totalReadingTime = 0;
        int makkiSurahs = 0;
        int madaniSurahs = 0;
        
        for (Surah surah : surahs) {
            totalAyats += surah.getAyats().size();
            totalWords += surah.getTotalWords();
            totalLetters += surah.getTotalLetters();
            totalReadingTime += surah.getEstimatedReadingTime();
            
            if (surah.getRevelationType().equalsIgnoreCase("Makkiyah")) {
                makkiSurahs++;
            } else {
                madaniSurahs++;
            }
        }
        
        System.out.println("\nStatistik Umum:");
        System.out.println("  - Total Surah: " + totalSurahs);
        System.out.println("  - Total Ayat: " + totalAyats);
        System.out.println("  - Total Kata: " + totalWords);
        System.out.println("  - Total Huruf: " + totalLetters);
        System.out.println("  - Estimasi Waktu Baca: " + String.format("%.2f menit", totalReadingTime / 60.0));
        
        System.out.println("\nDistribusi Tipe Wahyu:");
        System.out.println("  - Surah Makkiyah: " + makkiSurahs);
        System.out.println("  - Surah Madaniyah: " + madaniSurahs);
        
        System.out.println("\nRata-rata per Surah:");
        System.out.println("  - Rata-rata Ayat: " + String.format("%.1f", (double) totalAyats / totalSurahs));
        System.out.println("  - Rata-rata Kata: " + String.format("%.1f", (double) totalWords / totalSurahs));
        System.out.println("  - Rata-rata Waktu Baca: " + String.format("%.2f detik", totalReadingTime / totalSurahs));
    }
    
    /**
     * Demo 8: Analisis tematik
     */
    private static void thematicAnalysis(List<Surah> surahs) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DEMO 8: ANALISIS TEMATIK");
        System.out.println("=".repeat(80));
        
        // Hitung tema
        java.util.Map<String, Integer> themeCount = new java.util.HashMap<>();
        java.util.Map<String, Integer> keywordCount = new java.util.HashMap<>();
        
        for (Surah surah : surahs) {
            // Hitung tema surah
            if (surah.getPrimaryTheme() != null) {
                themeCount.put(surah.getPrimaryTheme(), 
                             themeCount.getOrDefault(surah.getPrimaryTheme(), 0) + 1);
            }
            
            for (String theme : surah.getSubThemes()) {
                themeCount.put(theme, themeCount.getOrDefault(theme, 0) + 1);
            }
            
            // Hitung tema dan kata kunci ayat
            for (Ayat ayat : surah.getAyats()) {
                for (String theme : ayat.getThemes()) {
                    themeCount.put(theme, themeCount.getOrDefault(theme, 0) + 1);
                }
                
                for (String keyword : ayat.getKeywords()) {
                    keywordCount.put(keyword, keywordCount.getOrDefault(keyword, 0) + 1);
                }
            }
        }
        
        System.out.println("\nTema Teratas:");
        themeCount.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(10)
            .forEach(entry -> System.out.println("  - " + entry.getKey() + ": " + entry.getValue()));
        
        System.out.println("\nKata Kunci Teratas:");
        keywordCount.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(10)
            .forEach(entry -> System.out.println("  - " + entry.getKey() + ": " + entry.getValue()));
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("  AKHIR DEMONSTRASI");
        System.out.println("=".repeat(80));
    }
}
