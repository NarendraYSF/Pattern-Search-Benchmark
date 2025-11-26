# Pattern Search Algorithm Study Case

A comprehensive study case implementation of various string pattern searching algorithms with performance analysis, visualization, and educational resources.

## 📚 Algorithms Implemented

### 1. **Naive Search Algorithm**
- **Time Complexity**: O(m * n)
- **Space Complexity**: O(1)
- Simple brute-force approach checking every possible position

### 2. **Knuth-Morris-Pratt (KMP)**
- **Time Complexity**: O(m + n)
- **Space Complexity**: O(m)
- Uses failure function to skip redundant comparisons

### 3. **Boyer-Moore Algorithm**
- **Time Complexity**: O(m * n) worst case, O(n/m) best case
- **Space Complexity**: O(σ) where σ is alphabet size
- Uses bad character and good suffix heuristics

### 4. **Rabin-Karp Algorithm**
- **Time Complexity**: O(m + n) average, O(m * n) worst
- **Space Complexity**: O(1)
- Rolling hash function for pattern matching

## 🚀 Features

- ✅ Multiple algorithm implementations with detailed comments
- 📊 Performance benchmarking and comparison
- 🎨 Step-by-step visualization of algorithm execution
- 🧪 Comprehensive test suite
- 📈 Statistical analysis of time complexity
- 🎯 Interactive CLI for testing algorithms

## 📁 Project Structure

```
Pattern Search Study Case/
├── README.md
├── requirements.txt
├── algorithms/
│   ├── __init__.py
│   ├── naive.py
│   ├── kmp.py
│   ├── boyer_moore.py
│   └── rabin_karp.py
├── utils/
│   ├── __init__.py
│   ├── visualizer.py
│   └── benchmark.py
├── tests/
│   ├── __init__.py
│   └── test_algorithms.py
└── main.py
```

## 🛠️ Installation

```bash
pip install -r requirements.txt
```

## 💻 Usage

### Interactive Mode
```bash
python main.py
```

### Command Line
```bash
# Search for pattern in text
python main.py --text "AABAACAADAABAABA" --pattern "AABA" --algorithm kmp

# Run benchmarks
python main.py --benchmark

# Visualize algorithm steps
python main.py --text "AABAACAADAABAABA" --pattern "AABA" --visualize
```

## 📊 Benchmark Results

The benchmark module tests all algorithms against various scenarios:
- Short patterns vs long patterns
- Best case, average case, worst case scenarios
- Different text sizes (1KB, 10KB, 100KB)
- DNA sequences, English text, random strings

## 🧮 Algorithm Comparison

| Algorithm | Best Case | Average Case | Worst Case | Space | Preprocessing |
|-----------|-----------|--------------|------------|-------|---------------|
| Naive | O(n) | O(m*n) | O(m*n) | O(1) | None |
| KMP | O(n) | O(n) | O(n) | O(m) | O(m) |
| Boyer-Moore | O(n/m) | O(n) | O(m*n) | O(σ) | O(m+σ) |
| Rabin-Karp | O(n) | O(n+m) | O(m*n) | O(1) | O(m) |

Where:
- n = length of text
- m = length of pattern
- σ = size of alphabet

## 📖 Educational Resources

Each algorithm file includes:
- Detailed explanation of the algorithm
- Step-by-step code walkthrough
- Time and space complexity analysis
- Use cases and when to apply

## 🧪 Testing

```bash
python -m pytest tests/ -v
```

## 📝 Examples

### Example 1: DNA Sequence Matching
```python
from algorithms.kmp import kmp_search

text = "GATCGATCGATCGATC"
pattern = "GATCG"
matches = kmp_search(text, pattern)
print(f"Pattern found at indices: {matches}")
```

### Example 2: Text Search
```python
from algorithms.boyer_moore import boyer_moore_search

text = "The quick brown fox jumps over the lazy dog"
pattern = "quick"
matches = boyer_moore_search(text, pattern)
```

## 🎯 Learning Objectives

After working with this study case, you will understand:
1. How different pattern matching algorithms work internally
2. Trade-offs between preprocessing time and search time
3. When to use which algorithm based on use case
4. How to analyze and optimize string algorithms
5. Real-world applications of pattern matching

## 🔗 References

- Knuth, Morris, Pratt: "Fast Pattern Matching in Strings" (1977)
- Boyer, Moore: "A Fast String Searching Algorithm" (1977)
- Rabin, Karp: "Efficient Randomized Pattern-Matching Algorithms" (1987)

## 📄 License

MIT License - Feel free to use for educational purposes.

## 👨‍💻 Author

Created as a comprehensive study case for understanding pattern matching algorithms.

