# 🧪 Quick Test Guide - Fitur Interaktif Baru

## 🚀 Quick Start

```bash
cd web
mvn clean compile
mvn spring-boot:run
```

Buka browser: `http://localhost:8080` → Klik **"Fitur Interaktif"**

---

## ✅ Test Checklist

### 1. Autocomplete (Enhanced) 🔍

**Test A: Islamic Terms**
```
Ketik: "al"
✅ Expect: Al-Fatihah, Allah, Alhamdulillah, Al-Baqarah...
✅ Expect: < 1ms execution time
```

**Test B: Divine Names**
```
Ketik: "rah"
✅ Expect: Rahman, Rahim, Ar-Rahman, Ar-Rahim...
```

**Test C: Prophets**
```
Ketik: "mus"
✅ Expect: Musa, Muhammad...
```

---

### 2. Favorites Feature ❤️

**Test A: Add Favorite**
```
1. Input: "1:1"
2. Click: ❤️ Tambah
✅ Expect: Success message "Added to favorites"
✅ Expect: O(1) complexity shown
```

**Test B: View Favorites**
```
1. Click: "Lihat"
✅ Expect: List showing "1:1 - Bismillahir-rahmanir-rahim..."
✅ Expect: Remove button (❌) visible
```

**Test C: Remove Favorite**
```
1. Click: ❌ on "1:1"
✅ Expect: Item removed from list
```

**Test D: Add Multiple**
```
1. Add: "2:255" (Ayat Kursi)
2. Add: "112:1" (Al-Ikhlas)
3. Click: "Lihat"
✅ Expect: All 2-3 items shown
✅ Expect: No duplicates
```

---

### 3. Preset Reading Plans 📅

**Test A: Daily Plan**
```
1. Click: ☀️ "Harian"
✅ Expect: "Loaded daily plan" message
✅ Expect: "Remaining: 15 ayats" (or similar)
```

**Test B: View Plan**
```
1. After loading daily plan
2. Click: "View Plan" (from Reading Plan card)
✅ Expect: List of ayats in queue
```

**Test C: Short Surahs**
```
1. Click: 📄 "Surah Pendek"
✅ Expect: Loaded message with larger count
```

**Test D: Famous Ayats**
```
1. Click: ⭐ "Ayat Terkenal"
✅ Expect: "Remaining: 6 ayats" (1:1, 2:255, 112:1-4)
```

---

### 4. Statistics Dashboard 📊

**Test A: Auto Load**
```
1. Switch to "Fitur Interaktif" tab
✅ Expect: Stats auto-load after 100ms
✅ Expect: 8 stat cards visible
```

**Test B: Check Metrics**
```
✅ History Items: Should show number (0 if fresh)
✅ Queue Size: Should show number from preset plan
✅ Favorites: Should show count
✅ Total Ayats: Should show ~200+ (sample data)
✅ Vocabulary Terms: Should show 560+
✅ BST Size: Should show ayat count
✅ Graph Vertices: Should show surah count
✅ Graph Edges: Should show > 0
```

**Test C: Refresh**
```
1. Add a favorite
2. Add to history
3. Click: 🔄 "Refresh Stats"
✅ Expect: Favorites count increased
✅ Expect: History count increased
```

---

### 5. Integration Test 🔗

**Scenario: Complete Workflow**
```
1. Autocomplete: Type "al-fatihah" → Select
2. Fast Lookup: Enter "1:1" → Get ayat
3. Add to Favorites: Click ❤️
4. Add to History: Enter "1:1" in history → Tambah
5. Load Preset: Click "Famous Ayats"
6. View Stats: See all metrics updated
7. Read Next: Use "Baca Selanjutnya"
8. View History: Check history shows recent
9. View Favorites: See "1:1" in list

✅ All features work together
✅ No errors in console
✅ Data structures interact properly
```

---

## 🐛 Common Issues & Solutions

### Issue 1: "Cannot find symbol: IslamicVocabulary"
```bash
Solution: mvn clean compile
```

### Issue 2: Autocomplete tidak muncul
```bash
Check: Ketik minimal 2 karakter
Check: Browser console untuk errors
```

### Issue 3: Favorites tidak tersimpan
```bash
Check: Reference format harus "surah:ayat" (contoh: "1:1")
Check: Ayat harus exist di database
```

### Issue 4: Statistics tidak muncul
```bash
Check: Network tab di browser dev tools
Check: Server running di port 8080
```

---

## 📊 Expected Console Output (Server)

```
✅ Data Al-Quran berhasil dimuat: X surah
✅ Loaded 560+ Islamic vocabulary terms into Trie
✅ Interactive Features initialized with data structures!
✅ Data Structures initialized successfully!
```

---

## 🎯 Performance Expectations

| Feature | Expected Time | Acceptable |
|---------|---------------|------------|
| Autocomplete | < 1ms | < 5ms |
| Favorites Add | < 1ms | < 2ms |
| Fast Lookup | < 1ms | < 2ms |
| Matrix Access | < 1ms | < 2ms |
| BST Traversal | < 5ms | < 10ms |
| Graph BFS | < 3ms | < 10ms |

---

## 📱 Browser Compatibility

Tested on:
- ✅ Chrome 120+
- ✅ Firefox 120+
- ✅ Edge 120+
- ⚠️ Safari (should work, not tested)

---

## 🎨 Visual Checks

### Color Scheme
- ✅ Fitur baru: Golden border (highlight)
- ✅ Stats cards: Green gradient
- ✅ Success: Green background
- ✅ Error: Red background
- ✅ Icons: Visible and appropriate

### Responsive
- ✅ Desktop (1920x1080): 3 columns
- ✅ Tablet (768px): 2 columns
- ✅ Mobile (480px): 1 column

### Animations
- ✅ Fade-in on load
- ✅ Hover effects on cards
- ✅ Transform on stat cards
- ✅ Smooth transitions

---

## 💾 Data Verification

### After Running All Tests:

```
Statistics Dashboard Should Show:
- Favorites: 1-3 items
- History: 1-2 items
- Queue: 6-15 items (depending on preset)
- Vocabulary: 560+
- Total Ayats: 200+
```

---

## 🎉 Success Criteria

✅ All 11 features working
✅ Autocomplete shows 560+ terms
✅ Favorites add/remove/view working
✅ Preset plans load correctly
✅ Statistics display all metrics
✅ No console errors
✅ Performance within limits
✅ UI looks good on all devices

---

## 🐛 Bug Report Template

If you find issues:

```
Feature: [e.g., Autocomplete]
Issue: [e.g., No suggestions appear]
Steps: 
1. Open Fitur Interaktif
2. Type "al" in autocomplete box
3. Wait 2 seconds

Expected: List of suggestions
Actual: Nothing appears

Browser: Chrome 120
Console Error: [paste error if any]
```

---

## 📞 Quick Commands

```bash
# Restart server
Ctrl+C
mvn spring-boot:run

# Clean rebuild
mvn clean package -DskipTests

# Check compilation
mvn clean compile

# View logs
# Check terminal output

# Browser refresh
Ctrl+Shift+R (hard refresh)
```

---

**Happy Testing! 🧪✨**

**Jika semua test ✅ = Integration SUKSES! 🎉**


