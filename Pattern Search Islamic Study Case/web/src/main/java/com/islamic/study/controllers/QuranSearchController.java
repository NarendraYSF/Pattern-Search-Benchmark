package com.islamic.study.controllers;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import com.islamic.study.services.QuranDataService;
import com.islamic.study.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * REST API Controller untuk Pencarian Al-Quran
 * 
 * Menyediakan endpoint untuk:
 * - Mendapatkan daftar surah
 * - Mencari berdasarkan teks
 * - Mencari berdasarkan tema
 * - Mencari berdasarkan kata kunci
 * - Mencari berdasarkan Juz/Halaman
 * - Mendapatkan statistik
 */
@RestController
@RequestMapping("/api/quran")
@CrossOrigin(origins = "*")
public class QuranSearchController {

    @Autowired
    private QuranDataService quranDataService;

    /**
     * GET /api/quran/surahs
     * Mendapatkan daftar semua surah
     */
    @GetMapping("/surahs")
    public ResponseEntity<List<SurahDTO>> getAllSurahs() {
        List<Surah> surahs = quranDataService.getAllSurahs();
        List<SurahDTO> dtos = surahs.stream()
            .map(this::convertToSurahDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /api/quran/surahs/{number}
     * Mendapatkan surah berdasarkan nomor
     */
    @GetMapping("/surahs/{number}")
    public ResponseEntity<SurahDetailDTO> getSurahByNumber(@PathVariable int number) {
        Surah surah = quranDataService.getSurahByNumber(number);
        if (surah == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(convertToSurahDetailDTO(surah));
    }

    /**
     * POST /api/quran/search
     * Pencarian teks menggunakan algoritma pattern matching
     */
    @PostMapping("/search")
    public ResponseEntity<SearchResponseDTO> searchText(@RequestBody SearchRequestDTO request) {
        List<SearchResultDTO> results = quranDataService.searchText(
            request.getQuery(),
            request.getAlgorithm(),
            request.getSearchIn()
        );
        
        SearchResponseDTO response = new SearchResponseDTO();
        response.setQuery(request.getQuery());
        response.setAlgorithm(request.getAlgorithm());
        response.setResultCount(results.size());
        response.setResults(results);
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/quran/search/juz/{juzNumber}
     * Mencari ayat berdasarkan nomor Juz
     */
    @GetMapping("/search/juz/{juzNumber}")
    public ResponseEntity<List<AyatDTO>> searchByJuz(@PathVariable int juzNumber) {
        List<Ayat> ayats = quranDataService.getAyatsByJuz(juzNumber);
        List<AyatDTO> dtos = ayats.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /api/quran/search/page/{pageNumber}
     * Mencari ayat berdasarkan halaman Mushaf
     */
    @GetMapping("/search/page/{pageNumber}")
    public ResponseEntity<List<AyatDTO>> searchByPage(@PathVariable int pageNumber) {
        List<Ayat> ayats = quranDataService.getAyatsByPage(pageNumber);
        List<AyatDTO> dtos = ayats.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /api/quran/search/theme/{theme}
     * Mencari ayat berdasarkan tema
     */
    @GetMapping("/search/theme/{theme}")
    public ResponseEntity<List<AyatDTO>> searchByTheme(@PathVariable String theme) {
        List<Ayat> ayats = quranDataService.getAyatsByTheme(theme);
        List<AyatDTO> dtos = ayats.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /api/quran/search/keyword/{keyword}
     * Mencari ayat berdasarkan kata kunci
     */
    @GetMapping("/search/keyword/{keyword}")
    public ResponseEntity<List<AyatDTO>> searchByKeyword(@PathVariable String keyword) {
        List<Ayat> ayats = quranDataService.getAyatsByKeyword(keyword);
        List<AyatDTO> dtos = ayats.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /api/quran/search/sajdah
     * Mendapatkan semua ayat sajdah
     */
    @GetMapping("/search/sajdah")
    public ResponseEntity<List<AyatDTO>> getSajdahVerses() {
        List<Ayat> ayats = quranDataService.getSajdahVerses();
        List<AyatDTO> dtos = ayats.stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /api/quran/statistics
     * Mendapatkan statistik keseluruhan
     */
    @GetMapping("/statistics")
    public ResponseEntity<StatisticsDTO> getStatistics() {
        StatisticsDTO stats = quranDataService.getStatistics();
        return ResponseEntity.ok(stats);
    }

    /**
     * GET /api/quran/themes
     * Mendapatkan daftar semua tema
     */
    @GetMapping("/themes")
    public ResponseEntity<ThemeAnalysisDTO> getThemes() {
        ThemeAnalysisDTO analysis = quranDataService.getThemeAnalysis();
        return ResponseEntity.ok(analysis);
    }

    // Converter methods
    private SurahDTO convertToSurahDTO(Surah surah) {
        SurahDTO dto = new SurahDTO();
        dto.setNumber(surah.getNumber());
        dto.setNameArabic(surah.getNameArabic());
        dto.setNameEnglish(surah.getNameEnglish());
        dto.setMeaning(surah.getMeaning());
        dto.setRevelationType(surah.getRevelationType());
        dto.setNumberOfAyats(surah.getNumberOfAyats());
        dto.setRevelationOrder(surah.getRevelationOrder());
        dto.setPrimaryTheme(surah.getPrimaryTheme());
        dto.setStartJuz(surah.getStartJuz());
        dto.setEndJuz(surah.getEndJuz());
        return dto;
    }

    private SurahDetailDTO convertToSurahDetailDTO(Surah surah) {
        SurahDetailDTO dto = new SurahDetailDTO();
        dto.setNumber(surah.getNumber());
        dto.setNameArabic(surah.getNameArabic());
        dto.setNameEnglish(surah.getNameEnglish());
        dto.setMeaning(surah.getMeaning());
        dto.setRevelationType(surah.getRevelationType());
        dto.setNumberOfAyats(surah.getNumberOfAyats());
        dto.setRevelationOrder(surah.getRevelationOrder());
        dto.setRevelationPlace(surah.getRevelationPlace());
        dto.setAlternateNames(surah.getAlternateNames());
        dto.setPrimaryTheme(surah.getPrimaryTheme());
        dto.setSubThemes(surah.getSubThemes());
        dto.setStartJuz(surah.getStartJuz());
        dto.setEndJuz(surah.getEndJuz());
        dto.setStartPage(surah.getStartPage());
        dto.setEndPage(surah.getEndPage());
        dto.setRukuCount(surah.getRukuCount());
        dto.setSajdahCount(surah.getSajdahCount());
        dto.setKeyMessage(surah.getKeyMessage());
        dto.setHistoricalBackground(surah.getHistoricalBackground());
        dto.setFamousAyats(surah.getFamousAyats());
        dto.setRelatedSurahs(surah.getRelatedSurahs());
        dto.setTotalWords(surah.getTotalWords());
        dto.setTotalLetters(surah.getTotalLetters());
        dto.setEstimatedReadingTime(surah.getEstimatedReadingTime());
        
        // Convert ayats
        List<AyatDTO> ayatDTOs = surah.getAyats().stream()
            .map(this::convertToAyatDTO)
            .collect(Collectors.toList());
        dto.setAyats(ayatDTOs);
        
        return dto;
    }

    private AyatDTO convertToAyatDTO(Ayat ayat) {
        AyatDTO dto = new AyatDTO();
        dto.setSurahNumber(ayat.getSurahNumber());
        dto.setAyatNumber(ayat.getAyatNumber());
        dto.setArabicText(ayat.getArabicText());
        dto.setTransliteration(ayat.getTransliteration());
        dto.setTranslation(ayat.getTranslation());
        dto.setReference(ayat.getReference());
        dto.setJuzNumber(ayat.getJuzNumber());
        dto.setPageNumber(ayat.getPageNumber());
        dto.setHizbNumber(ayat.getHizbNumber());
        dto.setManzilNumber(ayat.getManzilNumber());
        dto.setHasSajdah(ayat.hasSajdah());
        dto.setSajdahType(ayat.getSajdahType());
        dto.setThemes(ayat.getThemes());
        dto.setKeywords(ayat.getKeywords());
        dto.setHistoricalContext(ayat.getHistoricalContext());
        dto.setTafsirReference(ayat.getTafsirReference());
        dto.setWordCount(ayat.getWordCount());
        dto.setLetterCount(ayat.getLetterCount());
        dto.setReadingTime(ayat.getReadingTime());
        return dto;
    }
}
