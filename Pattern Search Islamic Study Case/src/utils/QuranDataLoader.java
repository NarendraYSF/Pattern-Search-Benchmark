package utils;

import models.Ayat;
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
        alFatihah.setRevelationOrder(5);
        alFatihah.setRevelationPlace("Makkah");
        alFatihah.addAlternateName("Ummul Kitab");
        alFatihah.addAlternateName("As-Sab'ul Mathani");
        alFatihah.addAlternateName("Ummul Quran");
        alFatihah.setPrimaryTheme("Prayer and Guidance");
        alFatihah.addSubTheme("Tawhid");
        alFatihah.addSubTheme("Worship");
        alFatihah.addSubTheme("Seeking Help");
        alFatihah.setJuzRange(1, 1);
        alFatihah.setPageRange(1, 1);
        alFatihah.setRukuCount(1);
        alFatihah.setKeyMessage("The essence of worship and seeking guidance from Allah");
        alFatihah.setHistoricalBackground("Revealed early in Makkah, recited in every unit of prayer");
        alFatihah.addFamousAyat("1:5");
        alFatihah.addFamousAyat("1:6");
        
        Ayat ayat1_1 = new Ayat(1, 1, 
            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            "Bismillahir Rahmanir Rahim",
            "Dengan nama Allah Yang Maha Pengasih, Maha Penyayang");
        ayat1_1.setJuzNumber(1);
        ayat1_1.setPageNumber(1);
        ayat1_1.setHizbNumber(1);
        ayat1_1.setManzilNumber("1");
        ayat1_1.addTheme("Basmalah");
        ayat1_1.addTheme("Divine Names");
        ayat1_1.addKeyword("Rahman");
        ayat1_1.addKeyword("Rahim");
        ayat1_1.addKeyword("Allah");
        alFatihah.addAyat(ayat1_1);
        
        Ayat ayat1_2 = new Ayat(1, 2,
            "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ",
            "Alhamdu lillahi rabbil 'alamin",
            "Segala puji bagi Allah, Tuhan seluruh alam");
        ayat1_2.setJuzNumber(1);
        ayat1_2.setPageNumber(1);
        ayat1_2.addTheme("Praise");
        ayat1_2.addTheme("Lordship");
        ayat1_2.addKeyword("Hamd");
        ayat1_2.addKeyword("Rabb");
        ayat1_2.addKeyword("Alamin");
        alFatihah.addAyat(ayat1_2);
        
        Ayat ayat1_3 = new Ayat(1, 3,
            "الرَّحْمَٰنِ الرَّحِيمِ",
            "Ar-Rahmanir Rahim",
            "Yang Maha Pengasih, Maha Penyayang");
        ayat1_3.setJuzNumber(1);
        ayat1_3.setPageNumber(1);
        ayat1_3.addTheme("Mercy");
        ayat1_3.addKeyword("Rahman");
        ayat1_3.addKeyword("Rahim");
        alFatihah.addAyat(ayat1_3);
        
        Ayat ayat1_4 = new Ayat(1, 4,
            "مَالِكِ يَوْمِ الدِّينِ",
            "Maliki yaumid din",
            "Pemilik hari pembalasan");
        ayat1_4.setJuzNumber(1);
        ayat1_4.setPageNumber(1);
        ayat1_4.addTheme("Day of Judgment");
        ayat1_4.addKeyword("Malik");
        ayat1_4.addKeyword("Yaumuddin");
        alFatihah.addAyat(ayat1_4);
        
        Ayat ayat1_5 = new Ayat(1, 5,
            "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ",
            "Iyyaka na'budu wa iyyaka nasta'in",
            "Hanya kepada-Mu kami menyembah dan hanya kepada-Mu kami mohon pertolongan");
        ayat1_5.setJuzNumber(1);
        ayat1_5.setPageNumber(1);
        ayat1_5.addTheme("Worship");
        ayat1_5.addTheme("Seeking Help");
        ayat1_5.addKeyword("Ibadah");
        ayat1_5.addKeyword("Istianah");
        ayat1_5.setHistoricalContext("Core principle of worship and dependence on Allah alone");
        alFatihah.addAyat(ayat1_5);
        
        Ayat ayat1_6 = new Ayat(1, 6,
            "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ",
            "Ihdinash shiratal mustaqim",
            "Tunjukilah kami jalan yang lurus");
        ayat1_6.setJuzNumber(1);
        ayat1_6.setPageNumber(1);
        ayat1_6.addTheme("Guidance");
        ayat1_6.addKeyword("Hidayah");
        ayat1_6.addKeyword("Sirat");
        ayat1_6.addKeyword("Mustaqim");
        alFatihah.addAyat(ayat1_6);
        
        Ayat ayat1_7 = new Ayat(1, 7,
            "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ",
            "Shiratal ladhina an'amta 'alaihim ghairil maghdubi 'alaihim waladh dhallin",
            "(yaitu) jalan orang-orang yang telah Engkau beri nikmat, bukan (jalan) mereka yang dimurkai, dan bukan (pula jalan) mereka yang sesat");
        ayat1_7.setJuzNumber(1);
        ayat1_7.setPageNumber(1);
        ayat1_7.addTheme("Guidance");
        ayat1_7.addTheme("Warning");
        ayat1_7.addKeyword("Nikmat");
        ayat1_7.addKeyword("Maghdub");
        ayat1_7.addKeyword("Dhallin");
        alFatihah.addAyat(ayat1_7);
        
        surahs.add(alFatihah);
        
        // Al-Ikhlas (Surah 112)
        Surah alIkhlas = new Surah(112, "الإخلاص", "Al-Ikhlas", "The Sincerity", "Makkiyah", 4);
        alIkhlas.setRevelationOrder(22);
        alIkhlas.setRevelationPlace("Makkah");
        alIkhlas.addAlternateName("At-Tawhid");
        alIkhlas.setPrimaryTheme("Oneness of Allah (Tawhid)");
        alIkhlas.addSubTheme("Divine Unity");
        alIkhlas.addSubTheme("Monotheism");
        alIkhlas.setJuzRange(30, 30);
        alIkhlas.setPageRange(604, 604);
        alIkhlas.setRukuCount(1);
        alIkhlas.setKeyMessage("Pure monotheism and the unique nature of Allah");
        alIkhlas.setHistoricalBackground("Revealed when polytheists asked about Allah's lineage");
        alIkhlas.addFamousAyat("112:1");
        alIkhlas.addRelatedSurah("Al-Kafirun");
        alIkhlas.addRelatedSurah("Al-Falaq");
        alIkhlas.addRelatedSurah("An-Nas");
        
        Ayat ayat112_1 = new Ayat(112, 1,
            "قُلْ هُوَ اللَّهُ أَحَدٌ",
            "Qul huwa Allahu ahad",
            "Katakanlah (Muhammad), 'Dialah Allah, Yang Maha Esa'");
        ayat112_1.setJuzNumber(30);
        ayat112_1.setPageNumber(604);
        ayat112_1.setManzilNumber("7");
        ayat112_1.addTheme("Tawhid");
        ayat112_1.addTheme("Oneness");
        ayat112_1.addKeyword("Allah");
        ayat112_1.addKeyword("Ahad");
        ayat112_1.setHistoricalContext("Response to polytheists questioning Allah's nature");
        alIkhlas.addAyat(ayat112_1);
        
        Ayat ayat112_2 = new Ayat(112, 2,
            "اللَّهُ الصَّمَدُ",
            "Allahush shamad",
            "Allah tempat meminta segala sesuatu");
        ayat112_2.setJuzNumber(30);
        ayat112_2.setPageNumber(604);
        ayat112_2.addTheme("Divine Attributes");
        ayat112_2.addKeyword("Samad");
        ayat112_2.addKeyword("Self-Sufficient");
        alIkhlas.addAyat(ayat112_2);
        
        Ayat ayat112_3 = new Ayat(112, 3,
            "لَمْ يَلِدْ وَلَمْ يُولَدْ",
            "Lam yalid wa lam yulad",
            "(Dia) tidak beranak dan tidak pula diperanakkan");
        ayat112_3.setJuzNumber(30);
        ayat112_3.setPageNumber(604);
        ayat112_3.addTheme("Divine Transcendence");
        ayat112_3.addKeyword("Uncreated");
        alIkhlas.addAyat(ayat112_3);
        
        Ayat ayat112_4 = new Ayat(112, 4,
            "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ",
            "Wa lam yakul lahu kufuwan ahad",
            "Dan tidak ada sesuatu yang setara dengan-Nya");
        ayat112_4.setJuzNumber(30);
        ayat112_4.setPageNumber(604);
        ayat112_4.addTheme("Divine Uniqueness");
        ayat112_4.addKeyword("Kufuwan");
        ayat112_4.addKeyword("Incomparable");
        alIkhlas.addAyat(ayat112_4);
        
        surahs.add(alIkhlas);
        
        // Al-Baqarah ayat pilihan (Surah 2)
        Surah alBaqarah = new Surah(2, "البقرة", "Al-Baqarah", "The Cow", "Madaniyah", 286);
        alBaqarah.setRevelationOrder(87);
        alBaqarah.setRevelationPlace("Madinah");
        alBaqarah.setPrimaryTheme("Legislation and Guidance");
        alBaqarah.addSubTheme("Faith");
        alBaqarah.addSubTheme("Law");
        alBaqarah.addSubTheme("History");
        alBaqarah.setJuzRange(1, 3);
        alBaqarah.setPageRange(2, 49);
        alBaqarah.setRukuCount(40);
        alBaqarah.setKeyMessage("Comprehensive guidance for Muslim community");
        alBaqarah.setHistoricalBackground("Revealed over several years in Madinah");
        alBaqarah.addFamousAyat("2:255");
        alBaqarah.addFamousAyat("2:153");
        alBaqarah.addFamousAyat("2:286");
        alBaqarah.addRelatedSurah("Al-Imran");
        
        Ayat ayat2_255 = new Ayat(2, 255,
            "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ",
            "Allahu la ilaha illa huwal hayyul qayyum, la ta'khudhuhu sinatun wa la naum, lahu ma fis samawati wa ma fil ard",
            "Allah, tidak ada tuhan selain Dia. Yang Mahahidup, Yang terus-menerus mengurus (makhluk-Nya), tidak mengantuk dan tidak tidur. Milik-Nya apa yang ada di langit dan apa yang ada di bumi");
        ayat2_255.setJuzNumber(3);
        ayat2_255.setPageNumber(42);
        ayat2_255.setManzilNumber("1");
        ayat2_255.addTheme("Ayat Kursi");
        ayat2_255.addTheme("Divine Attributes");
        ayat2_255.addTheme("Throne Verse");
        ayat2_255.addKeyword("Hayy");
        ayat2_255.addKeyword("Qayyum");
        ayat2_255.addKeyword("Kursi");
        ayat2_255.setHistoricalContext("Greatest verse in the Quran according to hadith");
        ayat2_255.setTafsirReference("Protection verse, recited for safety");
        alBaqarah.addAyat(ayat2_255);
        
        Ayat ayat2_153 = new Ayat(2, 153,
            "يَا أَيُّهَا الَّذِينَ آمَنُوا اسْتَعِينُوا بِالصَّبْرِ وَالصَّلَاةِ ۚ إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
            "Ya ayyuhal ladhina amanus ta'inu bis sabri was salah, innallaha ma'ash shabirin",
            "Wahai orang-orang yang beriman! Mohonlah pertolongan (kepada Allah) dengan sabar dan salat. Sungguh, Allah beserta orang-orang yang sabar");
        ayat2_153.setJuzNumber(2);
        ayat2_153.setPageNumber(23);
        ayat2_153.addTheme("Patience");
        ayat2_153.addTheme("Prayer");
        ayat2_153.addKeyword("Sabr");
        ayat2_153.addKeyword("Salah");
        ayat2_153.addKeyword("Istianah");
        alBaqarah.addAyat(ayat2_153);
        
        Ayat ayat2_286 = new Ayat(2, 286,
            "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
            "La yukallifullahu nafsan illa wus'aha",
            "Allah tidak membebani seseorang melainkan sesuai dengan kesanggupannya");
        ayat2_286.setJuzNumber(3);
        ayat2_286.setPageNumber(49);
        ayat2_286.addTheme("Divine Mercy");
        ayat2_286.addTheme("Accountability");
        ayat2_286.addKeyword("Taklif");
        ayat2_286.addKeyword("Wus");
        ayat2_286.setHistoricalContext("Final verse of Al-Baqarah, often recited in prayers");
        alBaqarah.addAyat(ayat2_286);
        
        surahs.add(alBaqarah);
        
        // Ar-Rahman ayat pilihan (Surah 55)
        Surah arRahman = new Surah(55, "الرحمن", "Ar-Rahman", "The Most Merciful", "Madaniyah", 78);
        arRahman.setRevelationOrder(97);
        arRahman.setRevelationPlace("Madinah");
        arRahman.setPrimaryTheme("Divine Blessings");
        arRahman.addSubTheme("Gratitude");
        arRahman.addSubTheme("Creation");
        arRahman.addSubTheme("Paradise");
        arRahman.setJuzRange(27, 27);
        arRahman.setPageRange(531, 534);
        arRahman.setRukuCount(3);
        arRahman.setKeyMessage("Enumerate and reflect on Allah's countless blessings");
        arRahman.setHistoricalBackground("Known for its repeated refrain about Allah's favors");
        arRahman.addFamousAyat("55:13");
        
        Ayat ayat55_1 = new Ayat(55, 1,
            "الرَّحْمَٰنُ",
            "Ar-Rahman",
            "(Allah) Yang Maha Pengasih");
        ayat55_1.setJuzNumber(27);
        ayat55_1.setPageNumber(531);
        ayat55_1.setManzilNumber("6");
        ayat55_1.addTheme("Divine Names");
        ayat55_1.addKeyword("Rahman");
        arRahman.addAyat(ayat55_1);
        
        Ayat ayat55_2 = new Ayat(55, 2,
            "عَلَّمَ الْقُرْآنَ",
            "'Allamal Qur'an",
            "Yang telah mengajarkan Al-Qur'an");
        ayat55_2.setJuzNumber(27);
        ayat55_2.setPageNumber(531);
        ayat55_2.addTheme("Knowledge");
        ayat55_2.addTheme("Revelation");
        ayat55_2.addKeyword("Quran");
        ayat55_2.addKeyword("Teaching");
        arRahman.addAyat(ayat55_2);
        
        Ayat ayat55_3 = new Ayat(55, 3,
            "خَلَقَ الْإِنسَانَ",
            "Khalaqal insan",
            "Dia menciptakan manusia");
        ayat55_3.setJuzNumber(27);
        ayat55_3.setPageNumber(531);
        ayat55_3.addTheme("Creation");
        ayat55_3.addKeyword("Khalq");
        ayat55_3.addKeyword("Insan");
        arRahman.addAyat(ayat55_3);
        
        Ayat ayat55_13 = new Ayat(55, 13,
            "فَبِأَيِّ آلَاءِ رَبِّكُمَا تُكَذِّبَانِ",
            "Fabi ayyi ala'i rabbikuma tukadhdhibani",
            "Maka nikmat Tuhanmu yang manakah yang kamu dustakan?");
        ayat55_13.setJuzNumber(27);
        ayat55_13.setPageNumber(531);
        ayat55_13.addTheme("Gratitude");
        ayat55_13.addTheme("Reflection");
        ayat55_13.addKeyword("Ala");
        ayat55_13.addKeyword("Nikmat");
        ayat55_13.setHistoricalContext("This refrain is repeated 31 times in the surah");
        arRahman.addAyat(ayat55_13);
        
        surahs.add(arRahman);
        
        // Al-Kahf ayat pilihan (Surah 18)
        Surah alKahf = new Surah(18, "الكهف", "Al-Kahf", "The Cave", "Makkiyah", 110);
        alKahf.addAyat(new Ayat(18, 1,
            "الْحَمْدُ لِلَّهِ الَّذِي أَنزَلَ عَلَىٰ عَبْدِهِ الْكِتَابَ",
            "Alhamdu lillahil ladhi anzala 'ala 'abdihil kitab",
            "Segala puji bagi Allah yang telah menurunkan Kitab (Al-Qur'an) kepada hamba-Nya"));
        alKahf.addAyat(new Ayat(18, 10,
            "إِذْ أَوَى الْفِتْيَةُ إِلَى الْكَهْفِ فَقَالُوا رَبَّنَا آتِنَا مِن لَّدُنكَ رَحْمَةً",
            "Idh awal fityatu ilal kahfi faqalu rabbana atina mil ladunka rahmah",
            "(Yaitu) ketika para pemuda itu mencari perlindungan ke dalam gua, lalu mereka berdoa, 'Ya Tuhan kami, berilah kami rahmat dari sisi-Mu'"));
        alKahf.addAyat(new Ayat(18, 29,
            "وَقُلِ الْحَقُّ مِن رَّبِّكُمْ ۖ فَمَن شَاءَ فَلْيُؤْمِن وَمَن شَاءَ فَلْيَكْفُرْ",
            "Waqulil haqqu mir rabbikum faman sha'a falyu'min waman sha'a falyakfur",
            "Dan katakanlah: 'Kebenaran itu dari Tuhanmu, maka barangsiapa menghendaki (beriman) hendaklah dia beriman, dan barangsiapa menghendaki (kafir) biarlah dia kafir'"));
        alKahf.addAyat(new Ayat(18, 46,
            "الْمَالُ وَالْبَنُونَ زِينَةُ الْحَيَاةِ الدُّنْيَا ۖ وَالْبَاقِيَاتُ الصَّالِحَاتُ خَيْرٌ عِندَ رَبِّكَ",
            "Almalu walbanuna zinatul hayatid dunya walbaaqiyatus saalihatu khairun 'inda rabbika",
            "Harta dan anak-anak adalah perhiasan kehidupan dunia tetapi amalan-amalan yang kekal lagi saleh adalah lebih baik pahalanya di sisi Tuhanmu"));
        surahs.add(alKahf);
        
        // Yasin (Surah 36)
        Surah yasin = new Surah(36, "يس", "Yasin", "Yasin", "Makkiyah", 83);
        yasin.addAyat(new Ayat(36, 1,
            "يس",
            "Ya Sin",
            "Ya Sin"));
        yasin.addAyat(new Ayat(36, 2,
            "وَالْقُرْآنِ الْحَكِيمِ",
            "Wal qur'anil hakim",
            "Demi Al-Qur'an yang penuh hikmah"));
        yasin.addAyat(new Ayat(36, 3,
            "إِنَّكَ لَمِنَ الْمُرْسَلِينَ",
            "Innaka laminal mursalin",
            "Sungguh, engkau (Muhammad) benar-benar salah seorang rasul"));
        yasin.addAyat(new Ayat(36, 9,
            "وَجَعَلْنَا مِن بَيْنِ أَيْدِيهِمْ سَدًّا وَمِنْ خَلْفِهِمْ سَدًّا فَأَغْشَيْنَاهُمْ فَهُمْ لَا يُبْصِرُونَ",
            "Waja'alna mim baini aidihim saddan wamin khalfihim saddan fa aghshainahum fahum la yubsirun",
            "Dan Kami jadikan di hadapan mereka dinding dan di belakang mereka dinding (pula), dan Kami tutup (pandangan) mereka sehingga mereka tidak dapat melihat"));
        yasin.addAyat(new Ayat(36, 82,
            "إِنَّمَا أَمْرُهُ إِذَا أَرَادَ شَيْئًا أَن يَقُولَ لَهُ كُن فَيَكُونُ",
            "Innama amruhu idha arada shai'an an yaqula lahu kun fayakun",
            "Sungguh, urusan-Nya apabila Dia menghendaki sesuatu Dia hanya berkata kepadanya, 'Jadilah!' Maka jadilah sesuatu itu"));
        surahs.add(yasin);
        
        // Al-Mulk (Surah 67)
        Surah alMulk = new Surah(67, "الملك", "Al-Mulk", "The Sovereignty", "Makkiyah", 30);
        alMulk.addAyat(new Ayat(67, 1,
            "تَبَارَكَ الَّذِي بِيَدِهِ الْمُلْكُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ",
            "Tabarakal ladhi biyadihil mulku wahuwa 'ala kulli shai'in qadir",
            "Mahasuci Allah yang di tangan-Nya segala kekuasaan, dan Dia Mahakuasa atas segala sesuatu"));
        alMulk.addAyat(new Ayat(67, 2,
            "الَّذِي خَلَقَ الْمَوْتَ وَالْحَيَاةَ لِيَبْلُوَكُمْ أَيُّكُمْ أَحْسَنُ عَمَلًا",
            "Alladhi khalaqal mauta wal hayata liyabluwakum ayyukum ahsanu 'amala",
            "Yang menciptakan mati dan hidup, untuk menguji kamu, siapa di antara kamu yang lebih baik amalnya"));
        alMulk.addAyat(new Ayat(67, 15,
            "هُوَ الَّذِي جَعَلَ لَكُمُ الْأَرْضَ ذَلُولًا فَامْشُوا فِي مَنَاكِبِهَا وَكُلُوا مِن رِّزْقِهِ",
            "Huwal ladhi ja'ala lakumul arda dhalulam famsu fi manakibiha wa kulu mir rizqih",
            "Dialah yang menjadikan bumi untuk kamu yang mudah dijelajahi, maka jelajahilah di segala penjurunya dan makanlah sebagian dari rezeki-Nya"));
        surahs.add(alMulk);
        
        // Al-Waqiah (Surah 56)
        Surah alWaqiah = new Surah(56, "الواقعة", "Al-Waqiah", "The Inevitable", "Makkiyah", 96);
        alWaqiah.addAyat(new Ayat(56, 1,
            "إِذَا وَقَعَتِ الْوَاقِعَةُ",
            "Idha waqa'atil waqi'ah",
            "Apabila terjadi hari Kiamat"));
        alWaqiah.addAyat(new Ayat(56, 2,
            "لَيْسَ لِوَقْعَتِهَا كَاذِبَةٌ",
            "Laisa liwaq'atiha kadhibah",
            "Tidak ada yang dapat mendustakan kejadiannya (hari Kiamat)"));
        alWaqiah.addAyat(new Ayat(56, 75,
            "فَلَا أُقْسِمُ بِمَوَاقِعِ النُّجُومِ",
            "Fala uqsimu bimawaqi'in nujum",
            "Aku bersumpah demi tempat beredarnya bintang-bintang"));
        alWaqiah.addAyat(new Ayat(56, 76,
            "وَإِنَّهُ لَقَسَمٌ لَّوْ تَعْلَمُونَ عَظِيمٌ",
            "Wa innahu laqasamun lau ta'lamuna 'adhim",
            "Dan sungguh, sumpah itu sangat besar, seandainya kamu mengetahui"));
        surahs.add(alWaqiah);
        
        // Al-Hashr (Surah 59)
        Surah alHashr = new Surah(59, "الحشر", "Al-Hashr", "The Exile", "Madaniyah", 24);
        alHashr.addAyat(new Ayat(59, 22,
            "هُوَ اللَّهُ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ عَالِمُ الْغَيْبِ وَالشَّهَادَةِ هُوَ الرَّحْمَٰنُ الرَّحِيمُ",
            "Huwal lahul ladhi la ilaha illa hu 'alimul ghaibi wash shahadah huwar rahmanur rahim",
            "Dialah Allah, tidak ada tuhan selain Dia, Yang mengetahui yang gaib dan yang nyata, Dia Yang Maha Pengasih, Maha Penyayang"));
        alHashr.addAyat(new Ayat(59, 23,
            "هُوَ اللَّهُ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ الْمَلِكُ الْقُدُّوسُ السَّلَامُ",
            "Huwal lahul ladhi la ilaha illa hul malikul quddusus salam",
            "Dialah Allah, tidak ada tuhan selain Dia, Raja, Yang Mahasuci, Yang Mahasejahtera"));
        alHashr.addAyat(new Ayat(59, 24,
            "هُوَ اللَّهُ الْخَالِقُ الْبَارِئُ الْمُصَوِّرُ ۖ لَهُ الْأَسْمَاءُ الْحُسْنَىٰ",
            "Huwal lahul khaliqul bari'ul musawwir lahul asma'ul husna",
            "Dialah Allah, Pencipta, Yang Mengadakan, Yang Membentuk Rupa, Dia memiliki nama-nama yang indah (Asma'ul Husna)"));
        surahs.add(alHashr);
        
        // Al-Jumuah (Surah 62)
        Surah alJumuah = new Surah(62, "الجمعة", "Al-Jumuah", "The Friday", "Madaniyah", 11);
        alJumuah.addAyat(new Ayat(62, 1,
            "يُسَبِّحُ لِلَّهِ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ",
            "Yusabbihu lillahi ma fis samawati wa ma fil ard",
            "Bertasbih kepada Allah apa yang ada di langit dan apa yang ada di bumi"));
        alJumuah.addAyat(new Ayat(62, 9,
            "يَا أَيُّهَا الَّذِينَ آمَنُوا إِذَا نُودِيَ لِلصَّلَاةِ مِن يَوْمِ الْجُمُعَةِ فَاسْعَوْا إِلَىٰ ذِكْرِ اللَّهِ",
            "Ya ayyuhal ladhina amanu idha nudiya lis salati min yaumil jumu'ati fas'au ila dhikril lah",
            "Wahai orang-orang yang beriman! Apabila telah diseru untuk melaksanakan salat pada hari Jumat, maka segeralah kamu mengingat Allah"));
        alJumuah.addAyat(new Ayat(62, 10,
            "فَإِذَا قُضِيَتِ الصَّلَاةُ فَانتَشِرُوا فِي الْأَرْضِ وَابْتَغُوا مِن فَضْلِ اللَّهِ",
            "Fa idha qudiyatis salatu fantashiru fil ardi wabtaghu min fadlil lah",
            "Apabila salat telah dilaksanakan, maka bertebaranlah kamu di bumi dan carilah karunia Allah"));
        surahs.add(alJumuah);
        
        // At-Taghabun (Surah 64)
        Surah atTaghabun = new Surah(64, "التغابن", "At-Taghabun", "The Mutual Disillusion", "Madaniyah", 18);
        atTaghabun.addAyat(new Ayat(64, 1,
            "يُسَبِّحُ لِلَّهِ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ",
            "Yusabbihu lillahi ma fis samawati wa ma fil ard",
            "Apa yang ada di langit dan di bumi bertasbih kepada Allah"));
        atTaghabun.addAyat(new Ayat(64, 11,
            "مَا أَصَابَ مِن مُّصِيبَةٍ إِلَّا بِإِذْنِ اللَّهِ ۗ وَمَن يُؤْمِن بِاللَّهِ يَهْدِ قَلْبَهُ",
            "Ma asaba mim musibatin illa bi idhnillah wa man yu'min billahi yahdi qalbah",
            "Tidak ada suatu musibah yang menimpa (seseorang) kecuali dengan izin Allah; dan barangsiapa beriman kepada Allah, niscaya Dia akan memberi petunjuk kepada hatinya"));
        atTaghabun.addAyat(new Ayat(64, 13,
            "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ ۚ وَعَلَى اللَّهِ فَلْيَتَوَكَّلِ الْمُؤْمِنُونَ",
            "Allahu la ilaha illa hu wa 'alallahi falyatawakkalil mu'minun",
            "Allah, tidak ada tuhan selain Dia. Dan kepada Allah hendaknya orang-orang mukmin bertawakal"));
        surahs.add(atTaghabun);
        
        // Al-Insan (Surah 76)
        Surah alInsan = new Surah(76, "الإنسان", "Al-Insan", "The Man", "Madaniyah", 31);
        alInsan.addAyat(new Ayat(76, 1,
            "هَلْ أَتَىٰ عَلَى الْإِنسَانِ حِينٌ مِّنَ الدَّهْرِ لَمْ يَكُن شَيْئًا مَّذْكُورًا",
            "Hal ata 'alal insani hinun minad dahri lam yakun shai'am madhkura",
            "Bukankah pernah datang kepada manusia satu waktu dari masa, yang ketika itu belum merupakan sesuatu yang dapat disebut?"));
        alInsan.addAyat(new Ayat(76, 2,
            "إِنَّا خَلَقْنَا الْإِنسَانَ مِن نُّطْفَةٍ أَمْشَاجٍ نَّبْتَلِيهِ فَجَعَلْنَاهُ سَمِيعًا بَصِيرًا",
            "Inna khalaqnal insana min nutfatin amshajin nabtalihi faja'alnahu sami'am basira",
            "Sungguh, Kami telah menciptakan manusia dari setetes mani yang bercampur yang Kami hendak mengujinya (dengan perintah dan larangan), karena itu Kami jadikan dia mendengar dan melihat"));
        alInsan.addAyat(new Ayat(76, 3,
            "إِنَّا هَدَيْنَاهُ السَّبِيلَ إِمَّا شَاكِرًا وَإِمَّا كَفُورًا",
            "Inna hadainahus sabila imma shakiraw wa imma kafura",
            "Sungguh, Kami telah menunjukkan kepadanya jalan yang lurus; ada yang bersyukur dan ada pula yang kufur"));
        surahs.add(alInsan);
        
        // Al-Adiyat (Surah 100)
        Surah alAdiyat = new Surah(100, "العاديات", "Al-Adiyat", "The Courser", "Makkiyah", 11);
        alAdiyat.addAyat(new Ayat(100, 1,
            "وَالْعَادِيَاتِ ضَبْحًا",
            "Wal 'adiyati dabha",
            "Demi kuda perang yang berlari kencang terengah-engah"));
        alAdiyat.addAyat(new Ayat(100, 2,
            "فَالْمُورِيَاتِ قَدْحًا",
            "Fal muriyati qadha",
            "Dan kuda yang memercikkan bunga api (dengan pukulan kuku kakinya)"));
        alAdiyat.addAyat(new Ayat(100, 6,
            "إِنَّ الْإِنسَانَ لِرَبِّهِ لَكَنُودٌ",
            "Innal insana lirabbihi lakanud",
            "Sungguh, manusia itu sangat ingkar (tidak bersyukur) kepada Tuhannya"));
        surahs.add(alAdiyat);
        
        // Al-Zalzalah (Surah 99)
        Surah alZalzalah = new Surah(99, "الزلزلة", "Al-Zalzalah", "The Earthquake", "Madaniyah", 8);
        alZalzalah.addAyat(new Ayat(99, 1,
            "إِذَا زُلْزِلَتِ الْأَرْضُ زِلْزَالَهَا",
            "Idha zulzilatil ardu zilzalaha",
            "Apabila bumi diguncangkan dengan guncangan yang dahsyat"));
        alZalzalah.addAyat(new Ayat(99, 2,
            "وَأَخْرَجَتِ الْأَرْضُ أَثْقَالَهَا",
            "Wa akhrajatil ardu athqalaha",
            "Dan bumi mengeluarkan beban-beban berat (yang dikandung)nya"));
        alZalzalah.addAyat(new Ayat(99, 7,
            "فَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ خَيْرًا يَرَهُ",
            "Faman ya'mal mithqala dharratin khairan yarah",
            "Maka barangsiapa mengerjakan kebaikan seberat zarrah, niscaya dia akan melihat (balasan)nya"));
        alZalzalah.addAyat(new Ayat(99, 8,
            "وَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ شَرًّا يَرَهُ",
            "Wa man ya'mal mithqala dharratin sharran yarah",
            "Dan barangsiapa mengerjakan kejahatan seberat zarrah, niscaya dia akan melihat (balasan)nya pula"));
        surahs.add(alZalzalah);
        
        // An-Nas (Surah 114)
        Surah anNas = new Surah(114, "الناس", "An-Nas", "Mankind", "Makkiyah", 6);
        anNas.addAyat(new Ayat(114, 1,
            "قُلْ أَعُوذُ بِرَبِّ النَّاسِ",
            "Qul a'udhu birabbin nas",
            "Katakanlah, 'Aku berlindung kepada Tuhan (yang memelihara dan menguasai) manusia'"));
        anNas.addAyat(new Ayat(114, 2,
            "مَلِكِ النَّاسِ",
            "Malikin nas",
            "Raja manusia"));
        anNas.addAyat(new Ayat(114, 3,
            "إِلَٰهِ النَّاسِ",
            "Ilahin nas",
            "Sembahan manusia"));
        anNas.addAyat(new Ayat(114, 4,
            "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ",
            "Min sharril waswasil khannas",
            "Dari kejahatan (bisikan) syaitan yang biasa bersembunyi"));
        anNas.addAyat(new Ayat(114, 5,
            "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ",
            "Alladhi yuwaswisu fi sudurin nas",
            "Yang membisikkan (kejahatan) ke dalam dada manusia"));
        anNas.addAyat(new Ayat(114, 6,
            "مِنَ الْجِنَّةِ وَالنَّاسِ",
            "Minal jinnati wannas",
            "Dari (golongan) jin dan manusia"));
        surahs.add(anNas);
        
        // Al-Falaq (Surah 113)
        Surah alFalaq = new Surah(113, "الفلق", "Al-Falaq", "The Daybreak", "Makkiyah", 5);
        alFalaq.addAyat(new Ayat(113, 1,
            "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ",
            "Qul a'udhu birabbil falaq",
            "Katakanlah, 'Aku berlindung kepada Tuhan yang menguasai subuh'"));
        alFalaq.addAyat(new Ayat(113, 2,
            "مِن شَرِّ مَا خَلَقَ",
            "Min sharri ma khalaq",
            "Dari kejahatan makhluk-Nya"));
        alFalaq.addAyat(new Ayat(113, 3,
            "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ",
            "Wa min sharri ghasiqin idha waqab",
            "Dan dari kejahatan malam apabila telah gelap gulita"));
        alFalaq.addAyat(new Ayat(113, 4,
            "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ",
            "Wa min sharrin naffathati fil 'uqad",
            "Dan dari kejahatan (perempuan-perempuan) tukang sihir yang meniup pada buhul-buhul (talinya)"));
        alFalaq.addAyat(new Ayat(113, 5,
            "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ",
            "Wa min sharri hasidin idha hasad",
            "Dan dari kejahatan orang yang dengki apabila dia dengki"));
        surahs.add(alFalaq);
        
        return surahs;
    }
    
    /**
     * Menggabungkan semua teks dari semua ayat untuk pencarian
     */
    public static String getAllText(List<Surah> surahs) {
        StringBuilder allText = new StringBuilder();
        for (Surah surah : surahs) {
            for (Ayat ayah : surah.getAyats()) {
                allText.append(ayah.getTransliteration()).append(" ");
            }
        }
        return allText.toString();
    }
    
    /**
     * Mencari ayat yang mengandung kata tertentu
     */
    public static List<Ayat> findAyatsContaining(List<Surah> surahs, String keyword) {
        List<Ayat> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        
        for (Surah surah : surahs) {
            for (Ayat ayah : surah.getAyats()) {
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

