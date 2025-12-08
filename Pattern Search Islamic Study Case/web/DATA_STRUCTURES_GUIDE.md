# 📊 Panduan Struktur Data - Quran Search Web App

## 🎯 Overview

Aplikasi ini sekarang dilengkapi dengan **8 struktur data** yang diterapkan dalam konteks pencarian dan analisis Al-Quran. Setiap struktur data diimplementasikan dengan:
- **Implementasi lengkap** dalam Java
- **Analisis kompleksitas** (Time & Space)
- **Use cases nyata** dalam konteks Al-Quran
- **REST API endpoints** untuk akses
- **Visualisasi interaktif** di frontend

---

## 📚 Struktur Data yang Tersedia

### 1. **ARRAY** 📋
**Deskripsi**: Dynamic array untuk menyimpan ayat dengan akses cepat

**Fitur**:
- Random access O(1)
- Binary search O(log n) pada sorted array
- Dynamic resizing
- Quick sort implementation

**Use Cases**:
- Menyimpan ayat dalam urutan
- Akses cepat berdasarkan index
- Sequential reading
- Sorting ayat berdasarkan reference

**Operasi**:
- `add(ayat)` - O(1) amortized
- `get(index)` - O(1)
- `search(surah, ayat)` - O(n)
- `binarySearch(surah, ayat)` - O(log n)
- `sort()` - O(n log n)

**Endpoint**: `GET /api/datastructures/array`

---

### 2. **LINKED LIST** 🔗
**Deskripsi**: Doubly linked list untuk navigasi bidirectional

**Fitur**:
- Bidirectional traversal (maju & mundur)
- Efficient insert/delete at ends
- Sequential access
- No random access

**Use Cases**:
- Navigasi antar ayat (next/previous)
- Reading sequence management
- Insertion/deletion efficient
- Base untuk Queue & Stack

**Operasi**:
- `addFirst(ayat)` - O(1)
- `addLast(ayat)` - O(1)
- `removeFirst()` - O(1)
- `removeLast()` - O(1)
- `get(index)` - O(n)
- `traverseForward()` - O(n)
- `traverseBackward()` - O(n)

**Endpoint**: `GET /api/datastructures/linkedlist`

---

### 3. **QUEUE** 📥
**Deskripsi**: FIFO (First In First Out) untuk antrian bacaan

**Fitur**:
- FIFO principle
- Reading queue management
- Sequential processing
- Batch operations

**Use Cases**:
- Antrian bacaan ayat
- Reading playlist
- Sequential task processing
- BFS implementation base

**Operasi**:
- `enqueue(ayat)` - O(1)
- `dequeue()` - O(1)
- `peek()` - O(1)
- `getRemainingReadingTime()` - O(n)
- `filterByTheme(theme)` - O(n)

**Endpoint**: `GET /api/datastructures/queue`

---

### 4. **STACK** 📚
**Deskripsi**: LIFO (Last In First Out) untuk history management

**Fitur**:
- LIFO principle
- Reading history tracking
- Undo/Redo capability
- Backtracking support

**Use Cases**:
- Reading history
- Undo/Redo navigation
- Backtracking in search
- DFS implementation base

**Operasi**:
- `push(ayat)` - O(1)
- `pop()` - O(1)
- `peek()` - O(1)
- `getLastN(n)` - O(n)
- `getHistoryStats()` - O(n)

**Endpoint**: `GET /api/datastructures/stack`

---

### 5. **BINARY SEARCH TREE** 🌳
**Deskripsi**: BST untuk pencarian cepat ayat

**Fitur**:
- Binary search tree structure
- Sorted storage
- Fast search (average case)
- Multiple traversal methods

**Use Cases**:
- Fast ayat lookup by reference
- Sorted retrieval (in-order)
- Range queries (ayat dalam range tertentu)
- Hierarchical organization

**Operasi**:
- `insert(ayat)` - O(log n) avg, O(n) worst
- `search(surah, ayat)` - O(log n) avg
- `inOrderTraversal()` - O(n)
- `preOrderTraversal()` - O(n)
- `postOrderTraversal()` - O(n)
- `findMin()` - O(log n)
- `findMax()` - O(log n)

**Endpoint**: `GET /api/datastructures/tree`

---

### 6. **GRAPH** 🕸️
**Deskripsi**: Directed weighted graph untuk relasi antar ayat

**Fitur**:
- Nodes: Ayat
- Edges: Relasi tema/keyword
- Weighted connections
- Path finding algorithms

**Use Cases**:
- Mencari ayat yang related berdasarkan tema
- Shortest path antar ayat
- Theme connection network
- Community detection

**Operasi**:
- `addNode(ayat)` - O(1)
- `addEdge(from, to)` - O(1)
- `bfs(start)` - O(V + E)
- `dfs(start)` - O(V + E)
- `findShortestPath(from, to)` - O(V + E)
- `findRelated(ayat)` - O(1)
- `getMostConnectedAyats(n)` - O(V log V)

**Endpoint**: `GET /api/datastructures/graph`

---

### 7. **MATRIX** 📊
**Deskripsi**: 2D array untuk similarity dan co-occurrence analysis

**Fitur**:
- 2D array structure
- Similarity matrix
- Co-occurrence matrix
- Matrix operations

**Use Cases**:
- Similarity analysis antar ayat
- Keyword co-occurrence
- Statistical analysis
- Adjacency matrix representation

**Operasi**:
- `get(row, col)` - O(1)
- `set(row, col, value)` - O(1)
- `transpose()` - O(n²)
- `multiply(matrix)` - O(n³)
- `buildSimilarityMatrix(ayats)` - O(n²)
- `findMostSimilar(ayat, n)` - O(n)

**Endpoint**: `GET /api/datastructures/matrix`

---

### 8. **HASHMAP** 🗂️
**Deskripsi**: Hash table untuk indexing dan O(1) lookup

**Fitur**:
- Hash-based indexing
- Fast lookups
- Grouping by keys
- Frequency analysis

**Use Cases**:
- Fast ayat lookup by reference
- Indexing by Juz, Surah, Theme
- Word frequency analysis
- Theme frequency analysis
- Caching

**Operasi**:
- `indexAyat(ayat)` - O(1) avg
- `getByReference(ref)` - O(1) avg
- `getByJuz(juz)` - O(1)
- `getByTheme(theme)` - O(1)
- `getWordFrequency(word)` - O(1)
- `getTopWords(n)` - O(n log n)

**Endpoint**: `GET /api/datastructures/hashmap`

---

## 🎓 Cara Menggunakan

### Di Web Interface

1. **Buka aplikasi**: `http://localhost:8080`
2. **Klik tab**: "Struktur Data"
3. **Pilih struktur data**: Klik salah satu tombol (Array, LinkedList, dll)
4. **Lihat analisis**:
   - Deskripsi
   - Kompleksitas waktu & ruang
   - Operasi yang tersedia
   - Use cases
   - Analisis performance
   - Sample data

### Via REST API

```bash
# Array
curl http://localhost:8080/api/datastructures/array

# Linked List
curl http://localhost:8080/api/datastructures/linkedlist

# Queue
curl http://localhost:8080/api/datastructures/queue

# Stack
curl http://localhost:8080/api/datastructures/stack

# Tree
curl http://localhost:8080/api/datastructures/tree

# Graph
curl http://localhost:8080/api/datastructures/graph

# Matrix
curl http://localhost:8080/api/datastructures/matrix

# HashMap
curl http://localhost:8080/api/datastructures/hashmap

# All demos at once
curl http://localhost:8080/api/datastructures/all

# Comparison
curl http://localhost:8080/api/datastructures/comparison
```

---

## 📊 Comparison Table

| Structure | Access | Search | Insert | Delete | Space | Best For |
|-----------|--------|--------|--------|--------|-------|----------|
| **Array** | O(1) | O(n) | O(1)* | O(n) | O(n) | Random access |
| **LinkedList** | O(n) | O(n) | O(1) | O(1) | O(n) | Frequent insert/delete |
| **Queue** | - | O(n) | O(1) | O(1) | O(n) | Sequential processing |
| **Stack** | - | O(n) | O(1) | O(1) | O(n) | History/Undo |
| **Tree** | O(log n) | O(log n) | O(log n) | O(log n) | O(n) | Sorted data |
| **Graph** | O(1) | O(V+E) | O(1) | O(V+E) | O(V+E) | Relationships |
| **Matrix** | O(1) | O(n²) | O(1) | O(n²) | O(n²) | 2D analysis |
| **HashMap** | O(1) | O(1) | O(1) | O(1) | O(n) | Fast lookup |

*\* = amortized*

---

## 💡 Pembelajaran

### Kapan Menggunakan Struktur Data?

**Array**:
- ✅ Perlu random access
- ✅ Ukuran data relatif tetap
- ✅ Sequential processing
- ❌ Frequent insert/delete di tengah

**LinkedList**:
- ✅ Frequent insert/delete
- ✅ Sequential access
- ✅ Unknown size
- ❌ Perlu random access

**Queue**:
- ✅ FIFO processing
- ✅ Task scheduling
- ✅ Level-order traversal
- ❌ Perlu random access

**Stack**:
- ✅ LIFO processing
- ✅ Undo/Redo
- ✅ Backtracking
- ❌ FIFO processing

**Tree**:
- ✅ Sorted data
- ✅ Fast search
- ✅ Hierarchical data
- ❌ Simple linear access

**Graph**:
- ✅ Complex relationships
- ✅ Network analysis
- ✅ Path finding
- ❌ Simple data storage

**Matrix**:
- ✅ 2D relationships
- ✅ Mathematical operations
- ✅ Similarity analysis
- ❌ Sparse data

**HashMap**:
- ✅ Fast lookup by key
- ✅ Unique keys
- ✅ Frequency counting
- ❌ Ordered data

---

## 🚀 Advanced Features

### Visualisasi Interaktif
- Lihat struktur data secara visual
- Real-time complexity analysis
- Performance metrics
- Sample data display

### Comparison Mode
- Bandingkan semua struktur data
- Performance metrics side-by-side
- Recommendations berdasarkan use case

### Educational Mode
- Detailed explanations
- Code examples (coming soon)
- Step-by-step execution (coming soon)

---

## 📈 Performance Analysis

Setiap struktur data menyediakan:
1. **Time Complexity** untuk setiap operasi
2. **Space Complexity** untuk memory usage
3. **Actual execution time** dalam milliseconds
4. **Memory footprint** estimation
5. **Best/worst case** scenarios

---

## 🎓 Manfaat Edukatif

### Untuk Mahasiswa CS:
- Belajar struktur data dengan data nyata (Al-Quran)
- Memahami trade-offs antar struktur data
- Melihat implementasi praktis
- Analisis kompleksitas

### Untuk Developer:
- Template implementasi struktur data
- REST API design patterns
- Performance optimization techniques
- Real-world applications

### Untuk Islamic Studies:
- Analisis relasi antar ayat
- Theme network visualization
- Statistical text analysis
- Research tools

---

## 🔧 Technical Details

### Implementation
- **Language**: Java 8+
- **Paradigm**: OOP dengan generics
- **Testing**: Unit tested (TODO)
- **Documentation**: Comprehensive JavaDoc

### API Design
- RESTful endpoints
- JSON responses
- CORS enabled
- Standardized DTO format

---

## 📞 Support

Untuk pertanyaan atau issue:
1. Check dokumentasi ini
2. Review API responses
3. Check browser console
4. Review server logs

---

**Version**: 2.0  
**Date**: December 8, 2025  
**Status**: ✅ Production Ready

**Selamat Belajar Struktur Data! 🎓**
