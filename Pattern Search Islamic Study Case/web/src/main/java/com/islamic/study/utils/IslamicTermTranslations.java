package com.islamic.study.utils;

import java.util.*;

/**
 * Translations and Arabic text for Islamic vocabulary
 * For tooltip/hover functionality in autocomplete
 */
public class IslamicTermTranslations {
    
    private static final Map<String, TermData> TRANSLATIONS = new HashMap<>();
    
    public static class TermData {
        public String english;
        public String indonesian;
        public String arabic;
        public String category;
        
        public TermData(String english, String indonesian, String arabic, String category) {
            this.english = english;
            this.indonesian = indonesian;
            this.arabic = arabic;
            this.category = category;
        }
    }
    
    static {
        initializeTranslations();
    }
    
    private static void initializeTranslations() {
        // Surah Names
        addSurah("al-fatihah", "Al-Fatihah", "Pembukaan", "الفاتحة");
        addSurah("al-baqarah", "Al-Baqarah", "Sapi Betina", "البقرة");
        addSurah("ali-imran", "Ali-Imran", "Keluarga Imran", "آل عمران");
        addSurah("an-nisa", "An-Nisa", "Wanita", "النساء");
        addSurah("al-maidah", "Al-Maidah", "Hidangan", "المائدة");
        addSurah("al-anam", "Al-An'am", "Binatang Ternak", "الأنعام");
        addSurah("al-araf", "Al-A'raf", "Tempat Tertinggi", "الأعراف");
        addSurah("al-anfal", "Al-Anfal", "Harta Rampasan", "الأنفال");
        addSurah("at-taubah", "At-Taubah", "Pengampunan", "التوبة");
        addSurah("yunus", "Yunus", "Nabi Yunus", "يونس");
        addSurah("al-ikhlas", "Al-Ikhlas", "Keikhlasan", "الإخلاص");
        addSurah("al-falaq", "Al-Falaq", "Waktu Subuh", "الفلق");
        addSurah("an-nas", "An-Nas", "Manusia", "الناس");
        
        // 99 Names of Allah
        addName("allah", "Allah", "Tuhan Yang Maha Esa", "الله");
        addName("ar-rahman", "Ar-Rahman", "Yang Maha Pengasih", "الرحمن");
        addName("ar-rahim", "Ar-Rahim", "Yang Maha Penyayang", "الرحيم");
        addName("al-malik", "Al-Malik", "Yang Maha Merajai", "الملك");
        addName("al-quddus", "Al-Quddus", "Yang Maha Suci", "القدوس");
        addName("as-salam", "As-Salam", "Yang Maha Sejahtera", "السلام");
        addName("al-mumin", "Al-Mu'min", "Yang Maha Memberi Keamanan", "المؤمن");
        addName("al-muhaymin", "Al-Muhaymin", "Yang Maha Pemelihara", "المهيمن");
        addName("al-aziz", "Al-Aziz", "Yang Maha Perkasa", "العزيز");
        addName("al-jabbar", "Al-Jabbar", "Yang Maha Memaksa", "الجبار");
        addName("al-mutakabbir", "Al-Mutakabbir", "Yang Maha Megah", "المتكبر");
        addName("al-khaliq", "Al-Khaliq", "Yang Maha Pencipta", "الخالق");
        addName("al-ghaffar", "Al-Ghaffar", "Yang Maha Pengampun", "الغفار");
        addName("al-wahhab", "Al-Wahhab", "Yang Maha Pemberi", "الوهاب");
        addName("ar-razzaq", "Ar-Razzaq", "Yang Maha Pemberi Rezeki", "الرزاق");
        addName("al-alim", "Al-'Alim", "Yang Maha Mengetahui", "العليم");
        addName("as-sami", "As-Sami'", "Yang Maha Mendengar", "السميع");
        addName("al-basir", "Al-Basir", "Yang Maha Melihat", "البصير");
        addName("al-hakim", "Al-Hakim", "Yang Maha Bijaksana", "الحكيم");
        addName("al-latif", "Al-Latif", "Yang Maha Lembut", "اللطيف");
        addName("al-kabir", "Al-Kabir", "Yang Maha Besar", "الكبير");
        addName("al-hafiz", "Al-Hafiz", "Yang Maha Memelihara", "الحفيظ");
        addName("al-karim", "Al-Karim", "Yang Maha Mulia", "الكريم");
        addName("al-haqq", "Al-Haqq", "Yang Maha Benar", "الحق");
        addName("al-qawi", "Al-Qawi", "Yang Maha Kuat", "القوى");
        addName("al-hayy", "Al-Hayy", "Yang Maha Hidup", "الحي");
        addName("al-qayyum", "Al-Qayyum", "Yang Maha Berdiri Sendiri", "القيوم");
        addName("al-wadud", "Al-Wadud", "Yang Maha Pengasih", "الودود");
        addName("an-nur", "An-Nur", "Yang Maha Bercahaya", "النور");
        addName("as-sabur", "As-Sabur", "Yang Maha Penyabar", "الصبور");
        
        // Prophets
        addProphet("adam", "Adam", "Nabi Adam AS", "آدم");
        addProphet("nuh", "Nuh", "Nabi Nuh AS", "نوح");
        addProphet("ibrahim", "Ibrahim", "Nabi Ibrahim AS", "إبراهيم");
        addProphet("musa", "Musa", "Nabi Musa AS", "موسى");
        addProphet("isa", "Isa", "Nabi Isa AS", "عيسى");
        addProphet("muhammad", "Muhammad", "Nabi Muhammad SAW", "محمد");
        addProphet("yusuf", "Yusuf", "Nabi Yusuf AS", "يوسف");
        addProphet("sulaiman", "Sulaiman", "Nabi Sulaiman AS", "سليمان");
        addProphet("daud", "Daud", "Nabi Daud AS", "داود");
        addProphet("yunus", "Yunus", "Nabi Yunus AS", "يونس");
        
        // Islamic Terms
        addTerm("tawhid", "Tawhid", "Keesaan Allah", "التوحيد");
        addTerm("iman", "Iman", "Keimanan", "الإيمان");
        addTerm("islam", "Islam", "Penyerahan Diri", "الإسلام");
        addTerm("ihsan", "Ihsan", "Berbuat Baik", "الإحسان");
        addTerm("salat", "Salat", "Sholat", "الصلاة");
        addTerm("salah", "Salah", "Sholat", "الصلاة");
        addTerm("zakat", "Zakat", "Zakat", "الزكاة");
        addTerm("sawm", "Sawm", "Puasa", "الصوم");
        addTerm("hajj", "Hajj", "Haji", "الحج");
        addTerm("quran", "Quran", "Al-Quran", "القرآن");
        addTerm("hadith", "Hadith", "Hadis", "الحديث");
        addTerm("sunnah", "Sunnah", "Sunnah", "السنة");
        addTerm("dua", "Dua", "Doa", "الدعاء");
        addTerm("dhikr", "Dhikr", "Dzikir", "الذكر");
        addTerm("jannah", "Jannah", "Surga", "الجنة");
        addTerm("jahannam", "Jahannam", "Neraka", "جهنم");
        addTerm("taqwa", "Taqwa", "Ketakwaan", "التقوى");
        addTerm("halal", "Halal", "Halal", "حلال");
        addTerm("haram", "Haram", "Haram", "حرام");
        addTerm("fard", "Fard", "Wajib", "فرض");
        addTerm("masjid", "Masjid", "Masjid", "مسجد");
        addTerm("imam", "Imam", "Imam", "إمام");
        addTerm("qiblah", "Qiblah", "Kiblat", "القبلة");
        addTerm("ramadan", "Ramadan", "Ramadhan", "رمضان");
        
        // Common Expressions
        addExpression("alhamdulillah", "Alhamdulillah", "Segala Puji Bagi Allah", "الحمد لله");
        addExpression("subhanallah", "Subhanallah", "Maha Suci Allah", "سبحان الله");
        addExpression("allahu-akbar", "Allahu Akbar", "Allah Maha Besar", "الله أكبر");
        addExpression("astaghfirullah", "Astaghfirullah", "Aku Mohon Ampun kepada Allah", "أستغفر الله");
        addExpression("bismillah", "Bismillah", "Dengan Nama Allah", "بسم الله");
        addExpression("inshaallah", "Insya Allah", "Jika Allah Menghendaki", "إن شاء الله");
        addExpression("mashaallah", "Masha Allah", "Atas Kehendak Allah", "ما شاء الله");
        addExpression("assalamu-alaikum", "Assalamu Alaikum", "Semoga Keselamatan Atasmu", "السلام عليكم");
        
        // Quranic Concepts
        addConcept("faith", "Faith", "Iman/Keyakinan", "إيمان");
        addConcept("mercy", "Mercy", "Rahmat/Belas Kasihan", "رحمة");
        addConcept("justice", "Justice", "Keadilan", "عدل");
        addConcept("patience", "Patience", "Kesabaran", "صبر");
        addConcept("gratitude", "Gratitude", "Syukur", "شكر");
        addConcept("forgiveness", "Forgiveness", "Pengampunan", "مغفرة");
        addConcept("paradise", "Paradise", "Surga", "الجنة");
        addConcept("hell", "Hell", "Neraka", "جهنم");
        addConcept("prayer", "Prayer", "Doa/Sholat", "صلاة");
        addConcept("worship", "Worship", "Ibadah", "عبادة");
        
        // Juz (30 Parts of Quran)
        addJuz("juz-1", "Juz 1", "Juz Pertama (Al-Fatihah - Al-Baqarah:141)", "الجزء الأول");
        addJuz("juz-2", "Juz 2", "Juz Kedua (Al-Baqarah:142-252)", "الجزء الثاني");
        addJuz("juz-3", "Juz 3", "Juz Ketiga (Al-Baqarah:253 - Ali Imran:92)", "الجزء الثالث");
        addJuz("juz-30", "Juz 30", "Juz Amma (An-Naba - An-Nas)", "جزء عم");
        addJuz("juz-amma", "Juz Amma", "Juz Ke-30 (Surah Pendek)", "جزء عم");
        
        // Pillars of Islam
        addPillar("shahada", "Shahada", "Kesaksian/Syahadat", "الشهادة");
        addPillar("shahadah", "Shahadah", "Kesaksian/Syahadat", "الشهادة");
        
        // Angels
        addAngel("jibreel", "Jibreel", "Malaikat Jibril (Gabriel)", "جبريل");
        addAngel("jibril", "Jibril", "Malaikat Jibril (Gabriel)", "جبريل");
        addAngel("mikail", "Mikail", "Malaikat Mikail (Michael)", "ميكائيل");
        addAngel("israfil", "Israfil", "Malaikat Israfil (Peniup Sangkakala)", "إسرافيل");
        addAngel("izrail", "Izrail", "Malaikat Izra'il (Pencabut Nyawa)", "عزرائيل");
        addAngel("azrael", "Azrael", "Malaikat Pencabut Nyawa", "عزرائيل");
        addAngel("munkar", "Munkar", "Malaikat Munkar", "منكر");
        addAngel("nakir", "Nakir", "Malaikat Nakir", "نكير");
        
        // Holy Books
        addBook("quran", "Quran", "Al-Quran (Kitab Suci Islam)", "القرآن");
        addBook("al-quran", "Al-Quran", "Kitab Suci Islam", "القرآن");
        addBook("torah", "Torah", "Taurat (Kitab Nabi Musa)", "التوراة");
        addBook("tawrat", "Tawrat", "Taurat (Kitab Nabi Musa)", "التوراة");
        addBook("zabur", "Zabur", "Zabur (Kitab Nabi Daud)", "الزبور");
        addBook("injil", "Injil", "Injil (Kitab Nabi Isa)", "الإنجيل");
        
        // Islamic Months
        addMonth("muharram", "Muharram", "Bulan Muharram (Bulan Pertama)", "محرم");
        addMonth("safar", "Safar", "Bulan Safar (Bulan Kedua)", "صفر");
        addMonth("ramadan", "Ramadan", "Bulan Ramadan (Bulan Puasa)", "رمضان");
        addMonth("shawwal", "Shawwal", "Bulan Syawal (Setelah Ramadan)", "شوال");
        addMonth("dhul-hijjah", "Dhul Hijjah", "Bulan Dzulhijjah (Bulan Haji)", "ذو الحجة");
        
        // Important Nights
        addNight("laylatul-qadr", "Laylatul Qadr", "Malam Kemuliaan/Lailatul Qadar", "ليلة القدر");
        addNight("laylatul-miraj", "Laylatul Miraj", "Malam Isra Mi'raj", "ليلة المعراج");
        
        // Islamic Prayers
        addPrayer("fajr", "Fajr", "Sholat Subuh", "الفجر");
        addPrayer("dhuhr", "Dhuhr", "Sholat Dzuhur", "الظهر");
        addPrayer("zuhr", "Zuhr", "Sholat Dzuhur", "الظهر");
        addPrayer("asr", "Asr", "Sholat Ashar", "العصر");
        addPrayer("maghrib", "Maghrib", "Sholat Maghrib", "المغرب");
        addPrayer("isha", "Isha", "Sholat Isya", "العشاء");
        addPrayer("tahajjud", "Tahajjud", "Sholat Tahajud (Malam)", "تهجد");
        addPrayer("tarawih", "Tarawih", "Sholat Tarawih (Ramadan)", "تراويح");
        
        // Sacred Places
        addPlace("mecca", "Mecca", "Mekkah (Kota Suci)", "مكة");
        addPlace("makkah", "Makkah", "Mekkah (Kota Suci)", "مكة");
        addPlace("medina", "Medina", "Madinah (Kota Nabi)", "المدينة");
        addPlace("madinah", "Madinah", "Madinah (Kota Nabi)", "المدينة");
        addPlace("kaaba", "Kaaba", "Ka'bah (Kiblat Umat Islam)", "الكعبة");
        addPlace("kabah", "Kabah", "Ka'bah (Kiblat Umat Islam)", "الكعبة");
        addPlace("jerusalem", "Jerusalem", "Al-Quds/Yerusalem", "القدس");
        addPlace("al-quds", "Al-Quds", "Yerusalem/Baitul Maqdis", "القدس");
        
        // Islamic Virtues
        addVirtue("sabr", "Sabr", "Kesabaran", "صبر");
        addVirtue("shukr", "Shukr", "Syukur/Bersyukur", "شكر");
        addVirtue("ikhlas", "Ikhlas", "Keikhlasan", "إخلاص");
        addVirtue("tawakkul", "Tawakkul", "Tawakal/Berserah kepada Allah", "توكل");
        addVirtue("ihsan", "Ihsan", "Berbuat Baik/Ihsan", "إحسان");
        addVirtue("amanah", "Amanah", "Amanah/Dapat Dipercaya", "أمانة");
        addVirtue("sidq", "Sidq", "Kejujuran", "صدق");
    }
    
    private static void addSurah(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Surah"));
    }
    
    private static void addName(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Asma'ul Husna"));
    }
    
    private static void addProphet(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Prophet"));
    }
    
    private static void addTerm(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Islamic Term"));
    }
    
    private static void addExpression(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Expression"));
    }
    
    private static void addConcept(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Concept"));
    }
    
    private static void addJuz(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Juz"));
    }
    
    private static void addPillar(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Pillar of Islam"));
    }
    
    private static void addAngel(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Angel"));
    }
    
    private static void addBook(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Holy Book"));
    }
    
    private static void addMonth(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Islamic Month"));
    }
    
    private static void addNight(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Important Night"));
    }
    
    private static void addPrayer(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Prayer"));
    }
    
    private static void addPlace(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Sacred Place"));
    }
    
    private static void addVirtue(String key, String english, String indonesian, String arabic) {
        TRANSLATIONS.put(key.toLowerCase(), new TermData(english, indonesian, arabic, "Virtue"));
    }
    
    /**
     * Get translation data for a term
     */
    public static TermData getTranslation(String term) {
        return TRANSLATIONS.get(term.toLowerCase());
    }
    
    /**
     * Check if translation exists
     */
    public static boolean hasTranslation(String term) {
        return TRANSLATIONS.containsKey(term.toLowerCase());
    }
    
    /**
     * Get all translated terms
     */
    public static Set<String> getAllTranslatedTerms() {
        return TRANSLATIONS.keySet();
    }
    
    /**
     * Get translation count
     */
    public static int getTranslationCount() {
        return TRANSLATIONS.size();
    }
}

