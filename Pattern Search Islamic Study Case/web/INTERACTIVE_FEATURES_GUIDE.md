# 🎯 Interactive Features - Data Structures in Action

## Overview

The web app now has **FUNCTIONAL** data structure features that are **separate from the main search section**. These are not demos - they are real, working features that use actual data structure implementations!

---

## 📍 Navigation

Access via: **Fitur Interaktif** tab (between "Pencarian" and "Statistik")

---

## 🎮 8 Interactive Features

### 1. **Autocomplete** (Trie)
**Data Structure**: Prefix Tree (Trie)  
**Complexity**: O(p + n) where p=prefix length, n=results  
**How to Use**:
- Type in the search box (minimum 2 characters)
- Get instant word suggestions
- Real-time performance metrics shown

**API**: `POST /api/features/autocomplete`

---

### 2. **Fast Lookup** (HashMap)
**Data Structure**: Hash Table  
**Complexity**: O(1) average  
**How to Use**:
- Enter ayat reference (e.g., "1:1", "2:255")
- Click "Cari" button
- Get instant ayat details

**API**: `GET /api/features/lookup/{reference}`

**Example**:
```
Input: 1:1
Output: Al-Fatihah verse 1 with full details
Time: ~0.001ms
```

---

### 3. **Related Surahs** (Graph)
**Data Structure**: Directed Weighted Graph  
**Complexity**: O(V + E) for BFS/DFS  
**How to Use**:
- Enter surah number (1-114)
- Click "Cari"
- See surahs connected by:
  - Sequential relationship
  - Thematic similarity

**API**: `GET /api/features/related-surahs/{surahNumber}`

**Example**:
```
Input: 1 (Al-Fatihah)
Output: Related surahs by theme and sequence
```

---

### 4. **Reading History** (Stack)
**Data Structure**: Stack (LIFO)  
**Complexity**: O(1) push/pop  
**How to Use**:
- **Add**: Enter reference, click "Tambah"
- **Undo**: Click "Undo" to remove last read
- **View**: Click "Lihat" to see history

**APIs**:
- `POST /api/features/history/push`
- `POST /api/features/history/undo`
- `GET /api/features/history`

**Use Case**: Track reading history with undo capability

---

### 5. **Reading Plan** (Queue)
**Data Structure**: Queue (FIFO)  
**Complexity**: O(1) enqueue/dequeue  
**How to Use**:
- **Add**: Enter reference, click "Tambah"
- **Read Next**: Click "Baca Selanjutnya" (dequeues)
- **View**: Click "Lihat Rencana" to see full plan

**APIs**:
- `POST /api/features/reading-plan/add`
- `POST /api/features/reading-plan/next`
- `GET /api/features/reading-plan`

**Use Case**: Manage sequential reading plan

---

### 6. **Sorted Ayats** (Binary Search Tree)
**Data Structure**: BST  
**Complexity**: O(n) for in-order traversal  
**How to Use**:
- Set limit (max 20)
- Click "Tampilkan"
- Get ayats in sorted order by reference

**API**: `GET /api/features/sorted-ayats?limit={n}`

**Use Case**: Get ayats in sorted sequence

---

### 7. **Priority Read** (Min-Heap)
**Data Structure**: Min-Heap  
**Complexity**: O(1) peek, O(log n) extract  
**How to Use**:
- Click "Baca Prioritas"
- Get ayat from earliest Juz (priority)

**API**: `GET /api/features/priority-read`

**Use Case**: Sequential reading by Juz priority

---

### 8. **Matrix Access** (2D Array)
**Data Structure**: Matrix (2D Array)  
**Complexity**: O(1) access  
**How to Use**:
- Enter Surah number (1-114)
- Enter Ayat number
- Click "Akses"
- Get ayat at matrix[surah][ayat]

**API**: `GET /api/features/matrix/{surahNumber}/{ayatNumber}`

**Use Case**: Direct 2D coordinate access

---

## 🔄 Separation from Main Search

### Main Search Section (Unchanged)
- **Purpose**: Pattern matching algorithms demo
- **Features**: KMP, Boyer-Moore, Rabin-Karp, etc.
- **Location**: "Pencarian" tab
- **Implementation**: Linear search through all ayats

### Interactive Features Section (NEW)
- **Purpose**: Functional data structure applications
- **Features**: 8 real working features
- **Location**: "Fitur Interaktif" tab
- **Implementation**: Uses actual data structures (HashMap, Trie, Graph, etc.)

---

## 🎓 Educational Value

Each feature shows:
1. **Real execution time** in milliseconds
2. **Data structure used**
3. **Time complexity** (Big O notation)
4. **Practical use case**

Students can:
- See performance differences between O(1), O(log n), O(n)
- Understand when to use each data structure
- Experience real-world applications

---

## 🚀 Performance Comparison

| Feature | Data Structure | Complexity | Typical Time |
|---------|---------------|------------|--------------|
| Fast Lookup | HashMap | O(1) | ~0.001ms |
| Autocomplete | Trie | O(p+n) | ~0.5ms |
| Matrix Access | 2D Array | O(1) | ~0.001ms |
| Priority Read | Min-Heap | O(1) peek | ~0.001ms |
| Sorted Ayats | BST | O(n) | ~2-5ms |
| Related Surahs | Graph | O(V+E) | ~1-3ms |
| History Push | Stack | O(1) | ~0.001ms |
| Queue Add | Queue | O(1) | ~0.001ms |

---

## 🛠️ Technical Implementation

### Backend
- **Controller**: `InteractiveFeaturesController.java`
- **Service**: `InteractiveFeaturesService.java`
- **Data Structures**: All in `datastructures/` package
- **Base URL**: `/api/features`

### Frontend
- **HTML**: New section in `index.html`
- **JavaScript**: Functions in `app.js`
- **CSS**: Styles in `styles.css`
- **Navigation**: New "Fitur Interaktif" tab

---

## 📊 Data Flow

```
User Input → Frontend (JavaScript)
    ↓
API Call → Controller
    ↓
Service → Data Structure (HashMap/Trie/Graph/etc.)
    ↓
Response ← With execution time
    ↓
Display ← With performance metrics
```

---

## 🎯 Key Differences from Demo Section

| Aspect | Demo Section | Interactive Features |
|--------|-------------|---------------------|
| Purpose | Show structure | Functional use |
| Interaction | View only | Full CRUD operations |
| Data | Static examples | Real Quran data |
| State | Stateless | Stateful (history, queue) |
| Performance | Simulated | Real measurements |

---

## 🔧 How to Test

1. **Start the server**:
   ```bash
   cd web
   mvn spring-boot:run
   ```

2. **Open browser**: `http://localhost:8080`

3. **Navigate**: Click "Fitur Interaktif" tab

4. **Try each feature**:
   - Autocomplete: Type "al"
   - Fast Lookup: Enter "1:1"
   - Related Surahs: Enter "1"
   - History: Add "1:1", then undo
   - Reading Plan: Add multiple ayats, read next
   - Sorted: Click to see sorted ayats
   - Priority: Click to see next priority
   - Matrix: Enter coordinates

---

## 📝 Notes

- All features work with real Quran data
- Performance metrics are real (not simulated)
- History and Queue maintain state during session
- Each feature is independent
- No interference with main search functionality

---

## 🎉 Benefits

1. **Educational**: See data structures in action
2. **Practical**: Actually useful features
3. **Performance**: Real-time metrics
4. **Separation**: Doesn't affect main search
5. **Scalable**: Easy to add more features

---

**Version**: 2.0  
**Date**: December 8, 2025  
**Status**: ✅ Fully Functional

**Enjoy exploring data structures in action! 🚀**


