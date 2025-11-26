import models.Surah;
import services.QuranSearchService;
import services.QuranSearchService.SearchResult;
import services.QuranSearchService.ThemeSearchResult;
import utils.QuranDataLoader;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Aplikasi utama untuk Studi Kasus Islami: Analisis Teks Al-Quran
 * Menggunakan Pattern Matching Algorithms
 * 
 * @author Islamic Study Case
 * @version 1.0
 */
public class Main {
    
    private static QuranSearchService searchService;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                              ║");
        System.out.println("║     📖 STUDI KASUS ISLAMI: ANALISIS TEKS AL-QURAN 📖        ║");
        System.out.println("║         Menggunakan Pattern Matching Algorithms              ║");
        System.out.println("║                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println("\nبِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ\n");
        
        // Load data Al-Quran
        System.out.println("⏳ Memuat data Al-Quran...");
        List<Surah> quranData = QuranDataLoader.loadSampleQuranData();
        searchService = new QuranSearchService(quranData);
        System.out.println("✅ Data berhasil dimuat: " + quranData.size() + " surah dengan sample ayat\n");
        
        scanner = new Scanner(System.in);
        
        // Tampilkan menu demo
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput();
            System.out.println();
            
            switch (choice) {
                case 1:
                    demonstrateSearch();
                    break;
                case 2:
                    demonstrateAlgorithmComparison();
                    break;
                case 3:
                    demonstrateThemeSearch();
                    break;
                case 4:
                    demonstrateWordFrequency();
                    break;
                case 5:
                    customSearch();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n🤲 Jazakallahu Khairan! Semoga bermanfaat.");
                    break;
                default:
                    System.out.println("❌ Pilihan tidak valid!");
            }
            
            if (running) {
                System.out.println("\nTekan Enter untuk melanjutkan...");
                scanner.nextLine();
                System.out.println("\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("═════════════════════════════════════════════════════════════");
        System.out.println("                         MENU UTAMA                          ");
        System.out.println("═════════════════════════════════════════════════════════════");
        System.out.println("1. 🔍 Demo Pencarian Kata \"Rahman\"");
        System.out.println("2. ⚡ Demo Perbandingan Algoritma");
        System.out.println("3. 🎯 Demo Pencarian Tema \"Kesabaran\"");
        System.out.println("4. 📊 Demo Analisis Frekuensi Kata");
        System.out.println("5. 💬 Pencarian Custom");
        System.out.println("0. 🚪 Keluar");
        System.out.println("═════════════════════════════════════════════════════════════");
        System.out.print("Pilih menu (0-5): ");
    }
    
    /**
     * Demo 1: Pencarian kata "Rahman" menggunakan algoritma KMP
     */
    private static void demonstrateSearch() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        DEMO 1: PENCARIAN KATA \"RAHMAN\" (الرحمن)         ");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        String keyword = "rahman";
        System.out.println("Mencari kata '" + keyword + "' menggunakan algoritma KMP...\n");
        
        SearchResult result = searchService.searchWithKMP(keyword);
        result.printDetails();
        
        System.out.println("\n💡 PENJELASAN ALGORITMA KMP:");
        System.out.println("───────────────────────────────────────────────────────────");
        System.out.println("KMP (Knuth-Morris-Pratt) menggunakan preprocessing untuk");
        System.out.println("membuat LPS array yang membantu menghindari pengecekan ulang");
        System.out.println("karakter yang sudah cocok.");
        System.out.println("Kompleksitas: O(n + m) - sangat efisien!");
    }
    
    /**
     * Demo 2: Perbandingan performa ketiga algoritma
     */
    private static void demonstrateAlgorithmComparison() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("      DEMO 2: PERBANDINGAN PERFORMA ALGORITMA             ");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        String keyword = "allah";
        System.out.println("Mencari kata '" + keyword + "' dengan semua algoritma...\n");
        
        List<SearchResult> results = searchService.compareAlgorithms(keyword);
        
        System.out.println("📊 HASIL PERBANDINGAN:\n");
        
        // Tampilkan ringkasan semua algoritma
        for (SearchResult result : results) {
            result.printSummary();
            System.out.println();
        }
        
        // Analisis performa
        System.out.println("\n🏆 ANALISIS PERFORMA:");
        System.out.println("───────────────────────────────────────────────────────────");
        
        SearchResult fastest = results.get(0);
        for (SearchResult result : results) {
            if (result.executionTimeMs < fastest.executionTimeMs) {
                fastest = result;
            }
        }
        
        System.out.println("✨ Algoritma tercepat: " + fastest.algorithmName);
        System.out.println(String.format("   Waktu: %.4f ms", fastest.executionTimeMs));
        
        System.out.println("\n📌 Catatan:");
        System.out.println("   • KMP: Stabil dan efisien untuk single pattern");
        System.out.println("   • Rabin-Karp: Bagus untuk multiple pattern search");
        System.out.println("   • Boyer-Moore: Tercepat untuk long patterns");
    }
    
    /**
     * Demo 3: Pencarian tema kesabaran
     */
    private static void demonstrateThemeSearch() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        DEMO 3: PENCARIAN TEMA \"KESABARAN\" (الصبر)        ");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        String[] keywords = {"sabar", "sabirin", "patience"};
        System.out.println("Mencari ayat tentang kesabaran dengan keywords:");
        for (String keyword : keywords) {
            System.out.println("  - " + keyword);
        }
        System.out.println();
        
        ThemeSearchResult result = searchService.searchTheme("Kesabaran", keywords);
        result.printSummary();
        
        System.out.println("\n\n📖 Ayat-ayat tentang Kesabaran:\n");
        for (int i = 0; i < result.allMatchedAyahs.size(); i++) {
            System.out.println("─────────────────────────────────────────────────────────────");
            System.out.println(result.allMatchedAyahs.get(i));
            System.out.println();
        }
        
        System.out.println("\n💡 NILAI ISLAMI:");
        System.out.println("───────────────────────────────────────────────────────────");
        System.out.println("Kesabaran (Sabr) adalah salah satu sifat mulia dalam Islam.");
        System.out.println("Allah SWT menyebutkan kesabaran berkali-kali dalam Al-Quran");
        System.out.println("sebagai kunci kesuksesan dan pertolongan-Nya.");
    }
    
    /**
     * Demo 4: Analisis frekuensi kata
     */
    private static void demonstrateWordFrequency() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        DEMO 4: ANALISIS FREKUENSI KATA                    ");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        String[] words = {"Allah", "Rahman", "Rahim", "sabar", "iman"};
        System.out.println("Menganalisis frekuensi kata-kata penting dalam Al-Quran...\n");
        
        Map<String, Integer> frequency = searchService.getWordFrequency(words);
        
        System.out.println("📊 HASIL ANALISIS:\n");
        System.out.println("╔════════════════════╦═══════════════╗");
        System.out.println("║ Kata               ║ Frekuensi     ║");
        System.out.println("╠════════════════════╬═══════════════╣");
        
        for (String word : words) {
            System.out.printf("║ %-18s ║ %13d ║%n", word, frequency.get(word));
        }
        
        System.out.println("╚════════════════════╩═══════════════╝");
        
        System.out.println("\n💡 INSIGHT:");
        System.out.println("───────────────────────────────────────────────────────────");
        System.out.println("Analisis frekuensi membantu memahami konsep-konsep yang");
        System.out.println("sering ditekankan dalam Al-Quran. Nama 'Allah', 'Rahman',");
        System.out.println("dan 'Rahim' menunjukkan pentingnya mengenal sifat-sifat Allah.");
    }
    
    /**
     * Custom search - user bisa input sendiri
     */
    private static void customSearch() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        PENCARIAN CUSTOM                                   ");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        System.out.print("Masukkan kata yang ingin dicari: ");
        String keyword = scanner.nextLine().trim();
        
        if (keyword.isEmpty()) {
            System.out.println("❌ Kata tidak boleh kosong!");
            return;
        }
        
        System.out.println("\nPilih algoritma:");
        System.out.println("1. KMP");
        System.out.println("2. Rabin-Karp");
        System.out.println("3. Boyer-Moore");
        System.out.println("4. Semua (Perbandingan)");
        System.out.print("Pilihan: ");
        
        int choice = getIntInput();
        System.out.println();
        
        switch (choice) {
            case 1:
                searchService.searchWithKMP(keyword).printDetails();
                break;
            case 2:
                searchService.searchWithRabinKarp(keyword).printDetails();
                break;
            case 3:
                searchService.searchWithBoyerMoore(keyword).printDetails();
                break;
            case 4:
                List<SearchResult> results = searchService.compareAlgorithms(keyword);
                for (SearchResult result : results) {
                    result.printSummary();
                    System.out.println();
                }
                break;
            default:
                System.out.println("❌ Pilihan tidak valid!");
        }
    }
    
    private static int getIntInput() {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

