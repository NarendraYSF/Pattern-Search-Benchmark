package utils;

import models.Ayah;
import models.Surah;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class untuk memuat data Al-Quran
 * Dalam implementasi nyata, ini akan memuat dari database atau file
 * Untuk demo, menggunakan sample data dari beberapa surah terkenal
 */
public class QuranDataLoader {
    
    /**
     * Memuat sample data Al-Quran untuk demonstrasi
     * Berisi ayat-ayat pilihan dari berbagai surah
     */
    public static List<Surah> loadSampleQuranData() {
        List<Surah> surahs = new ArrayList<>();
        
        // Al-Fatihah (Surah 1)
        Surah alFatihah = new Surah(1, "الفاتحة", "Al-Fatihah", "The Opening", "Makkiyah", 7);
        alFatihah.addAyah(new Ayah(1, 1, 
            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            "Bismillahir Rahmanir Rahim",
            "Dengan nama Allah Yang Maha Pengasih, Maha Penyayang"));
        alFatihah.addAyah(new Ayah(1, 2,
            "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ",
            "Alhamdu lillahi rabbil 'alamin",
            "Segala puji bagi Allah, Tuhan seluruh alam"));
        alFatihah.addAyah(new Ayah(1, 3,
            "الرَّحْمَٰنِ الرَّحِيمِ",
            "Ar-Rahmanir Rahim",
            "Yang Maha Pengasih, Maha Penyayang"));
        alFatihah.addAyah(new Ayah(1, 4,
            "مَالِكِ يَوْمِ الدِّينِ",
            "Maliki yaumid din",
            "Pemilik hari pembalasan"));
        alFatihah.addAyah(new Ayah(1, 5,
            "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ",
            "Iyyaka na'budu wa iyyaka nasta'in",
            "Hanya kepada-Mu kami menyembah dan hanya kepada-Mu kami mohon pertolongan"));
        alFatihah.addAyah(new Ayah(1, 6,
            "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ",
            "Ihdinash shiratal mustaqim",
            "Tunjukilah kami jalan yang lurus"));
        alFatihah.addAyah(new Ayah(1, 7,
            "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ",
            "Shiratal ladhina an'amta 'alaihim ghairil maghdubi 'alaihim waladh dhallin",
            "(yaitu) jalan orang-orang yang telah Engkau beri nikmat, bukan (jalan) mereka yang dimurkai, dan bukan (pula jalan) mereka yang sesat"));
        surahs.add(alFatihah);
        
        // Al-Ikhlas (Surah 112)
        Surah alIkhlas = new Surah(112, "الإخلاص", "Al-Ikhlas", "The Sincerity", "Makkiyah", 4);
        alIkhlas.addAyah(new Ayah(112, 1,
            "قُلْ هُوَ اللَّهُ أَحَدٌ",
            "Qul huwa Allahu ahad",
            "Katakanlah (Muhammad), 'Dialah Allah, Yang Maha Esa'"));
        alIkhlas.addAyah(new Ayah(112, 2,
            "اللَّهُ الصَّمَدُ",
            "Allahush shamad",
            "Allah tempat meminta segala sesuatu"));
        alIkhlas.addAyah(new Ayah(112, 3,
            "لَمْ يَلِدْ وَلَمْ يُولَدْ",
            "Lam yalid wa lam yulad",
            "(Dia) tidak beranak dan tidak pula diperanakkan"));
        alIkhlas.addAyah(new Ayah(112, 4,
            "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ",
            "Wa lam yakul lahu kufuwan ahad",
            "Dan tidak ada sesuatu yang setara dengan-Nya"));
        surahs.add(alIkhlas);
        
        // Al-Baqarah ayat pilihan (Surah 2)
        Surah alBaqarah = new Surah(2, "البقرة", "Al-Baqarah", "The Cow", "Madaniyah", 286);
        alBaqarah.addAyah(new Ayah(2, 255,
            "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ",
            "Allahu la ilaha illa huwal hayyul qayyum, la ta'khudhuhu sinatun wa la naum, lahu ma fis samawati wa ma fil ard",
            "Allah, tidak ada tuhan selain Dia. Yang Mahahidup, Yang terus-menerus mengurus (makhluk-Nya), tidak mengantuk dan tidak tidur. Milik-Nya apa yang ada di langit dan apa yang ada di bumi"));
        alBaqarah.addAyah(new Ayah(2, 153,
            "يَا أَيُّهَا الَّذِينَ آمَنُوا اسْتَعِينُوا بِالصَّبْرِ وَالصَّلَاةِ ۚ إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
            "Ya ayyuhal ladhina amanus ta'inu bis sabri was salah, innallaha ma'ash shabirin",
            "Wahai orang-orang yang beriman! Mohonlah pertolongan (kepada Allah) dengan sabar dan salat. Sungguh, Allah beserta orang-orang yang sabar"));
        alBaqarah.addAyah(new Ayah(2, 286,
            "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
            "La yukallifullahu nafsan illa wus'aha",
            "Allah tidak membebani seseorang melainkan sesuai dengan kesanggupannya"));
        surahs.add(alBaqarah);
        
        // Ar-Rahman ayat pilihan (Surah 55)
        Surah arRahman = new Surah(55, "الرحمن", "Ar-Rahman", "The Most Merciful", "Madaniyah", 78);
        arRahman.addAyah(new Ayah(55, 1,
            "الرَّحْمَٰنُ",
            "Ar-Rahman",
            "(Allah) Yang Maha Pengasih"));
        arRahman.addAyah(new Ayah(55, 2,
            "عَلَّمَ الْقُرْآنَ",
            "'Allamal Qur'an",
            "Yang telah mengajarkan Al-Qur'an"));
        arRahman.addAyah(new Ayah(55, 3,
            "خَلَقَ الْإِنسَانَ",
            "Khalaqal insan",
            "Dia menciptakan manusia"));
        arRahman.addAyah(new Ayah(55, 13,
            "فَبِأَيِّ آلَاءِ رَبِّكُمَا تُكَذِّبَانِ",
            "Fabi ayyi ala'i rabbikuma tukadhdhibani",
            "Maka nikmat Tuhanmu yang manakah yang kamu dustakan?"));
        surahs.add(arRahman);
        
        return surahs;
    }
    
    /**
     * Menggabungkan semua teks dari semua ayat untuk pencarian
     */
    public static String getAllText(List<Surah> surahs) {
        StringBuilder allText = new StringBuilder();
        for (Surah surah : surahs) {
            for (Ayah ayah : surah.getAyahs()) {
                allText.append(ayah.getTransliteration()).append(" ");
            }
        }
        return allText.toString();
    }
    
    /**
     * Mencari ayat yang mengandung kata tertentu
     */
    public static List<Ayah> findAyahsContaining(List<Surah> surahs, String keyword) {
        List<Ayah> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        
        for (Surah surah : surahs) {
            for (Ayah ayah : surah.getAyahs()) {
                String transliteration = ayah.getTransliteration().toLowerCase();
                String translation = ayah.getTranslation().toLowerCase();
                
                if (transliteration.contains(lowerKeyword) || translation.contains(lowerKeyword)) {
                    results.add(ayah);
                }
            }
        }
        
        return results;
    }
}

