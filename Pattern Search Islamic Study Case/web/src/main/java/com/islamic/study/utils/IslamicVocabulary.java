package com.islamic.study.utils;

import java.util.*;

/**
 * Islamic vocabulary dataset for autocomplete and search
 * Contains common Islamic terms, Arabic words, Quranic keywords
 */
public class IslamicVocabulary {
    
    private static final String[] SURAH_NAMES = {
        "Al-Fatihah", "Al-Baqarah", "Ali-Imran", "An-Nisa", "Al-Maidah",
        "Al-Anam", "Al-Araf", "Al-Anfal", "At-Taubah", "Yunus",
        "Hud", "Yusuf", "Ar-Rad", "Ibrahim", "Al-Hijr",
        "An-Nahl", "Al-Isra", "Al-Kahf", "Maryam", "Ta-Ha",
        "Al-Anbiya", "Al-Hajj", "Al-Muminun", "An-Nur", "Al-Furqan",
        "Ash-Shuara", "An-Naml", "Al-Qasas", "Al-Ankabut", "Ar-Rum",
        "Luqman", "As-Sajdah", "Al-Ahzab", "Saba", "Fatir",
        "Ya-Sin", "As-Saffat", "Sad", "Az-Zumar", "Ghafir",
        "Fussilat", "Ash-Shura", "Az-Zukhruf", "Ad-Dukhan", "Al-Jathiyah",
        "Al-Ahqaf", "Muhammad", "Al-Fath", "Al-Hujurat", "Qaf",
        "Adh-Dhariyat", "At-Tur", "An-Najm", "Al-Qamar", "Ar-Rahman",
        "Al-Waqiah", "Al-Hadid", "Al-Mujadilah", "Al-Hashr", "Al-Mumtahanah",
        "As-Saff", "Al-Jumuah", "Al-Munafiqun", "At-Taghabun", "At-Talaq",
        "At-Tahrim", "Al-Mulk", "Al-Qalam", "Al-Haqqah", "Al-Maarij",
        "Nuh", "Al-Jinn", "Al-Muzzammil", "Al-Muddaththir", "Al-Qiyamah",
        "Al-Insan", "Al-Mursalat", "An-Naba", "An-Naziat", "Abasa",
        "At-Takwir", "Al-Infitar", "Al-Mutaffifin", "Al-Inshiqaq", "Al-Buruj",
        "At-Tariq", "Al-Ala", "Al-Ghashiyah", "Al-Fajr", "Al-Balad",
        "Ash-Shams", "Al-Lail", "Ad-Duha", "Ash-Sharh", "At-Tin",
        "Al-Alaq", "Al-Qadr", "Al-Bayyinah", "Az-Zalzalah", "Al-Adiyat",
        "Al-Qariah", "At-Takathur", "Al-Asr", "Al-Humazah", "Al-Fil",
        "Quraish", "Al-Maun", "Al-Kawthar", "Al-Kafirun", "An-Nasr",
        "Al-Masad", "Al-Ikhlas", "Al-Falaq", "An-Nas"
    };

    private static final String[] DIVINE_NAMES = {
        "Allah", "Ar-Rahman", "Ar-Rahim", "Al-Malik", "Al-Quddus",
        "As-Salam", "Al-Mumin", "Al-Muhaymin", "Al-Aziz", "Al-Jabbar",
        "Al-Mutakabbir", "Al-Khaliq", "Al-Bari", "Al-Musawwir", "Al-Ghaffar",
        "Al-Qahhar", "Al-Wahhab", "Ar-Razzaq", "Al-Fattah", "Al-Alim",
        "Al-Qabid", "Al-Basit", "Al-Khafid", "Ar-Rafi", "Al-Muizz",
        "Al-Mudhill", "As-Sami", "Al-Basir", "Al-Hakam", "Al-Adl",
        "Al-Latif", "Al-Khabir", "Al-Halim", "Al-Azim", "Al-Ghafur",
        "Ash-Shakur", "Al-Ali", "Al-Kabir", "Al-Hafiz", "Al-Muqit",
        "Al-Hasib", "Al-Jalil", "Al-Karim", "Ar-Raqib", "Al-Mujib",
        "Al-Wasi", "Al-Hakim", "Al-Wadud", "Al-Majid", "Al-Baith",
        "Ash-Shahid", "Al-Haqq", "Al-Wakil", "Al-Qawi", "Al-Matin",
        "Al-Wali", "Al-Hamid", "Al-Muhsi", "Al-Mubdi", "Al-Muid",
        "Al-Muhyi", "Al-Mumit", "Al-Hayy", "Al-Qayyum", "Al-Wajid",
        "Al-Majid", "Al-Wahid", "As-Samad", "Al-Qadir", "Al-Muqtadir",
        "Al-Muqaddim", "Al-Muakhkhir", "Al-Awwal", "Al-Akhir", "Az-Zahir",
        "Al-Batin", "Al-Wali", "Al-Mutaali", "Al-Barr", "At-Tawwab",
        "Al-Muntaqim", "Al-Afuw", "Ar-Rauf", "Malik-ul-Mulk", "Dhul-Jalali-wal-Ikram",
        "Al-Muqsit", "Al-Jami", "Al-Ghani", "Al-Mughni", "Al-Mani",
        "Ad-Darr", "An-Nafi", "An-Nur", "Al-Hadi", "Al-Badi",
        "Al-Baqi", "Al-Warith", "Ar-Rashid", "As-Sabur"
    };

    private static final String[] PROPHETS = {
        "Adam", "Idris", "Nuh", "Hud", "Saleh",
        "Ibrahim", "Lut", "Ismail", "Ishaq", "Yaqub",
        "Yusuf", "Ayyub", "Shuaib", "Musa", "Harun",
        "Dhul-Kifl", "Daud", "Sulaiman", "Ilyas", "Alyasa",
        "Yunus", "Zakariya", "Yahya", "Isa", "Muhammad"
    };

    private static final String[] ISLAMIC_TERMS = {
        "Tawhid", "Iman", "Islam", "Ihsan", "Taqwa",
        "Salat", "Salah", "Zakat", "Sawm", "Hajj",
        "Shahada", "Quran", "Hadith", "Sunnah", "Fiqh",
        "Sharia", "Ummah", "Dua", "Dhikr", "Ayat",
        "Surah", "Juz", "Ruku", "Sajdah", "Raka'ah",
        "Wudu", "Ghusl", "Tahara", "Najis", "Halal",
        "Haram", "Makruh", "Mustahab", "Mubah", "Fard",
        "Wajib", "Sunnah", "Nafl", "Khutbah", "Imam",
        "Masjid", "Mihrab", "Minbar", "Qiblah", "Kaaba",
        "Mecca", "Medina", "Baitul-Maqdis", "Ramadan", "Eid",
        "Laylatul-Qadr", "Isra", "Miraj", "Hijrah", "Badr",
        "Uhud", "Khandaq", "Hudaybiyyah", "Tabuk", "Fatih",
        "Jibreel", "Mikail", "Israfil", "Azrael", "Munkar",
        "Nakir", "Jannah", "Jahannam", "Barzakh", "Qiyamah",
        "Hashr", "Mizan", "Sirat", "Shafaat", "Kawthar"
    };

    private static final String[] COMMON_WORDS = {
        "alhamdulillah", "subhanallah", "allahu-akbar", "astaghfirullah",
        "bismillah", "inshaallah", "mashaallah", "jazakallah",
        "barakallah", "allahumma", "ameen", "yarhamukallah",
        "assalamu-alaikum", "wa-alaikum-salam", "rahmatullahi-wa-barakatuh"
    };

    private static final String[] QURANIC_CONCEPTS = {
        "Faith", "Belief", "Worship", "Prayer", "Patience",
        "Gratitude", "Mercy", "Compassion", "Justice", "Truth",
        "Knowledge", "Wisdom", "Guidance", "Forgiveness", "Repentance",
        "Paradise", "Hell", "Angels", "Prophets", "Books",
        "Destiny", "Judgment", "Resurrection", "Creation", "Universe",
        "Life", "Death", "Soul", "Heart", "Mind",
        "Good", "Evil", "Right", "Wrong", "Virtue",
        "Sin", "Charity", "Fasting", "Pilgrimage", "Sacrifice",
        "Brotherhood", "Unity", "Family", "Parents", "Children",
        "Society", "Peace", "War", "Covenant", "Promise",
        "Love", "Hope", "Fear", "Trust", "Humility",
        "Pride", "Arrogance", "Jealousy", "Envy", "Anger",
        "Forgiveness", "Mercy", "Kindness", "Generosity", "Honesty"
    };

    private static final String[] JUZ_NAMES = {
        "Juz 1", "Juz 2", "Juz 3", "Juz 4", "Juz 5",
        "Juz 6", "Juz 7", "Juz 8", "Juz 9", "Juz 10",
        "Juz 11", "Juz 12", "Juz 13", "Juz 14", "Juz 15",
        "Juz 16", "Juz 17", "Juz 18", "Juz 19", "Juz 20",
        "Juz 21", "Juz 22", "Juz 23", "Juz 24", "Juz 25",
        "Juz 26", "Juz 27", "Juz 28", "Juz 29", "Juz 30",
        "Juz Amma" // Popular name for Juz 30
    };

    private static final String[] PILLARS_OF_ISLAM = {
        "Shahada", "Shahadah", "Testimony of Faith",
        "Salat", "Prayer", "Five Daily Prayers",
        "Zakat", "Charity", "Almsgiving",
        "Sawm", "Fasting", "Ramadan Fasting",
        "Hajj", "Pilgrimage", "Pilgrimage to Mecca"
    };

    private static final String[] PILLARS_OF_IMAN = {
        "Belief in Allah", "Belief in Angels",
        "Belief in Books", "Belief in Prophets",
        "Belief in Day of Judgment", "Belief in Qadar",
        "Qadar", "Divine Decree", "Predestination"
    };

    private static final String[] ANGELS = {
        "Jibreel", "Jibril", "Gabriel",
        "Mikail", "Mikaeel", "Michael",
        "Israfil", "Izrail", "Azrael",
        "Munkar", "Nakir", "Ridwan", "Malik"
    };

    private static final String[] HOLY_BOOKS = {
        "Quran", "Al-Quran", "Koran",
        "Torah", "Tawrat", "Taurat",
        "Zabur", "Psalms",
        "Injil", "Gospel", "Bible"
    };

    private static final String[] ISLAMIC_MONTHS = {
        "Muharram", "Safar", "Rabi-al-Awwal", "Rabi-al-Thani",
        "Jumada-al-Awwal", "Jumada-al-Thani",
        "Rajab", "Shaban", "Ramadan", "Shawwal",
        "Dhul-Qadah", "Dhul-Hijjah"
    };

    private static final String[] IMPORTANT_NIGHTS = {
        "Laylatul-Qadr", "Night of Power", "Night of Decree",
        "Laylatul-Miraj", "Night Journey", "Ascension",
        "Laylatul-Barat", "Night of Forgiveness",
        "Jumu'ah", "Friday", "Day of Gathering"
    };

    private static final String[] ISLAMIC_PRAYERS = {
        "Fajr", "Dawn Prayer",
        "Dhuhr", "Noon Prayer", "Zuhr",
        "Asr", "Afternoon Prayer",
        "Maghrib", "Sunset Prayer",
        "Isha", "Night Prayer",
        "Tahajjud", "Night Vigil",
        "Witr", "Odd Prayer",
        "Tarawih", "Ramadan Night Prayer"
    };

    private static final String[] PLACES_IN_ISLAM = {
        "Mecca", "Makkah", "Mecca Sharif",
        "Medina", "Madinah", "Medina Munawwarah",
        "Jerusalem", "Al-Quds", "Baitul-Maqdis",
        "Kaaba", "Kabah", "Holy Kaaba",
        "Masjid-al-Haram", "Grand Mosque",
        "Masjid-an-Nabawi", "Prophet's Mosque",
        "Masjid-al-Aqsa", "Al-Aqsa Mosque",
        "Mount Arafat", "Arafah", "Jabal Rahmah",
        "Mina", "Muzdalifah", "Safa", "Marwah"
    };

    private static final String[] VIRTUES = {
        "Sabr", "Patience", "Perseverance",
        "Shukr", "Gratitude", "Thankfulness",
        "Ikhlas", "Sincerity", "Purity of Intention",
        "Tawakkul", "Trust in Allah", "Reliance",
        "Adl", "Justice", "Fairness",
        "Ihsan", "Excellence", "Perfection",
        "Rahma", "Mercy", "Compassion",
        "Amanah", "Trustworthiness", "Honesty",
        "Sidq", "Truthfulness", "Sincerity"
    };

    private static final String[] ARABIC_KEYWORDS = {
        "rabb", "ilah", "malik", "rahman", "rahim",
        "hayy", "qayyum", "ghafur", "wadud", "latif",
        "alim", "hakim", "aziz", "qawi", "qadir",
        "samad", "ahad", "nur", "haqq", "salam",
        "mumin", "muhaymin", "khaliq", "bari", "musawwir",
        "tawwab", "afuw", "halim", "sabur", "shakur"
    };

    /**
     * Get all vocabulary terms as a list
     */
    public static List<String> getAllTerms() {
        List<String> allTerms = new ArrayList<>();
        
        allTerms.addAll(Arrays.asList(SURAH_NAMES));
        allTerms.addAll(Arrays.asList(DIVINE_NAMES));
        allTerms.addAll(Arrays.asList(PROPHETS));
        allTerms.addAll(Arrays.asList(ISLAMIC_TERMS));
        allTerms.addAll(Arrays.asList(COMMON_WORDS));
        allTerms.addAll(Arrays.asList(QURANIC_CONCEPTS));
        allTerms.addAll(Arrays.asList(ARABIC_KEYWORDS));
        allTerms.addAll(Arrays.asList(JUZ_NAMES));
        allTerms.addAll(Arrays.asList(PILLARS_OF_ISLAM));
        allTerms.addAll(Arrays.asList(PILLARS_OF_IMAN));
        allTerms.addAll(Arrays.asList(ANGELS));
        allTerms.addAll(Arrays.asList(HOLY_BOOKS));
        allTerms.addAll(Arrays.asList(ISLAMIC_MONTHS));
        allTerms.addAll(Arrays.asList(IMPORTANT_NIGHTS));
        allTerms.addAll(Arrays.asList(ISLAMIC_PRAYERS));
        allTerms.addAll(Arrays.asList(PLACES_IN_ISLAM));
        allTerms.addAll(Arrays.asList(VIRTUES));
        
        return allTerms;
    }

    /**
     * Get categorized vocabulary
     */
    public static Map<String, List<String>> getCategorizedTerms() {
        Map<String, List<String>> categories = new HashMap<>();
        
        categories.put("Surah Names", Arrays.asList(SURAH_NAMES));
        categories.put("Divine Names (99 Names of Allah)", Arrays.asList(DIVINE_NAMES));
        categories.put("Prophets", Arrays.asList(PROPHETS));
        categories.put("Islamic Terms", Arrays.asList(ISLAMIC_TERMS));
        categories.put("Common Expressions", Arrays.asList(COMMON_WORDS));
        categories.put("Quranic Concepts", Arrays.asList(QURANIC_CONCEPTS));
        categories.put("Arabic Keywords", Arrays.asList(ARABIC_KEYWORDS));
        categories.put("Juz (Parts of Quran)", Arrays.asList(JUZ_NAMES));
        categories.put("Pillars of Islam", Arrays.asList(PILLARS_OF_ISLAM));
        categories.put("Pillars of Iman", Arrays.asList(PILLARS_OF_IMAN));
        categories.put("Angels", Arrays.asList(ANGELS));
        categories.put("Holy Books", Arrays.asList(HOLY_BOOKS));
        categories.put("Islamic Months", Arrays.asList(ISLAMIC_MONTHS));
        categories.put("Important Nights", Arrays.asList(IMPORTANT_NIGHTS));
        categories.put("Islamic Prayers", Arrays.asList(ISLAMIC_PRAYERS));
        categories.put("Sacred Places", Arrays.asList(PLACES_IN_ISLAM));
        categories.put("Islamic Virtues", Arrays.asList(VIRTUES));
        
        return categories;
    }

    /**
     * Get total vocabulary size
     */
    public static int getTotalTerms() {
        return SURAH_NAMES.length + DIVINE_NAMES.length + PROPHETS.length +
               ISLAMIC_TERMS.length + COMMON_WORDS.length + QURANIC_CONCEPTS.length +
               ARABIC_KEYWORDS.length + JUZ_NAMES.length + PILLARS_OF_ISLAM.length +
               PILLARS_OF_IMAN.length + ANGELS.length + HOLY_BOOKS.length +
               ISLAMIC_MONTHS.length + IMPORTANT_NIGHTS.length + ISLAMIC_PRAYERS.length +
               PLACES_IN_ISLAM.length + VIRTUES.length;
    }
}

