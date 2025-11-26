package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import models.Ayah;
import models.Surah;
import services.QuranSearchService;
import services.QuranSearchService.SearchResult;
import services.QuranSearchService.ThemeSearchResult;
import utils.QuranDataLoader;

import java.util.List;
import java.util.Map;

/**
 * JavaFX GUI Application for Quran Pattern Search
 * Modern interface for searching and analyzing Quranic text
 */
public class QuranSearchGUI extends Application {
    
    private QuranSearchService searchService;
    private List<Surah> quranData;
    
    // UI Components
    private TextField searchField;
    private ComboBox<String> algorithmComboBox;
    private TextArea resultsArea;
    private Label statusLabel;
    private Label statsLabel;
    private TabPane mainTabPane;
    
    @Override
    public void start(Stage primaryStage) {
        // Load Quran data
        loadQuranData();
        
        // Setup main window
        primaryStage.setTitle("📖 Al-Quran Pattern Search - Islamic Study Tool");
        
        // Create main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.getStyleClass().add("main-layout");
        
        // Header
        VBox header = createHeader();
        mainLayout.setTop(header);
        
        // Main content with tabs
        mainTabPane = createMainTabPane();
        mainLayout.setCenter(mainTabPane);
        
        // Footer with status
        HBox footer = createFooter();
        mainLayout.setBottom(footer);
        
        // Create scene with CSS
        Scene scene = new Scene(mainLayout, 1200, 800);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void loadQuranData() {
        quranData = QuranDataLoader.loadSampleQuranData();
        searchService = new QuranSearchService(quranData);
    }
    
    private VBox createHeader() {
        VBox header = new VBox(10);
        header.getStyleClass().add("header");
        header.setPadding(new Insets(20));
        header.setAlignment(Pos.CENTER);
        
        Label titleLabel = new Label("📖 AL-QURAN PATTERN SEARCH");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.getStyleClass().add("title-label");
        
        Label subtitleLabel = new Label("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ");
        subtitleLabel.setFont(Font.font("Traditional Arabic", FontWeight.NORMAL, 20));
        subtitleLabel.getStyleClass().add("subtitle-label");
        
        Label descLabel = new Label("Islamic Study Case - Advanced Pattern Matching Algorithms");
        descLabel.getStyleClass().add("desc-label");
        
        header.getChildren().addAll(titleLabel, subtitleLabel, descLabel);
        return header;
    }
    
    private TabPane createMainTabPane() {
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        // Tab 1: Single Search
        Tab searchTab = new Tab("🔍 Search");
        searchTab.setContent(createSearchPanel());
        
        // Tab 2: Algorithm Comparison
        Tab compareTab = new Tab("⚡ Algorithm Comparison");
        compareTab.setContent(createComparisonPanel());
        
        // Tab 3: Theme Search
        Tab themeTab = new Tab("🎯 Theme Search");
        themeTab.setContent(createThemeSearchPanel());
        
        // Tab 4: Word Frequency
        Tab freqTab = new Tab("📊 Word Frequency");
        freqTab.setContent(createFrequencyPanel());
        
        // Tab 5: Browse Surahs
        Tab browseTab = new Tab("📚 Browse Surahs");
        browseTab.setContent(createBrowsePanel());
        
        tabPane.getTabs().addAll(searchTab, compareTab, themeTab, freqTab, browseTab);
        return tabPane;
    }
    
    private VBox createSearchPanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.getStyleClass().add("content-panel");
        
        // Search controls
        HBox searchControls = new HBox(10);
        searchControls.setAlignment(Pos.CENTER_LEFT);
        
        Label searchLabel = new Label("Search Keyword:");
        searchLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        searchField = new TextField();
        searchField.setPromptText("Enter Arabic/English keyword (e.g., Allah, Rahman, sabar)");
        searchField.setPrefWidth(400);
        
        Label algoLabel = new Label("Algorithm:");
        algoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        algorithmComboBox = new ComboBox<>();
        algorithmComboBox.getItems().addAll("KMP", "Rabin-Karp", "Boyer-Moore");
        algorithmComboBox.setValue("KMP");
        algorithmComboBox.setPrefWidth(150);
        
        Button searchButton = new Button("Search");
        searchButton.getStyleClass().add("primary-button");
        searchButton.setOnAction(e -> performSearch());
        
        Button clearButton = new Button("Clear");
        clearButton.setOnAction(e -> clearResults());
        
        searchControls.getChildren().addAll(
            searchLabel, searchField, algoLabel, algorithmComboBox, searchButton, clearButton
        );
        
        // Results area
        Label resultsLabel = new Label("Search Results:");
        resultsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        resultsArea = new TextArea();
        resultsArea.setEditable(false);
        resultsArea.setWrapText(true);
        resultsArea.setPrefHeight(500);
        resultsArea.getStyleClass().add("results-area");
        
        panel.getChildren().addAll(searchControls, resultsLabel, resultsArea);
        return panel;
    }
    
    private VBox createComparisonPanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.getStyleClass().add("content-panel");
        
        // Comparison controls
        HBox controls = new HBox(10);
        controls.setAlignment(Pos.CENTER_LEFT);
        
        Label label = new Label("Compare Algorithms for Keyword:");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        TextField compSearchField = new TextField();
        compSearchField.setPromptText("Enter keyword to compare all algorithms");
        compSearchField.setPrefWidth(400);
        
        Button compareButton = new Button("Compare All Algorithms");
        compareButton.getStyleClass().add("primary-button");
        
        controls.getChildren().addAll(label, compSearchField, compareButton);
        
        // Results area
        TextArea compResultsArea = new TextArea();
        compResultsArea.setEditable(false);
        compResultsArea.setWrapText(true);
        compResultsArea.setPrefHeight(600);
        compResultsArea.getStyleClass().add("results-area");
        
        compareButton.setOnAction(e -> {
            String keyword = compSearchField.getText().trim();
            if (keyword.isEmpty()) {
                showAlert("Error", "Please enter a keyword to search");
                return;
            }
            
            List<SearchResult> results = searchService.compareAlgorithms(keyword);
            StringBuilder output = new StringBuilder();
            output.append("═══════════════════════════════════════════════════════════\n");
            output.append("       ALGORITHM COMPARISON RESULTS\n");
            output.append("═══════════════════════════════════════════════════════════\n\n");
            output.append("Search Keyword: \"").append(keyword).append("\"\n\n");
            
            SearchResult fastest = results.get(0);
            for (SearchResult result : results) {
                output.append("───────────────────────────────────────────────────────────\n");
                output.append(String.format("🔹 ALGORITHM: %s\n", result.algorithmName));
                output.append(String.format("   Matches Found: %d\n", result.totalOccurrences));
                output.append(String.format("   Execution Time: %.4f ms\n", result.executionTimeMs));
                output.append(String.format("   Unique Ayahs: %d\n\n", result.matchedAyahs.size()));
                
                if (result.executionTimeMs < fastest.executionTimeMs) {
                    fastest = result;
                }
            }
            
            output.append("\n═══════════════════════════════════════════════════════════\n");
            output.append("🏆 PERFORMANCE ANALYSIS\n");
            output.append("═══════════════════════════════════════════════════════════\n");
            output.append(String.format("✨ Fastest Algorithm: %s (%.4f ms)\n\n", 
                fastest.algorithmName, fastest.executionTimeMs));
            
            output.append("📌 Algorithm Characteristics:\n");
            output.append("   • KMP: Best for single pattern, O(n+m) complexity\n");
            output.append("   • Rabin-Karp: Efficient for multiple patterns\n");
            output.append("   • Boyer-Moore: Fast for long patterns, skips characters\n");
            
            compResultsArea.setText(output.toString());
        });
        
        panel.getChildren().addAll(controls, compResultsArea);
        return panel;
    }
    
    private VBox createThemeSearchPanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.getStyleClass().add("content-panel");
        
        // Theme selection
        HBox controls = new HBox(10);
        controls.setAlignment(Pos.CENTER_LEFT);
        
        Label label = new Label("Select Theme:");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        ComboBox<String> themeComboBox = new ComboBox<>();
        themeComboBox.getItems().addAll(
            "Patience (Sabr)",
            "Faith (Iman)",
            "Prayer (Salat)",
            "Mercy (Rahmah)",
            "Wisdom (Hikmah)"
        );
        themeComboBox.setValue("Patience (Sabr)");
        themeComboBox.setPrefWidth(200);
        
        Button searchButton = new Button("Search Theme");
        searchButton.getStyleClass().add("primary-button");
        
        controls.getChildren().addAll(label, themeComboBox, searchButton);
        
        // Results area
        TextArea themeResultsArea = new TextArea();
        themeResultsArea.setEditable(false);
        themeResultsArea.setWrapText(true);
        themeResultsArea.setPrefHeight(600);
        themeResultsArea.getStyleClass().add("results-area");
        
        searchButton.setOnAction(e -> {
            String theme = themeComboBox.getValue();
            String[] keywords = getKeywordsForTheme(theme);
            
            ThemeSearchResult result = searchService.searchTheme(theme, keywords);
            StringBuilder output = new StringBuilder();
            output.append("═══════════════════════════════════════════════════════════\n");
            output.append(String.format("        THEME SEARCH: %s\n", theme.toUpperCase()));
            output.append("═══════════════════════════════════════════════════════════\n\n");
            
            output.append("Keywords searched: ");
            for (int i = 0; i < keywords.length; i++) {
                output.append(keywords[i]);
                if (i < keywords.length - 1) output.append(", ");
            }
            output.append("\n\n");
            
            // Calculate total matches from all keywords
            int totalMatches = 0;
            for (List<Ayah> ayahList : result.keywordResults.values()) {
                totalMatches += ayahList.size();
            }
            
            output.append(String.format("📊 Total matches: %d\n", totalMatches));
            output.append(String.format("📖 Ayahs found: %d\n\n", result.allMatchedAyahs.size()));
            
            output.append("═══════════════════════════════════════════════════════════\n");
            output.append("                    AYAHS FOUND\n");
            output.append("═══════════════════════════════════════════════════════════\n\n");
            
            for (Ayah ayah : result.allMatchedAyahs) {
                output.append("───────────────────────────────────────────────────────────\n");
                output.append(String.format("QS %d:%d\n", ayah.getSurahNumber(), ayah.getAyahNumber()));
                output.append(ayah.getArabicText()).append("\n");
                output.append(ayah.getTransliteration()).append("\n");
                output.append("Translation: ").append(ayah.getTranslation()).append("\n\n");
            }
            
            themeResultsArea.setText(output.toString());
        });
        
        panel.getChildren().addAll(controls, themeResultsArea);
        return panel;
    }
    
    private VBox createFrequencyPanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.getStyleClass().add("content-panel");
        
        Label label = new Label("Word Frequency Analysis");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        Button analyzeButton = new Button("Analyze Common Islamic Words");
        analyzeButton.getStyleClass().add("primary-button");
        
        TextArea freqResultsArea = new TextArea();
        freqResultsArea.setEditable(false);
        freqResultsArea.setWrapText(true);
        freqResultsArea.setPrefHeight(600);
        freqResultsArea.getStyleClass().add("results-area");
        
        analyzeButton.setOnAction(e -> {
            String[] words = {"Allah", "Rahman", "Rahim", "sabar", "iman", "salat", "hikmah", "rahmat", "qayyum"};
            Map<String, Integer> frequency = searchService.getWordFrequency(words);
            
            StringBuilder output = new StringBuilder();
            output.append("═══════════════════════════════════════════════════════════\n");
            output.append("        WORD FREQUENCY ANALYSIS\n");
            output.append("═══════════════════════════════════════════════════════════\n\n");
            
            output.append("╔════════════════════════╦═══════════════╗\n");
            output.append("║ Word                   ║ Frequency     ║\n");
            output.append("╠════════════════════════╬═══════════════╣\n");
            
            for (String word : words) {
                output.append(String.format("║ %-22s ║ %13d ║\n", word, frequency.get(word)));
            }
            
            output.append("╚════════════════════════╩═══════════════╝\n\n");
            
            output.append("💡 INSIGHTS:\n");
            output.append("───────────────────────────────────────────────────────────\n");
            output.append("• Higher frequency indicates more emphasis in the dataset\n");
            output.append("• 'Allah' appears as the central concept\n");
            output.append("• 'Rahman' and 'Rahim' emphasize divine mercy\n");
            output.append("• Spiritual concepts like patience, faith are recurring themes\n");
            
            freqResultsArea.setText(output.toString());
        });
        
        panel.getChildren().addAll(label, analyzeButton, freqResultsArea);
        return panel;
    }
    
    private VBox createBrowsePanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.getStyleClass().add("content-panel");
        
        Label label = new Label("Browse Loaded Surahs");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        // Surah list
        ListView<String> surahListView = new ListView<>();
        for (Surah surah : quranData) {
            surahListView.getItems().add(String.format("%d. %s (%s) - %s", 
                surah.getNumber(), surah.getNameArabic(), surah.getNameEnglish(), surah.getMeaning()));
        }
        surahListView.setPrefHeight(200);
        
        // Ayah display
        TextArea ayahDisplayArea = new TextArea();
        ayahDisplayArea.setEditable(false);
        ayahDisplayArea.setWrapText(true);
        ayahDisplayArea.setPrefHeight(400);
        ayahDisplayArea.getStyleClass().add("results-area");
        
        surahListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                int index = surahListView.getSelectionModel().getSelectedIndex();
                Surah surah = quranData.get(index);
                
                StringBuilder output = new StringBuilder();
                output.append("═══════════════════════════════════════════════════════════\n");
                output.append(String.format("        %s (%s)\n", surah.getNameArabic(), surah.getNameEnglish()));
                output.append(String.format("        %s - %s\n", surah.getMeaning(), surah.getRevelationType()));
                output.append(String.format("        Total Ayahs: %d (Loaded: %d)\n", 
                    surah.getNumberOfAyahs(), surah.getAyahs().size()));
                output.append("═══════════════════════════════════════════════════════════\n\n");
                
                for (Ayah ayah : surah.getAyahs()) {
                    output.append("───────────────────────────────────────────────────────────\n");
                    output.append(String.format("Ayah %d:\n", ayah.getAyahNumber()));
                    output.append(ayah.getArabicText()).append("\n");
                    output.append(ayah.getTransliteration()).append("\n");
                    output.append("Translation: ").append(ayah.getTranslation()).append("\n\n");
                }
                
                ayahDisplayArea.setText(output.toString());
            }
        });
        
        panel.getChildren().addAll(label, surahListView, ayahDisplayArea);
        return panel;
    }
    
    private HBox createFooter() {
        HBox footer = new HBox(20);
        footer.getStyleClass().add("footer");
        footer.setPadding(new Insets(10, 20, 10, 20));
        footer.setAlignment(Pos.CENTER_LEFT);
        
        statusLabel = new Label("Ready");
        statusLabel.getStyleClass().add("status-label");
        
        statsLabel = new Label(String.format("Loaded: %d Surahs | Total Ayahs in Dataset: %d", 
            quranData.size(), getTotalAyahs()));
        statsLabel.getStyleClass().add("stats-label");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label copyrightLabel = new Label("© 2024 Islamic Study Case - Pattern Search Benchmark");
        copyrightLabel.getStyleClass().add("copyright-label");
        
        footer.getChildren().addAll(statusLabel, spacer, statsLabel, copyrightLabel);
        return footer;
    }
    
    private void performSearch() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            showAlert("Error", "Please enter a keyword to search");
            return;
        }
        
        String algorithm = algorithmComboBox.getValue();
        statusLabel.setText("Searching...");
        
        SearchResult result;
        switch (algorithm) {
            case "Rabin-Karp":
                result = searchService.searchWithRabinKarp(keyword);
                break;
            case "Boyer-Moore":
                result = searchService.searchWithBoyerMoore(keyword);
                break;
            default:
                result = searchService.searchWithKMP(keyword);
                break;
        }
        
        displaySearchResult(result, keyword);
        statusLabel.setText("Search completed");
    }
    
    private void displaySearchResult(SearchResult result, String keyword) {
        StringBuilder output = new StringBuilder();
        output.append("═══════════════════════════════════════════════════════════\n");
        output.append("                    SEARCH RESULTS\n");
        output.append("═══════════════════════════════════════════════════════════\n\n");
        
        output.append(String.format("🔍 Algorithm: %s\n", result.algorithmName));
        output.append(String.format("📝 Keyword: \"%s\"\n", keyword));
        output.append(String.format("✅ Total Matches: %d\n", result.totalOccurrences));
        output.append(String.format("📖 Unique Ayahs: %d\n", result.matchedAyahs.size()));
        output.append(String.format("⏱️  Execution Time: %.4f ms\n\n", result.executionTimeMs));
        
        if (result.matchedAyahs.isEmpty()) {
            output.append("No matches found.\n");
        } else {
            output.append("═══════════════════════════════════════════════════════════\n");
            output.append("                    MATCHED AYAHS\n");
            output.append("═══════════════════════════════════════════════════════════\n\n");
            
            for (Ayah ayah : result.matchedAyahs) {
                output.append("───────────────────────────────────────────────────────────\n");
                output.append(String.format("QS %d:%d\n", ayah.getSurahNumber(), ayah.getAyahNumber()));
                output.append(ayah.getArabicText()).append("\n");
                output.append(ayah.getTransliteration()).append("\n");
                output.append("Translation: ").append(ayah.getTranslation()).append("\n\n");
            }
        }
        
        resultsArea.setText(output.toString());
    }
    
    private void clearResults() {
        searchField.clear();
        resultsArea.clear();
        statusLabel.setText("Ready");
    }
    
    private String[] getKeywordsForTheme(String theme) {
        switch (theme) {
            case "Patience (Sabr)":
                return new String[]{"sabar", "sabirin", "patience"};
            case "Faith (Iman)":
                return new String[]{"iman", "amanu", "faith", "believers"};
            case "Prayer (Salat)":
                return new String[]{"salat", "salah", "prayer"};
            case "Mercy (Rahmah)":
                return new String[]{"rahman", "rahim", "rahmah", "mercy"};
            case "Wisdom (Hikmah)":
                return new String[]{"hikmah", "hakim", "wisdom"};
            default:
                return new String[]{"allah"};
        }
    }
    
    private int getTotalAyahs() {
        int total = 0;
        for (Surah surah : quranData) {
            total += surah.getAyahs().size();
        }
        return total;
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}

