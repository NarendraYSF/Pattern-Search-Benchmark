# 🔍 Pattern Search Benchmark - Complete Project Documentation

A comprehensive collection of pattern/string searching algorithm implementations, benchmarks, and study cases across multiple programming languages.

## 📋 Table of Contents
- [Overview](#overview)
- [Project Structure](#project-structure)
- [Folder Documentation](#folder-documentation)
- [Quick Start](#quick-start)
- [Technologies Used](#technologies-used)
- [License](#license)

---

## 🎯 Overview

This repository contains a complete study and benchmark suite for various string pattern searching algorithms. It includes multiple implementations in different programming languages (Python, Java, C++), performance benchmarks, visualizations, and a practical Islamic study case using Quranic text analysis.

**Main Algorithms Covered:**
- Naive/Brute Force Search
- Knuth-Morris-Pratt (KMP)
- Boyer-Moore
- Rabin-Karp
- Aho-Corasick
- Suffix Array

---

## 📁 Project Structure

```
Pattern-Search-Benchmark/
├── Pattern Search Benchmark Algorithm/
├── Pattern Search Benchmark Implementation/
├── Pattern Search Islamic Study Case/
└── Pattern Search Study Case/
```

---

## 📂 Folder Documentation

### 1. 📊 Pattern Search Benchmark Algorithm

**Purpose:** Python-based algorithm collection with performance benchmarking and comparison tools.

**Contents:**
- `pattern_search_algorithms.py` - Complete collection of pattern search algorithms
- `benchmark_comparison.py` - Performance comparison between algorithms
- `benchmark_with_libraries.py` - Benchmarking against standard library implementations
- `benchmark_results.png` - Visual representation of benchmark results

**Key Features:**
- Multiple algorithm implementations (Naive, KMP, Boyer-Moore, Rabin-Karp, Aho-Corasick, Z-Algorithm, Suffix Array)
- Performance benchmarking with detailed metrics
- Visual comparison charts
- Time and space complexity analysis

**Use Case:**
Use this folder when you need to:
- Compare algorithm performance
- Understand different algorithm implementations
- Benchmark algorithms against Python standard libraries

**Quick Start:**
```bash
cd "Pattern Search Benchmark Algorithm"
python benchmark_comparison.py
```

---

### 2. 🚀 Pattern Search Benchmark Implementation

**Purpose:** Multi-language implementation with comprehensive benchmarking and visualization.

**Contents:**
- `pattern_search_simple.py` - Simple pattern search implementation
- `pattern_search.cpp` - C++ implementation
- `PatternSearch.java` - Java implementation
- `benchmark.py` - Benchmark script with multiple test scenarios
- `benchmark_*.png` - Various benchmark visualizations (bar chart, line chart, speedup, combined)
- `Web Example/test.html` - Web-based demonstration

**Key Features:**
- Cross-language implementations (Python, C++, Java)
- Multiple benchmark visualization types
- Web-based interactive example
- Performance comparison across languages

**Use Case:**
Use this folder when you need to:
- Compare implementations across different programming languages
- Understand language-specific performance differences
- See web-based pattern search demonstrations

**Quick Start:**
```bash
cd "Pattern Search Benchmark Implementation"
python benchmark.py

# For C++
g++ pattern_search.cpp -o pattern_search
./pattern_search

# For Java
javac PatternSearch.java
java PatternSearch
```

---

### 3. 🕌 Pattern Search Islamic Study Case

**Purpose:** Real-world application of pattern matching algorithms for Quranic text analysis.

**Language:** Java

**Contents:**

#### Source Code (`src/`)
- `algorithms/` - Pattern matching algorithm implementations
  - `KMPAlgorithm.java` - Knuth-Morris-Pratt implementation
  - `RabinKarpAlgorithm.java` - Rabin-Karp with rolling hash
  - `BoyerMooreAlgorithm.java` - Boyer-Moore algorithm
  - `AhoCorasickAlgorithm.java` - Aho-Corasick for multiple patterns
  - `SuffixArrayAlgorithm.java` - Suffix array implementation

- `models/` - Data models
  - `Ayah.java` - Verse model
  - `Surah.java` - Chapter model

- `services/` - Business logic
  - `QuranSearchService.java` - Search service
  - `AdvancedQuranSearchService.java` - Advanced search features

- `analytics/` - Text analysis tools
  - `ArabicTextProcessor.java` - Arabic text processing
  - `PerformanceBenchmark.java` - Performance testing
  - `TextAnalyzer.java` - Text analysis utilities

- `gui/` - Graphical user interface
  - `QuranSearchGUI.java` - JavaFX-based GUI
  - `style.css` - GUI styling

- `utils/` - Utility classes
  - `QuranDataLoader.java` - Data loading utilities

#### Documentation
- `README.md` - Main documentation (in Indonesian)
- `DOCUMENTATION.md` - Technical documentation
- `GUI_README.md` - GUI usage guide
- `CARA_PENGGUNAAN.md` - Usage instructions (Indonesian)
- `QUICKSTART_GUI.md` - Quick start guide for GUI
- `START_HERE.md` - Getting started guide

#### Scripts
- `compile.bat` / `compile.sh` - Compilation scripts
- `run.bat` / `run.sh` - Run scripts
- `test.bat` / `test.sh` - Testing scripts
- `compile-gui.bat` / `compile-gui.sh` - GUI compilation
- `run-gui.bat` / `run-gui.sh` - GUI execution

**Key Features:**
- Arabic text support
- Multiple search algorithms for Quranic text
- GUI and CLI interfaces
- Performance benchmarking
- Theme-based searching
- Word frequency analysis
- Case-insensitive search

**Use Case:**
Use this folder when you need to:
- Study Islamic texts computationally
- Analyze Quranic verses and themes
- Understand real-world application of pattern matching
- Work with Arabic text processing

**Quick Start:**
```bash
cd "Pattern Search Islamic Study Case"

# CLI version
./compile.sh  # or compile.bat on Windows
./run.sh      # or run.bat on Windows

# GUI version
./compile-gui.sh  # or compile-gui.bat on Windows
./run-gui.sh      # or run-gui.bat on Windows
```

---

### 4. 📚 Pattern Search Study Case

**Purpose:** Comprehensive educational implementation with testing, benchmarking, and visualization.

**Language:** Python

**Contents:**

#### Core Structure
```
Pattern Search Study Case/
├── algorithms/          # Algorithm implementations
│   ├── naive.py        # Naive/Brute force search
│   ├── kmp.py          # Knuth-Morris-Pratt
│   ├── boyer_moore.py  # Boyer-Moore algorithm
│   └── rabin_karp.py   # Rabin-Karp algorithm
├── utils/              # Utility modules
│   ├── benchmark.py    # Performance benchmarking
│   └── visualizer.py   # Algorithm visualization
├── tests/              # Test suite
│   └── test_algorithms.py
├── examples/           # Usage examples
│   ├── basic_usage.py
│   └── benchmark_example.py
└── main.py            # Main entry point
```

#### Documentation
- `README.md` - Comprehensive documentation
- `INDEX.md` - Project index
- `PROJECT_SUMMARY.md` - Project overview
- `QUICKSTART.md` - Quick start guide
- `GETTING_STARTED.txt` - Getting started instructions
- `requirements.txt` - Python dependencies

**Key Features:**
- Multiple algorithm implementations with detailed comments
- Performance benchmarking and comparison
- Step-by-step visualization of algorithm execution
- Comprehensive test suite with pytest
- Statistical analysis of time complexity
- Interactive CLI for testing algorithms
- Educational resources and examples

**Algorithm Comparison:**

| Algorithm | Best Case | Average Case | Worst Case | Space | Preprocessing |
|-----------|-----------|--------------|------------|-------|---------------|
| Naive | O(n) | O(m*n) | O(m*n) | O(1) | None |
| KMP | O(n) | O(n) | O(n) | O(m) | O(m) |
| Boyer-Moore | O(n/m) | O(n) | O(m*n) | O(σ) | O(m+σ) |
| Rabin-Karp | O(n) | O(n+m) | O(m*n) | O(1) | O(m) |

**Use Case:**
Use this folder when you need to:
- Learn pattern matching algorithms from scratch
- Visualize how algorithms work step-by-step
- Run comprehensive tests and benchmarks
- Understand time/space complexity in practice
- Use algorithms in your own Python projects

**Quick Start:**
```bash
cd "Pattern Search Study Case"

# Install dependencies
pip install -r requirements.txt

# Interactive mode
python main.py

# Command line search
python main.py --text "AABAACAADAABAABA" --pattern "AABA" --algorithm kmp

# Run benchmarks
python main.py --benchmark

# Visualize algorithm
python main.py --text "AABAACAADAABAABA" --pattern "AABA" --visualize

# Run tests
pytest tests/ -v
```

---

## 🚀 Quick Start Guide

### Prerequisites

**For Python Projects:**
- Python 3.7+
- pip (Python package installer)

**For Java Projects:**
- Java Development Kit (JDK) 11+
- JavaFX SDK (for GUI version)

**For C++ Projects:**
- GCC/G++ compiler or equivalent

### Installation

1. **Clone the repository:**
```bash
git clone <repository-url>
cd Pattern-Search-Benchmark
```

2. **Choose your folder based on your needs:**

   - **For learning:** Start with `Pattern Search Study Case/`
   - **For benchmarking:** Use `Pattern Search Benchmark Algorithm/`
   - **For multi-language comparison:** Check `Pattern Search Benchmark Implementation/`
   - **For real-world application:** Explore `Pattern Search Islamic Study Case/`

3. **Install dependencies (Python projects):**
```bash
cd "Pattern Search Study Case"
pip install -r requirements.txt
```

4. **Run your chosen project:** Follow the Quick Start instructions in each folder's section above.

---

## 🛠️ Technologies Used

### Programming Languages
- **Python** (3.7+) - Main implementation language
- **Java** (JDK 11+) - Islamic study case and multi-language implementation
- **C++** - Performance comparison implementation
- **HTML/CSS/JavaScript** - Web demonstrations

### Libraries & Frameworks
- **Python:**
  - matplotlib - Data visualization
  - pytest - Testing framework
  - numpy - Numerical computations (if used)
  
- **Java:**
  - JavaFX - GUI framework
  - Standard Java libraries

### Tools
- Git - Version control
- Command line scripts (.bat, .sh)
- Various compilation and build tools

---

## 📊 What You Can Learn

This project teaches:

1. **Algorithm Implementation**
   - How to implement various pattern searching algorithms
   - Understanding preprocessing and search phases
   - Optimization techniques

2. **Performance Analysis**
   - Time and space complexity analysis
   - Benchmarking methodologies
   - Visual performance comparison

3. **Real-World Applications**
   - Text processing and analysis
   - Arabic text handling
   - GUI development for search applications

4. **Multi-Language Development**
   - Comparing implementations across languages
   - Language-specific optimizations
   - Cross-platform development

5. **Software Engineering**
   - Project organization
   - Testing and documentation
   - CLI and GUI design patterns

---

## 📖 Algorithms Implemented

### Core Algorithms

1. **Naive/Brute Force**
   - Simple sliding window approach
   - O(n*m) time complexity
   - Good for understanding basics

2. **Knuth-Morris-Pratt (KMP)**
   - Uses failure function
   - O(n+m) time complexity
   - Efficient for most use cases

3. **Boyer-Moore**
   - Bad character and good suffix heuristics
   - O(n/m) best case
   - Often fastest in practice

4. **Rabin-Karp**
   - Rolling hash technique
   - O(n+m) average case
   - Good for multiple pattern search

5. **Aho-Corasick**
   - Multiple pattern matching
   - O(n+m+z) where z is matches
   - Excellent for dictionary matching

6. **Suffix Array**
   - Preprocessing-heavy approach
   - Efficient for repeated searches
   - Good for large texts

---

## 🤝 Contributing

This is an educational project. Feel free to:
- Add new algorithms
- Improve existing implementations
- Add more test cases
- Enhance documentation
- Create new study cases

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🎓 Educational Purpose

This repository is designed for:
- Computer Science students learning string algorithms
- Developers wanting to understand pattern matching
- Researchers comparing algorithm performance
- Anyone interested in text processing and analysis

---

## 📞 Getting Help

Each folder contains its own README with specific instructions. Start with the folder that matches your needs:

- **Beginners:** `Pattern Search Study Case/`
- **Java Developers:** `Pattern Search Islamic Study Case/`
- **Performance Testing:** `Pattern Search Benchmark Algorithm/`
- **Language Comparison:** `Pattern Search Benchmark Implementation/`

---

**Happy Pattern Searching! 🔍**

*Last Updated: November 2025*

