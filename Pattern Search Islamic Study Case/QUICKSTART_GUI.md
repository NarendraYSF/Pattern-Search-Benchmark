# 🚀 Quick Start Guide - JavaFX GUI

## ⚡ Fast Setup (3 Steps)

### Step 1: Install Java with JavaFX

**Easiest Option - Oracle JDK:**
1. Download from: https://www.oracle.com/java/technologies/downloads/
2. Install Oracle JDK 11 or later
3. Verify: `java -version`

**Alternative - Liberica JDK Full (Recommended for beginners):**
1. Download from: https://bell-sw.com/pages/downloads/
2. Choose "Full" version (includes JavaFX)
3. Install and verify

### Step 2: Compile

**Windows:**
```batch
compile-gui.bat
```

**Linux/Mac:**
```bash
chmod +x compile-gui.sh
./compile-gui.sh
```

### Step 3: Run

**Windows:**
```batch
run-gui.bat
```

**Linux/Mac:**
```bash
./run-gui.sh
```

## 🎯 First Use

1. **Try a search:**
   - Click on "🔍 Search" tab
   - Type "Allah" in the search box
   - Click "Search"
   - See results with execution time!

2. **Compare algorithms:**
   - Click on "⚡ Algorithm Comparison" tab
   - Type "rahman"
   - Click "Compare All Algorithms"
   - See which is fastest!

3. **Browse Surahs:**
   - Click on "📚 Browse Surahs" tab
   - Click on any Surah name
   - View all Ayahs!

## ❌ Quick Fixes

### Problem: "javafx not found"
**Solution:** Download JavaFX SDK from https://openjfx.io/, then:
1. Extract to folder (e.g., `C:\javafx-sdk-21`)
2. Edit `compile-gui.bat` (or `.sh`)
3. Uncomment and set: `JAVAFX_PATH=C:\javafx-sdk-21\lib`
4. Compile again

### Problem: Compilation failed
**Solution:** Make sure you have Java 11 or later:
```bash
java -version
```
Should show version 11+

### Problem: GUI won't start
**Solution:** 
1. First, try the console version: `run.bat`
2. If that works, the problem is JavaFX
3. Follow "javafx not found" solution above

## 📊 What's New

✅ **16 Surahs** (was 4)
- Al-Fatihah, Al-Baqarah, Al-Kahf, Yasin, Ar-Rahman
- Al-Waqiah, Al-Hashr, Al-Jumuah, At-Taghabun, Al-Mulk
- Al-Insan, Al-Zalzalah, Al-Adiyat, Al-Ikhlas, Al-Falaq, An-Nas

✅ **Beautiful GUI** with 5 tabs
- Search with 3 algorithms
- Algorithm comparison
- Theme search (Patience, Faith, Prayer, Mercy, Wisdom)
- Word frequency analysis
- Browse all Surahs

✅ **Modern Design**
- Gradient colors
- Smooth animations
- Professional styling
- Real-time results

## 🎓 Example Searches

**Search for mercy:**
- Keyword: "rahman" or "mercy"
- Algorithm: Any
- Result: Ayahs about Allah's mercy

**Search for patience:**
- Go to Theme Search tab
- Select "Patience (Sabr)"
- Result: All Ayahs about patience

**Compare performance:**
- Go to Algorithm Comparison
- Keyword: "allah"
- Result: See which algorithm is fastest

## 📖 More Help

- Full documentation: `GUI_README.md`
- Project overview: `README.md`
- Usage instructions: `CARA_PENGGUNAAN.md`

## 💡 Tips

1. **Case doesn't matter** - "Allah" = "allah" = "ALLAH"
2. **Search in English** - Try "mercy", "patient", "prayer"
3. **Or in transliteration** - Try "rahman", "rahim", "sabar"
4. **Browse first** - Check Browse tab to see all available text

---

**Need help?** Check `GUI_README.md` for detailed instructions!

**Happy Searching! 🔍📖**







