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
        
        // Al-Kahf ayat pilihan (Surah 18)
        Surah alKahf = new Surah(18, "الكهف", "Al-Kahf", "The Cave", "Makkiyah", 110);
        alKahf.addAyah(new Ayah(18, 1,
            "الْحَمْدُ لِلَّهِ الَّذِي أَنزَلَ عَلَىٰ عَبْدِهِ الْكِتَابَ",
            "Alhamdu lillahil ladhi anzala 'ala 'abdihil kitab",
            "Segala puji bagi Allah yang telah menurunkan Kitab (Al-Qur'an) kepada hamba-Nya"));
        alKahf.addAyah(new Ayah(18, 10,
            "إِذْ أَوَى الْفِتْيَةُ إِلَى الْكَهْفِ فَقَالُوا رَبَّنَا آتِنَا مِن لَّدُنكَ رَحْمَةً",
            "Idh awal fityatu ilal kahfi faqalu rabbana atina mil ladunka rahmah",
            "(Yaitu) ketika para pemuda itu mencari perlindungan ke dalam gua, lalu mereka berdoa, 'Ya Tuhan kami, berilah kami rahmat dari sisi-Mu'"));
        alKahf.addAyah(new Ayah(18, 29,
            "وَقُلِ الْحَقُّ مِن رَّبِّكُمْ ۖ فَمَن شَاءَ فَلْيُؤْمِن وَمَن شَاءَ فَلْيَكْفُرْ",
            "Waqulil haqqu mir rabbikum faman sha'a falyu'min waman sha'a falyakfur",
            "Dan katakanlah: 'Kebenaran itu dari Tuhanmu, maka barangsiapa menghendaki (beriman) hendaklah dia beriman, dan barangsiapa menghendaki (kafir) biarlah dia kafir'"));
        alKahf.addAyah(new Ayah(18, 46,
            "الْمَالُ وَالْبَنُونَ زِينَةُ الْحَيَاةِ الدُّنْيَا ۖ وَالْبَاقِيَاتُ الصَّالِحَاتُ خَيْرٌ عِندَ رَبِّكَ",
            "Almalu walbanuna zinatul hayatid dunya walbaaqiyatus saalihatu khairun 'inda rabbika",
            "Harta dan anak-anak adalah perhiasan kehidupan dunia tetapi amalan-amalan yang kekal lagi saleh adalah lebih baik pahalanya di sisi Tuhanmu"));
        surahs.add(alKahf);
        
        // Yasin (Surah 36)
        Surah yasin = new Surah(36, "يس", "Yasin", "Yasin", "Makkiyah", 83);
        yasin.addAyah(new Ayah(36, 1,
            "يس",
            "Ya Sin",
            "Ya Sin"));
        yasin.addAyah(new Ayah(36, 2,
            "وَالْقُرْآنِ الْحَكِيمِ",
            "Wal qur'anil hakim",
            "Demi Al-Qur'an yang penuh hikmah"));
        yasin.addAyah(new Ayah(36, 3,
            "إِنَّكَ لَمِنَ الْمُرْسَلِينَ",
            "Innaka laminal mursalin",
            "Sungguh, engkau (Muhammad) benar-benar salah seorang rasul"));
        yasin.addAyah(new Ayah(36, 9,
            "وَجَعَلْنَا مِن بَيْنِ أَيْدِيهِمْ سَدًّا وَمِنْ خَلْفِهِمْ سَدًّا فَأَغْشَيْنَاهُمْ فَهُمْ لَا يُبْصِرُونَ",
            "Waja'alna mim baini aidihim saddan wamin khalfihim saddan fa aghshainahum fahum la yubsirun",
            "Dan Kami jadikan di hadapan mereka dinding dan di belakang mereka dinding (pula), dan Kami tutup (pandangan) mereka sehingga mereka tidak dapat melihat"));
        yasin.addAyah(new Ayah(36, 82,
            "إِنَّمَا أَمْرُهُ إِذَا أَرَادَ شَيْئًا أَن يَقُولَ لَهُ كُن فَيَكُونُ",
            "Innama amruhu idha arada shai'an an yaqula lahu kun fayakun",
            "Sungguh, urusan-Nya apabila Dia menghendaki sesuatu Dia hanya berkata kepadanya, 'Jadilah!' Maka jadilah sesuatu itu"));
        surahs.add(yasin);
        
        // Al-Mulk (Surah 67)
        Surah alMulk = new Surah(67, "الملك", "Al-Mulk", "The Sovereignty", "Makkiyah", 30);
        alMulk.addAyah(new Ayah(67, 1,
            "تَبَارَكَ الَّذِي بِيَدِهِ الْمُلْكُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ",
            "Tabarakal ladhi biyadihil mulku wahuwa 'ala kulli shai'in qadir",
            "Mahasuci Allah yang di tangan-Nya segala kekuasaan, dan Dia Mahakuasa atas segala sesuatu"));
        alMulk.addAyah(new Ayah(67, 2,
            "الَّذِي خَلَقَ الْمَوْتَ وَالْحَيَاةَ لِيَبْلُوَكُمْ أَيُّكُمْ أَحْسَنُ عَمَلًا",
            "Alladhi khalaqal mauta wal hayata liyabluwakum ayyukum ahsanu 'amala",
            "Yang menciptakan mati dan hidup, untuk menguji kamu, siapa di antara kamu yang lebih baik amalnya"));
        alMulk.addAyah(new Ayah(67, 15,
            "هُوَ الَّذِي جَعَلَ لَكُمُ الْأَرْضَ ذَلُولًا فَامْشُوا فِي مَنَاكِبِهَا وَكُلُوا مِن رِّزْقِهِ",
            "Huwal ladhi ja'ala lakumul arda dhalulam famsu fi manakibiha wa kulu mir rizqih",
            "Dialah yang menjadikan bumi untuk kamu yang mudah dijelajahi, maka jelajahilah di segala penjurunya dan makanlah sebagian dari rezeki-Nya"));
        surahs.add(alMulk);
        
        // Al-Waqiah (Surah 56)
        Surah alWaqiah = new Surah(56, "الواقعة", "Al-Waqiah", "The Inevitable", "Makkiyah", 96);
        alWaqiah.addAyah(new Ayah(56, 1,
            "إِذَا وَقَعَتِ الْوَاقِعَةُ",
            "Idha waqa'atil waqi'ah",
            "Apabila terjadi hari Kiamat"));
        alWaqiah.addAyah(new Ayah(56, 2,
            "لَيْسَ لِوَقْعَتِهَا كَاذِبَةٌ",
            "Laisa liwaq'atiha kadhibah",
            "Tidak ada yang dapat mendustakan kejadiannya (hari Kiamat)"));
        alWaqiah.addAyah(new Ayah(56, 75,
            "فَلَا أُقْسِمُ بِمَوَاقِعِ النُّجُومِ",
            "Fala uqsimu bimawaqi'in nujum",
            "Aku bersumpah demi tempat beredarnya bintang-bintang"));
        alWaqiah.addAyah(new Ayah(56, 76,
            "وَإِنَّهُ لَقَسَمٌ لَّوْ تَعْلَمُونَ عَظِيمٌ",
            "Wa innahu laqasamun lau ta'lamuna 'adhim",
            "Dan sungguh, sumpah itu sangat besar, seandainya kamu mengetahui"));
        surahs.add(alWaqiah);
        
        // Al-Hashr (Surah 59)
        Surah alHashr = new Surah(59, "الحشر", "Al-Hashr", "The Exile", "Madaniyah", 24);
        alHashr.addAyah(new Ayah(59, 22,
            "هُوَ اللَّهُ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ عَالِمُ الْغَيْبِ وَالشَّهَادَةِ هُوَ الرَّحْمَٰنُ الرَّحِيمُ",
            "Huwal lahul ladhi la ilaha illa hu 'alimul ghaibi wash shahadah huwar rahmanur rahim",
            "Dialah Allah, tidak ada tuhan selain Dia, Yang mengetahui yang gaib dan yang nyata, Dia Yang Maha Pengasih, Maha Penyayang"));
        alHashr.addAyah(new Ayah(59, 23,
            "هُوَ اللَّهُ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ الْمَلِكُ الْقُدُّوسُ السَّلَامُ",
            "Huwal lahul ladhi la ilaha illa hul malikul quddusus salam",
            "Dialah Allah, tidak ada tuhan selain Dia, Raja, Yang Mahasuci, Yang Mahasejahtera"));
        alHashr.addAyah(new Ayah(59, 24,
            "هُوَ اللَّهُ الْخَالِقُ الْبَارِئُ الْمُصَوِّرُ ۖ لَهُ الْأَسْمَاءُ الْحُسْنَىٰ",
            "Huwal lahul khaliqul bari'ul musawwir lahul asma'ul husna",
            "Dialah Allah, Pencipta, Yang Mengadakan, Yang Membentuk Rupa, Dia memiliki nama-nama yang indah (Asma'ul Husna)"));
        surahs.add(alHashr);
        
        // Al-Jumuah (Surah 62)
        Surah alJumuah = new Surah(62, "الجمعة", "Al-Jumuah", "The Friday", "Madaniyah", 11);
        alJumuah.addAyah(new Ayah(62, 1,
            "يُسَبِّحُ لِلَّهِ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ",
            "Yusabbihu lillahi ma fis samawati wa ma fil ard",
            "Bertasbih kepada Allah apa yang ada di langit dan apa yang ada di bumi"));
        alJumuah.addAyah(new Ayah(62, 9,
            "يَا أَيُّهَا الَّذِينَ آمَنُوا إِذَا نُودِيَ لِلصَّلَاةِ مِن يَوْمِ الْجُمُعَةِ فَاسْعَوْا إِلَىٰ ذِكْرِ اللَّهِ",
            "Ya ayyuhal ladhina amanu idha nudiya lis salati min yaumil jumu'ati fas'au ila dhikril lah",
            "Wahai orang-orang yang beriman! Apabila telah diseru untuk melaksanakan salat pada hari Jumat, maka segeralah kamu mengingat Allah"));
        alJumuah.addAyah(new Ayah(62, 10,
            "فَإِذَا قُضِيَتِ الصَّلَاةُ فَانتَشِرُوا فِي الْأَرْضِ وَابْتَغُوا مِن فَضْلِ اللَّهِ",
            "Fa idha qudiyatis salatu fantashiru fil ardi wabtaghu min fadlil lah",
            "Apabila salat telah dilaksanakan, maka bertebaranlah kamu di bumi dan carilah karunia Allah"));
        surahs.add(alJumuah);
        
        // At-Taghabun (Surah 64)
        Surah atTaghabun = new Surah(64, "التغابن", "At-Taghabun", "The Mutual Disillusion", "Madaniyah", 18);
        atTaghabun.addAyah(new Ayah(64, 1,
            "يُسَبِّحُ لِلَّهِ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ",
            "Yusabbihu lillahi ma fis samawati wa ma fil ard",
            "Apa yang ada di langit dan di bumi bertasbih kepada Allah"));
        atTaghabun.addAyah(new Ayah(64, 11,
            "مَا أَصَابَ مِن مُّصِيبَةٍ إِلَّا بِإِذْنِ اللَّهِ ۗ وَمَن يُؤْمِن بِاللَّهِ يَهْدِ قَلْبَهُ",
            "Ma asaba mim musibatin illa bi idhnillah wa man yu'min billahi yahdi qalbah",
            "Tidak ada suatu musibah yang menimpa (seseorang) kecuali dengan izin Allah; dan barangsiapa beriman kepada Allah, niscaya Dia akan memberi petunjuk kepada hatinya"));
        atTaghabun.addAyah(new Ayah(64, 13,
            "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ ۚ وَعَلَى اللَّهِ فَلْيَتَوَكَّلِ الْمُؤْمِنُونَ",
            "Allahu la ilaha illa hu wa 'alallahi falyatawakkalil mu'minun",
            "Allah, tidak ada tuhan selain Dia. Dan kepada Allah hendaknya orang-orang mukmin bertawakal"));
        surahs.add(atTaghabun);
        
        // Al-Insan (Surah 76)
        Surah alInsan = new Surah(76, "الإنسان", "Al-Insan", "The Man", "Madaniyah", 31);
        alInsan.addAyah(new Ayah(76, 1,
            "هَلْ أَتَىٰ عَلَى الْإِنسَانِ حِينٌ مِّنَ الدَّهْرِ لَمْ يَكُن شَيْئًا مَّذْكُورًا",
            "Hal ata 'alal insani hinun minad dahri lam yakun shai'am madhkura",
            "Bukankah pernah datang kepada manusia satu waktu dari masa, yang ketika itu belum merupakan sesuatu yang dapat disebut?"));
        alInsan.addAyah(new Ayah(76, 2,
            "إِنَّا خَلَقْنَا الْإِنسَانَ مِن نُّطْفَةٍ أَمْشَاجٍ نَّبْتَلِيهِ فَجَعَلْنَاهُ سَمِيعًا بَصِيرًا",
            "Inna khalaqnal insana min nutfatin amshajin nabtalihi faja'alnahu sami'am basira",
            "Sungguh, Kami telah menciptakan manusia dari setetes mani yang bercampur yang Kami hendak mengujinya (dengan perintah dan larangan), karena itu Kami jadikan dia mendengar dan melihat"));
        alInsan.addAyah(new Ayah(76, 3,
            "إِنَّا هَدَيْنَاهُ السَّبِيلَ إِمَّا شَاكِرًا وَإِمَّا كَفُورًا",
            "Inna hadainahus sabila imma shakiraw wa imma kafura",
            "Sungguh, Kami telah menunjukkan kepadanya jalan yang lurus; ada yang bersyukur dan ada pula yang kufur"));
        surahs.add(alInsan);
        
        // Al-Adiyat (Surah 100)
        Surah alAdiyat = new Surah(100, "العاديات", "Al-Adiyat", "The Courser", "Makkiyah", 11);
        alAdiyat.addAyah(new Ayah(100, 1,
            "وَالْعَادِيَاتِ ضَبْحًا",
            "Wal 'adiyati dabha",
            "Demi kuda perang yang berlari kencang terengah-engah"));
        alAdiyat.addAyah(new Ayah(100, 2,
            "فَالْمُورِيَاتِ قَدْحًا",
            "Fal muriyati qadha",
            "Dan kuda yang memercikkan bunga api (dengan pukulan kuku kakinya)"));
        alAdiyat.addAyah(new Ayah(100, 6,
            "إِنَّ الْإِنسَانَ لِرَبِّهِ لَكَنُودٌ",
            "Innal insana lirabbihi lakanud",
            "Sungguh, manusia itu sangat ingkar (tidak bersyukur) kepada Tuhannya"));
        surahs.add(alAdiyat);
        
        // Al-Zalzalah (Surah 99)
        Surah alZalzalah = new Surah(99, "الزلزلة", "Al-Zalzalah", "The Earthquake", "Madaniyah", 8);
        alZalzalah.addAyah(new Ayah(99, 1,
            "إِذَا زُلْزِلَتِ الْأَرْضُ زِلْزَالَهَا",
            "Idha zulzilatil ardu zilzalaha",
            "Apabila bumi diguncangkan dengan guncangan yang dahsyat"));
        alZalzalah.addAyah(new Ayah(99, 2,
            "وَأَخْرَجَتِ الْأَرْضُ أَثْقَالَهَا",
            "Wa akhrajatil ardu athqalaha",
            "Dan bumi mengeluarkan beban-beban berat (yang dikandung)nya"));
        alZalzalah.addAyah(new Ayah(99, 7,
            "فَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ خَيْرًا يَرَهُ",
            "Faman ya'mal mithqala dharratin khairan yarah",
            "Maka barangsiapa mengerjakan kebaikan seberat zarrah, niscaya dia akan melihat (balasan)nya"));
        alZalzalah.addAyah(new Ayah(99, 8,
            "وَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ شَرًّا يَرَهُ",
            "Wa man ya'mal mithqala dharratin sharran yarah",
            "Dan barangsiapa mengerjakan kejahatan seberat zarrah, niscaya dia akan melihat (balasan)nya pula"));
        surahs.add(alZalzalah);
        
        // An-Nas (Surah 114)
        Surah anNas = new Surah(114, "الناس", "An-Nas", "Mankind", "Makkiyah", 6);
        anNas.addAyah(new Ayah(114, 1,
            "قُلْ أَعُوذُ بِرَبِّ النَّاسِ",
            "Qul a'udhu birabbin nas",
            "Katakanlah, 'Aku berlindung kepada Tuhan (yang memelihara dan menguasai) manusia'"));
        anNas.addAyah(new Ayah(114, 2,
            "مَلِكِ النَّاسِ",
            "Malikin nas",
            "Raja manusia"));
        anNas.addAyah(new Ayah(114, 3,
            "إِلَٰهِ النَّاسِ",
            "Ilahin nas",
            "Sembahan manusia"));
        anNas.addAyah(new Ayah(114, 4,
            "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ",
            "Min sharril waswasil khannas",
            "Dari kejahatan (bisikan) syaitan yang biasa bersembunyi"));
        anNas.addAyah(new Ayah(114, 5,
            "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ",
            "Alladhi yuwaswisu fi sudurin nas",
            "Yang membisikkan (kejahatan) ke dalam dada manusia"));
        anNas.addAyah(new Ayah(114, 6,
            "مِنَ الْجِنَّةِ وَالنَّاسِ",
            "Minal jinnati wannas",
            "Dari (golongan) jin dan manusia"));
        surahs.add(anNas);
        
        // Al-Falaq (Surah 113)
        Surah alFalaq = new Surah(113, "الفلق", "Al-Falaq", "The Daybreak", "Makkiyah", 5);
        alFalaq.addAyah(new Ayah(113, 1,
            "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ",
            "Qul a'udhu birabbil falaq",
            "Katakanlah, 'Aku berlindung kepada Tuhan yang menguasai subuh'"));
        alFalaq.addAyah(new Ayah(113, 2,
            "مِن شَرِّ مَا خَلَقَ",
            "Min sharri ma khalaq",
            "Dari kejahatan makhluk-Nya"));
        alFalaq.addAyah(new Ayah(113, 3,
            "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ",
            "Wa min sharri ghasiqin idha waqab",
            "Dan dari kejahatan malam apabila telah gelap gulita"));
        alFalaq.addAyah(new Ayah(113, 4,
            "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ",
            "Wa min sharrin naffathati fil 'uqad",
            "Dan dari kejahatan (perempuan-perempuan) tukang sihir yang meniup pada buhul-buhul (talinya)"));
        alFalaq.addAyah(new Ayah(113, 5,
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

