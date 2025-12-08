import models.Ayat;
import models.Surah;

/**
 * Pengujian sederhana untuk memverifikasi fungsionalitas tipe data yang diperluas
 */
public class TestEnhancedData {
    public static void main(String[] args) {
        System.out.println("Menguji Tipe Data yang Diperluas...\n");
        
        // Uji tipe data ayat yang diperluas
        System.out.println("=== PENGUJIAN DATA AYAT YANG DIPERLUAS ===");
        Ayat ayat = new Ayat(1, 1, 
            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            "Bismillahir Rahmanir Rahim",
            "Dengan nama Allah Yang Maha Pengasih, Maha Penyayang");
        
        ayat.setJuzNumber(1);
        ayat.setPageNumber(1);
        ayat.setHizbNumber(1);
        ayat.setManzilNumber("1");
        ayat.addTheme("Basmalah");
        ayat.addTheme("Divine Names");
        ayat.addKeyword("Allah");
        ayat.addKeyword("Rahman");
        ayat.addKeyword("Rahim");
        ayat.setHistoricalContext("Ayat pembuka Al-Fatihah");
        
        System.out.println("Juz: " + ayat.getJuzNumber());
        System.out.println("Halaman: " + ayat.getPageNumber());
        System.out.println("Tema: " + ayat.getThemes());
        System.out.println("Kata Kunci: " + ayat.getKeywords());
        System.out.println("Jumlah Kata: " + ayat.getWordCount());
        System.out.println("Jumlah Huruf: " + ayat.getLetterCount());
        System.out.println("Waktu Baca: " + ayat.getReadingTime() + " detik");
        System.out.println("Konteks Historis: " + ayat.getHistoricalContext());
        
        // Uji tipe data surah yang diperluas
        System.out.println("\n=== PENGUJIAN DATA SURAH YANG DIPERLUAS ===");
        Surah surah = new Surah(1, "الفاتحة", "Al-Fatihah", "The Opening", "Makkiyah", 7);
        surah.setRevelationOrder(5);
        surah.setRevelationPlace("Makkah");
        surah.addAlternateName("Ummul Kitab");
        surah.addAlternateName("As-Sab'ul Mathani");
        surah.setPrimaryTheme("Prayer and Guidance");
        surah.addSubTheme("Tawhid");
        surah.addSubTheme("Worship");
        surah.setJuzRange(1, 1);
        surah.setPageRange(1, 1);
        surah.setRukuCount(1);
        surah.setKeyMessage("Inti dari ibadah dan memohon petunjuk dari Allah");
        surah.addFamousAyat("1:5");
        surah.addFamousAyat("1:6");
        surah.addAyat(ayat);
        
        System.out.println("Urutan Turun Wahyu: " + surah.getRevelationOrder());
        System.out.println("Tempat Turun Wahyu: " + surah.getRevelationPlace());
        System.out.println("Nama Alternatif: " + surah.getAlternateNames());
        System.out.println("Tema Utama: " + surah.getPrimaryTheme());
        System.out.println("Sub-tema: " + surah.getSubThemes());
        System.out.println("Rentang Juz: " + surah.getStartJuz() + "-" + surah.getEndJuz());
        System.out.println("Rentang Halaman: " + surah.getStartPage() + "-" + surah.getEndPage());
        System.out.println("Jumlah Ruku: " + surah.getRukuCount());
        System.out.println("Pesan Utama: " + surah.getKeyMessage());
        System.out.println("Ayat Terkenal: " + surah.getFamousAyats());
        System.out.println("Total Kata: " + surah.getTotalWords());
        System.out.println("Total Huruf: " + surah.getTotalLetters());
        System.out.println("Estimasi Waktu Baca: " + surah.getEstimatedReadingTime() + " detik");
        
        System.out.println("\n=== PENGUJIAN SELESAI DENGAN SUKSES ===");
    }
}
