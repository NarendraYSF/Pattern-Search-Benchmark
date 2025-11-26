# Quick Start Guide

Get started with the Pattern Search Algorithm Study Case in 5 minutes!

## 📦 Installation

1. **Clone or download the project**
   ```bash
   cd "Pattern Search Study Case"
   ```

2. **Install dependencies**
   ```bash
   pip install -r requirements.txt
   ```

## 🚀 Quick Start

### Option 1: Interactive Mode (Recommended for Beginners)

Simply run:
```bash
python main.py
```

This launches an interactive menu where you can:
- Search for patterns
- Visualize algorithm execution
- Run benchmarks
- Learn about algorithms

### Option 2: Command Line

**Search for a pattern:**
```bash
python main.py --text "AABAACAADAABAABA" --pattern "AABA" --algorithm kmp
```

**Visualize step-by-step:**
```bash
python main.py --text "HELLO WORLD" --pattern "WORLD" --visualize --algorithm kmp
```

**Run quick demo:**
```bash
python main.py --demo
```

**Get algorithm info:**
```bash
python main.py --info kmp
```

**Run benchmark:**
```bash
python main.py --benchmark
```

## 📚 Basic Python Usage

```python
from algorithms import kmp_search, boyer_moore_search

# Search for pattern
text = "AABAACAADAABAABA"
pattern = "AABA"

matches = kmp_search(text, pattern)
print(f"Found matches at: {matches}")  # Output: [0, 9, 12]
```

## 🎯 Examples

### Example 1: DNA Sequence Matching
```python
from algorithms import kmp_search

dna = "GATCGATCGATCG"
motif = "GATCG"

matches = kmp_search(dna, motif)
print(f"Motif found at positions: {matches}")
```

### Example 2: Compare All Algorithms
```python
from algorithms import naive_search, kmp_search, boyer_moore_search, rabin_karp_search

text = "THE QUICK BROWN FOX"
pattern = "QUICK"

algorithms = {
    'Naive': naive_search,
    'KMP': kmp_search,
    'Boyer-Moore': boyer_moore_search,
    'Rabin-Karp': rabin_karp_search
}

for name, algo in algorithms.items():
    matches = algo(text, pattern)
    print(f"{name}: {matches}")
```

### Example 3: Multiple Pattern Search
```python
from algorithms.rabin_karp import rabin_karp_multiple_patterns

text = "AABAACAADAABAABA"
patterns = ["AABA", "AAC", "BAA"]

results = rabin_karp_multiple_patterns(text, patterns)
for pattern, matches in results.items():
    print(f"'{pattern}': {matches}")
```

## 🧪 Running Tests

```bash
# Run all tests
python -m pytest tests/ -v

# Run specific test class
python -m pytest tests/test_algorithms.py::TestBasicFunctionality -v

# Run with coverage
python -m pytest tests/ --cov=algorithms --cov-report=html
```

## 📊 Benchmarking

### Quick Benchmark
```bash
python main.py --quick-benchmark
```

### Comprehensive Benchmark
```bash
python main.py --benchmark
```

### Custom Benchmark
```python
from algorithms import kmp_search, boyer_moore_search
from utils.benchmark import benchmark_algorithm

text = "your text here" * 1000
pattern = "here"

result = benchmark_algorithm(kmp_search, text, pattern, iterations=10)
print(f"Average time: {result['time_mean']*1000:.4f} ms")
```

## 📖 Learning Path

1. **Start with Interactive Mode** - Get familiar with the interface
   ```bash
   python main.py
   ```

2. **Run the Demo** - See all algorithms in action
   ```bash
   python main.py --demo
   ```

3. **Learn About Each Algorithm** - Read detailed explanations
   ```bash
   python main.py --info naive
   python main.py --info kmp
   python main.py --info boyer-moore
   python main.py --info rabin-karp
   ```

4. **Visualize Execution** - Understand how they work internally
   ```bash
   python main.py --text "AABAACAADAABAABA" --pattern "AABA" --visualize --algorithm kmp
   ```

5. **Explore Examples** - Run example scripts
   ```bash
   python examples/basic_usage.py
   python examples/benchmark_example.py
   ```

6. **Read the Code** - Study the implementations
   - `algorithms/naive.py` - Start here (simplest)
   - `algorithms/kmp.py` - Linear time algorithm
   - `algorithms/boyer_moore.py` - Fastest in practice
   - `algorithms/rabin_karp.py` - Hash-based approach

7. **Run Tests** - See comprehensive test cases
   ```bash
   python -m pytest tests/ -v
   ```

8. **Benchmark** - Compare performance
   ```bash
   python main.py --benchmark
   ```

## 🎓 Understanding the Algorithms

### When to Use Which Algorithm?

| Scenario | Best Algorithm | Why? |
|----------|---------------|------|
| Short pattern (1-3 chars) | Naive or KMP | Simple, low overhead |
| Long text, long pattern | Boyer-Moore | Sublinear performance |
| DNA sequences | KMP | Works well with small alphabet |
| Multiple patterns | Rabin-Karp | Can search multiple patterns at once |
| Real-time processing | KMP | Never backtracks |
| Natural language text | Boyer-Moore | Large alphabet benefits |

### Time Complexity Summary

| Algorithm | Best | Average | Worst | Space |
|-----------|------|---------|-------|-------|
| Naive | O(n) | O(mn) | O(mn) | O(1) |
| KMP | O(n) | O(n) | O(n) | O(m) |
| Boyer-Moore | O(n/m) | O(n) | O(mn) | O(m+σ) |
| Rabin-Karp | O(n) | O(n+m) | O(mn) | O(1) |

Where: n = text length, m = pattern length, σ = alphabet size

## 🔧 Troubleshooting

**Issue: ModuleNotFoundError**
```bash
# Make sure you're in the project directory and installed dependencies
pip install -r requirements.txt
```

**Issue: No module named 'algorithms'**
```bash
# Make sure you're running from the project root directory
cd "Pattern Search Study Case"
python main.py
```

**Issue: Colorama not working on Windows**
```bash
# Reinstall colorama
pip uninstall colorama
pip install colorama
```

## 💡 Tips

1. **Start Simple** - Use the interactive mode first
2. **Visualize** - Use `--visualize` to understand how algorithms work
3. **Experiment** - Try different text and pattern combinations
4. **Read Tests** - `tests/test_algorithms.py` has great examples
5. **Benchmark** - See which algorithm is fastest for your use case

## 📚 Next Steps

- Read the full [README.md](README.md)
- Study the algorithm implementations
- Experiment with different patterns and texts
- Try the visualization mode to see algorithms in action
- Run benchmarks to compare performance

## 🤝 Contributing

Found a bug or want to improve something? Feel free to:
- Report issues
- Suggest improvements
- Add new algorithms
- Improve documentation

---

**Happy Pattern Searching! 🔍**

