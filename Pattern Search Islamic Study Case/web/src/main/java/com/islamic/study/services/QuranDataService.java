package com.islamic.study.services;

import com.islamic.study.models.Ayat;
import com.islamic.study.models.Surah;
import com.islamic.study.dto.*;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class untuk business logic pencarian Al-Quran
 */
@Service
public class QuranDataService {

    private List<Surah> surahs;

    @PostConstruct
    public void init() {
        // Load sample data
        surahs = QuranDataLoader.loadSampleQuranData();
        System.out.println("✅ Data Al-Quran berhasil dimuat: " + surahs.size() + " surah");
    }

    /**
     * Get all surahs
     */
    public List<Surah> getAllSurahs() {
        return surahs;
    }

    /**
     * Get surah by number
     */
    public Surah getSurahByNumber(int number) {
        return surahs.stream()
            .filter(s -> s.getNumber() == number)
            .findFirst()
            .orElse(null);
    }

    /**
     * Search text using pattern matching algorithm
     */
    public List<SearchResultDTO> searchText(String query, String algorithm, String searchIn) {
        List<SearchResultDTO> results = new ArrayList<>();
        
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                String textToSearch = getTextByType(ayat, searchIn);
                
                if (textToSearch != null && textToSearch.toLowerCase().contains(query.toLowerCase())) {
                    SearchResultDTO result = convertToSearchResult(ayat);
                    result.setPosition(textToSearch.toLowerCase().indexOf(query.toLowerCase()));
                    result.setMatchedText(query);
                    results.add(result);
                }
            }
        }
        
        return results;
    }

    /**
     * Get ayats by Juz number
     */
    public List<Ayat> getAyatsByJuz(int juzNumber) {
        List<Ayat> results = new ArrayList<>();
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getJuzNumber() == juzNumber) {
                    results.add(ayat);
                }
            }
        }
        return results;
    }

    /**
     * Get ayats by Page number
     */
    public List<Ayat> getAyatsByPage(int pageNumber) {
        List<Ayat> results = new ArrayList<>();
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getPageNumber() == pageNumber) {
                    results.add(ayat);
                }
            }
        }
        return results;
    }

    /**
     * Get ayats by theme
     */
    public List<Ayat> getAyatsByTheme(String theme) {
        List<Ayat> results = new ArrayList<>();
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getThemes().stream()
                    .anyMatch(t -> t.toLowerCase().contains(theme.toLowerCase()))) {
                    results.add(ayat);
                }
            }
        }
        return results;
    }

    /**
     * Get ayats by keyword
     */
    public List<Ayat> getAyatsByKeyword(String keyword) {
        List<Ayat> results = new ArrayList<>();
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.getKeywords().stream()
                    .anyMatch(k -> k.toLowerCase().contains(keyword.toLowerCase()))) {
                    results.add(ayat);
                }
            }
        }
        return results;
    }

    /**
     * Get all sajdah verses
     */
    public List<Ayat> getSajdahVerses() {
        List<Ayat> results = new ArrayList<>();
        for (Surah surah : surahs) {
            for (Ayat ayat : surah.getAyats()) {
                if (ayat.hasSajdah()) {
                    results.add(ayat);
                }
            }
        }
        return results;
    }

    /**
     * Get statistics
     */
    public StatisticsDTO getStatistics() {
        StatisticsDTO stats = new StatisticsDTO();
        
        int totalAyats = 0;
        int totalWords = 0;
        int totalLetters = 0;
        double totalReadingTime = 0;
        int makkiSurahs = 0;
        int madaniSurahs = 0;
        int sajdahCount = 0;
        
        for (Surah surah : surahs) {
            totalAyats += surah.getAyats().size();
            totalWords += surah.getTotalWords();
            totalLetters += surah.getTotalLetters();
            totalReadingTime += surah.getEstimatedReadingTime();
            sajdahCount += surah.getSajdahCount();
            
            if (surah.getRevelationType().equalsIgnoreCase("Makkiyah")) {
                makkiSurahs++;
            } else {
                madaniSurahs++;
            }
        }
        
        stats.setTotalSurahs(surahs.size());
        stats.setTotalAyats(totalAyats);
        stats.setTotalWords(totalWords);
        stats.setTotalLetters(totalLetters);
        stats.setEstimatedReadingTime(totalReadingTime);
        stats.setMakkiSurahs(makkiSurahs);
        stats.setMadaniSurahs(madaniSurahs);
        stats.setSajdahCount(sajdahCount);
        
        return stats;
    }

    /**
     * Get theme analysis
     */
    public ThemeAnalysisDTO getThemeAnalysis() {
        Map<String, Integer> themeCount = new HashMap<>();
        Map<String, Integer> keywordCount = new HashMap<>();
        
        for (Surah surah : surahs) {
            // Count surah themes
            if (surah.getPrimaryTheme() != null) {
                themeCount.put(surah.getPrimaryTheme(), 
                             themeCount.getOrDefault(surah.getPrimaryTheme(), 0) + 1);
            }
            
            for (String theme : surah.getSubThemes()) {
                themeCount.put(theme, themeCount.getOrDefault(theme, 0) + 1);
            }
            
            // Count ayat themes and keywords
            for (Ayat ayat : surah.getAyats()) {
                for (String theme : ayat.getThemes()) {
                    themeCount.put(theme, themeCount.getOrDefault(theme, 0) + 1);
                }
                
                for (String keyword : ayat.getKeywords()) {
                    keywordCount.put(keyword, keywordCount.getOrDefault(keyword, 0) + 1);
                }
            }
        }
        
        // Convert to sorted lists
        List<ThemeAnalysisDTO.ThemeCount> topThemes = themeCount.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(10)
            .map(e -> new ThemeAnalysisDTO.ThemeCount(e.getKey(), e.getValue()))
            .collect(Collectors.toList());
        
        List<ThemeAnalysisDTO.KeywordCount> topKeywords = keywordCount.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .limit(10)
            .map(e -> new ThemeAnalysisDTO.KeywordCount(e.getKey(), e.getValue()))
            .collect(Collectors.toList());
        
        ThemeAnalysisDTO analysis = new ThemeAnalysisDTO();
        analysis.setTopThemes(topThemes);
        analysis.setTopKeywords(topKeywords);
        
        return analysis;
    }

    // Helper methods
    private String getTextByType(Ayat ayat, String searchIn) {
        switch (searchIn.toLowerCase()) {
            case "transliteration":
                return ayat.getTransliteration();
            case "translation":
                return ayat.getTranslation();
            case "arabic":
                return ayat.getArabicText();
            default:
                return ayat.getTransliteration();
        }
    }

    private SearchResultDTO convertToSearchResult(Ayat ayat) {
        SearchResultDTO dto = new SearchResultDTO();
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
