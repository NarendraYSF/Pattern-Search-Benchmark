# 📖 Al-Quran Pattern Search - JavaFX GUI

## Overview

This is an enhanced version of the Pattern Search Islamic Study Case with a modern **JavaFX Graphical User Interface**. The application now includes 16+ Surahs with multiple Ayahs and provides an intuitive interface for searching and analyzing Quranic text using advanced pattern matching algorithms.

## ✨ New Features

### 🎨 Modern GUI Interface
- Beautiful modern design with gradient colors
- Tabbed interface for easy navigation
- Real-time search results with formatting
- Responsive layout that works on different screen sizes

### 📚 Expanded Database
The application now includes **16 Surahs** with selected Ayahs:

1. **Al-Fatihah** (The Opening) - 7 ayahs
2. **Al-Baqarah** (The Cow) - Selected ayahs
3. **Al-Kahf** (The Cave) - Selected ayahs
4. **Yasin** (Yasin) - Selected ayahs
5. **Ar-Rahman** (The Most Merciful) - Selected ayahs
6. **Al-Waqiah** (The Inevitable) - Selected ayahs
7. **Al-Hashr** (The Exile) - Selected ayahs
8. **Al-Jumuah** (The Friday) - Selected ayahs
9. **At-Taghabun** (The Mutual Disillusion) - Selected ayahs
10. **Al-Mulk** (The Sovereignty) - Selected ayahs
11. **Al-Insan** (The Man) - Selected ayahs
12. **Al-Zalzalah** (The Earthquake) - All 8 ayahs
13. **Al-Adiyat** (The Courser) - Selected ayahs
14. **Al-Ikhlas** (The Sincerity) - All 4 ayahs
15. **Al-Falaq** (The Daybreak) - All 5 ayahs
16. **An-Nas** (Mankind) - All 6 ayahs

### 🔍 Five Main Tabs

#### 1. Search Tab
- Single keyword search with algorithm selection
- Choose between KMP, Rabin-Karp, or Boyer-Moore algorithms
- Real-time results with execution time
- Displays matched Ayahs with Arabic text, transliteration, and translation

#### 2. Algorithm Comparison Tab
- Compare performance of all three algorithms simultaneously
- Side-by-side execution time comparison
- Identifies the fastest algorithm for your search
- Performance analysis and insights

#### 3. Theme Search Tab
- Search for Islamic themes across multiple keywords
- Pre-configured themes:
  - **Patience (Sabr)** - Keywords: sabar, sabirin, patience
  - **Faith (Iman)** - Keywords: iman, amanu, faith, believers
  - **Prayer (Salat)** - Keywords: salat, salah, prayer
  - **Mercy (Rahmah)** - Keywords: rahman, rahim, rahmah, mercy
  - **Wisdom (Hikmah)** - Keywords: hikmah, hakim, wisdom
- Displays all Ayahs related to the selected theme

#### 4. Word Frequency Tab
- Analyze frequency of common Islamic words
- Visual table displaying word counts
- Includes words: Allah, Rahman, Rahim, sabar, iman, salat, hikmah, rahmat, qayyum
- Statistical insights about word emphasis

#### 5. Browse Surahs Tab
- Browse all loaded Surahs
- Click on any Surah to view all its Ayahs
- Shows Surah information (Arabic name, English name, meaning, revelation type)
- Easy navigation through the Quranic text

## 🚀 Installation and Setup

### Prerequisites

You need Java with JavaFX support. Choose one of these options:

#### Option 1: Oracle JDK (Easiest)
- Download and install Oracle JDK 8 or later from [Oracle's website](https://www.oracle.com/java/technologies/downloads/)
- Oracle JDK includes JavaFX by default

#### Option 2: OpenJDK + OpenJFX
- Download OpenJDK from [Adoptium](https://adoptium.net/) or [Oracle](https://jdk.java.net/)
- Download OpenJFX SDK from [openjfx.io](https://openjfx.io/)
- Extract OpenJFX SDK and note the path to the `lib` folder

#### Option 3: BellSoft Liberica JDK (Includes JavaFX)
- Download Liberica JDK Full version from [BellSoft](https://bell-sw.com/pages/downloads/)
- The "Full" version includes JavaFX

### Verify Java Installation

```bash
java -version
```

You should see Java 11 or later.

## 📦 Compilation

### Windows

```batch
compile-gui.bat
```

### Linux/Mac

```bash
chmod +x compile-gui.sh
./compile-gui.sh
```

### If JavaFX is not found:

1. Edit `compile-gui.bat` (Windows) or `compile-gui.sh` (Linux/Mac)
2. Uncomment the JavaFX path lines
3. Set `JAVAFX_PATH` to your JavaFX SDK lib directory
4. Run the compile script again

Example for Windows:
```batch
set JAVAFX_PATH=C:\javafx-sdk-21\lib
```

Example for Linux/Mac:
```bash
JAVAFX_PATH="/home/user/javafx-sdk-21/lib"
```

## ▶️ Running the Application

### GUI Version (JavaFX)

#### Windows
```batch
run-gui.bat
```

#### Linux/Mac
```bash
./run-gui.sh
```

### Console Version (Original)

#### Windows
```batch
run.bat
```

#### Linux/Mac
```bash
./run.sh
```

## 🎯 How to Use

### Basic Search
1. Go to the **Search** tab
2. Enter a keyword (e.g., "Allah", "Rahman", "sabar")
3. Select an algorithm (KMP, Rabin-Karp, or Boyer-Moore)
4. Click **Search**
5. View results with execution time and matched Ayahs

### Algorithm Comparison
1. Go to the **Algorithm Comparison** tab
2. Enter a keyword
3. Click **Compare All Algorithms**
4. View performance comparison and fastest algorithm

### Theme Search
1. Go to the **Theme Search** tab
2. Select a theme from the dropdown (e.g., "Patience (Sabr)")
3. Click **Search Theme**
4. View all Ayahs related to that theme

### Word Frequency Analysis
1. Go to the **Word Frequency** tab
2. Click **Analyze Common Islamic Words**
3. View frequency table and insights

### Browse Surahs
1. Go to the **Browse Surahs** tab
2. Click on any Surah in the list
3. View all loaded Ayahs from that Surah

## 🎨 Design Features

- **Modern Gradient Header** with Islamic greeting (Bismillah)
- **Color-coded Tabs** for easy navigation
- **Styled Buttons** with hover effects
- **Formatted Results** with monospace font for clarity
- **Professional Footer** with status and statistics
- **Responsive Layout** that adapts to window size
- **Smooth Animations** and hover effects

## 🔍 Search Tips

1. **Case-insensitive**: Searches are not case-sensitive
2. **Transliteration**: You can search using English transliteration (e.g., "rahman", "rahim")
3. **Translation**: You can also search in English translation (e.g., "mercy", "patient")
4. **Partial matches**: The system finds partial word matches
5. **Multiple occurrences**: If a word appears multiple times in one Ayah, it counts all occurrences

## 📊 Algorithm Information

### KMP (Knuth-Morris-Pratt)
- **Best for**: Single pattern search
- **Complexity**: O(n + m)
- **Advantage**: No backtracking, very efficient
- **Use when**: Searching for exact patterns

### Rabin-Karp
- **Best for**: Multiple pattern search
- **Complexity**: O(n * m) worst case, O(n + m) average
- **Advantage**: Can search multiple patterns simultaneously
- **Use when**: Searching for multiple keywords

### Boyer-Moore
- **Best for**: Long patterns
- **Complexity**: O(n/m) best case, O(n * m) worst case
- **Advantage**: Skips characters, very fast for long patterns
- **Use when**: Pattern is relatively long

## 🐛 Troubleshooting

### "package javafx does not exist" error

**Solution**: Install JavaFX SDK and update the compile script:
1. Download JavaFX SDK from https://openjfx.io/
2. Extract to a folder (e.g., `C:\javafx-sdk-21`)
3. Edit `compile-gui.bat` or `compile-gui.sh`
4. Uncomment and set the `JAVAFX_PATH` variable
5. Compile again

### Application won't start

**Solution**: Check if you compiled successfully first:
1. Run `compile-gui.bat` or `./compile-gui.sh`
2. Make sure there are no compilation errors
3. Verify `bin/gui` directory exists
4. Try running the console version first: `run.bat` or `./run.sh`

### CSS not loading

**Solution**: The run script should copy CSS automatically, but you can do it manually:
```bash
mkdir bin/gui
copy src\gui\style.css bin\gui\style.css   # Windows
cp src/gui/style.css bin/gui/style.css     # Linux/Mac
```

### Character encoding issues

**Solution**: Make sure your terminal/console supports UTF-8:
- Windows: `chcp 65001` before running
- Linux/Mac: Should work by default

## 📝 Technical Details

### Project Structure
```
src/
├── algorithms/          # Pattern matching algorithms
│   ├── KMPAlgorithm.java
│   ├── RabinKarpAlgorithm.java
│   ├── BoyerMooreAlgorithm.java
│   ├── AhoCorasickAlgorithm.java
│   └── SuffixArrayAlgorithm.java
├── analytics/          # Text analysis tools
├── gui/                # JavaFX GUI (NEW!)
│   ├── QuranSearchGUI.java
│   └── style.css
├── models/             # Data models
│   ├── Ayah.java
│   └── Surah.java
├── services/           # Search services
│   ├── QuranSearchService.java
│   └── AdvancedQuranSearchService.java
└── utils/              # Utilities
    └── QuranDataLoader.java
```

### Technologies Used
- **Java 11+**: Core programming language
- **JavaFX**: GUI framework
- **CSS3**: Styling and design
- **Pattern Matching Algorithms**: KMP, Rabin-Karp, Boyer-Moore

## 🤝 Contributing

This is an educational project for Islamic studies and computer science. Feel free to:
- Add more Surahs and Ayahs
- Improve the algorithms
- Enhance the GUI design
- Add new features (bookmarks, favorites, notes, etc.)
- Translate to other languages

## 📄 License

This project is for educational purposes. The Quranic text is sacred and should be handled with respect.

## 🙏 Credits

- **Quranic Text**: Sample Ayahs from Al-Quran
- **Algorithms**: Classic computer science pattern matching algorithms
- **Design**: Modern JavaFX material design principles

## 📞 Support

For issues, questions, or suggestions, please refer to the main project documentation.

---

**بارك الله فيكم** (Barakallahu Fikum - May Allah bless you)

**جزاكم الله خيرا** (Jazakumullahu Khairan - May Allah reward you with goodness)







