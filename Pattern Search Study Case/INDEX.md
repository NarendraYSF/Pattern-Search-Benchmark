# Pattern Search Algorithm Study Case - Complete Index

## 🎯 Start Here

**New to this project? Start with one of these:**

1. 📄 **[GETTING_STARTED.txt](GETTING_STARTED.txt)** - Visual quick reference guide
2. 📘 **[QUICKSTART.md](QUICKSTART.md)** - 5-minute getting started tutorial
3. 📖 **[README.md](README.md)** - Complete project documentation
4. 💻 **Run:** `python main.py` - Interactive mode (recommended!)

---

## 📚 Documentation

| File | Purpose | When to Read |
|------|---------|--------------|
| **GETTING_STARTED.txt** | Visual quick reference with ASCII art | First time setup |
| **QUICKSTART.md** | Step-by-step tutorial | Learning the basics |
| **README.md** | Comprehensive documentation | Understanding everything |
| **PROJECT_SUMMARY.md** | Technical overview & statistics | Project details |
| **INDEX.md** | This file - complete navigation | Finding what you need |

---

## 🧮 Core Algorithms

All algorithms are in the `algorithms/` directory:

### 1. [algorithms/naive.py](algorithms/naive.py)
**Naive/Brute-Force Search**
- **Time:** O(m×n) 
- **Space:** O(1)
- **Best for:** Educational purposes, very short patterns
- **Features:** Simple to understand, no preprocessing

### 2. [algorithms/kmp.py](algorithms/kmp.py)
**Knuth-Morris-Pratt Algorithm**
- **Time:** O(m+n) - Linear guaranteed!
- **Space:** O(m)
- **Best for:** DNA sequences, real-time processing
- **Features:** LPS array, no backtracking, always linear

### 3. [algorithms/boyer_moore.py](algorithms/boyer_moore.py)
**Boyer-Moore Algorithm**
- **Time:** O(n/m) best case - Sublinear!
- **Space:** O(m+σ)
- **Best for:** Natural language text, large documents
- **Features:** Bad character & good suffix rules, fastest in practice

### 4. [algorithms/rabin_karp.py](algorithms/rabin_karp.py)
**Rabin-Karp Algorithm**
- **Time:** O(m+n) average
- **Space:** O(1)
- **Best for:** Multiple pattern search, plagiarism detection
- **Features:** Rolling hash, multiple pattern capability

---

## 🛠️ Utilities

Located in `utils/` directory:

### [utils/visualizer.py](utils/visualizer.py)
- Step-by-step algorithm visualization
- Colored terminal output
- Match highlighting
- Comparison matrices
- Performance reports

### [utils/benchmark.py](utils/benchmark.py)
- Performance benchmarking
- Algorithm comparison
- Test case generation
- Statistical analysis
- Plotting capabilities

---

## 🧪 Testing

Located in `tests/` directory:

### [tests/test_algorithms.py](tests/test_algorithms.py)
**30+ Comprehensive Tests:**
- ✅ Basic functionality (7 tests)
- ✅ Edge cases (5 tests)
- ✅ Special characters & Unicode (5 tests)
- ✅ DNA sequences (3 tests)
- ✅ Consistency checks (3 tests)
- ✅ Performance tests (2 tests)
- ✅ Real-world scenarios (3 tests)
- ✅ Algorithm-specific tests (3+ tests)

**Run tests:**
```bash
python -m pytest tests/ -v
```

---

## 💡 Examples

Located in `examples/` directory:

### [examples/basic_usage.py](examples/basic_usage.py)
**6 Practical Examples:**
1. Simple pattern search
2. Algorithm comparison
3. DNA sequence matching
4. Multiple pattern search
5. KMP LPS array demonstration
6. Real-world text search

**Run examples:**
```bash
python examples/basic_usage.py
```

### [examples/benchmark_example.py](examples/benchmark_example.py)
**3 Benchmark Types:**
1. Simple benchmark
2. Advanced multi-case benchmark
3. Scaling test

**Run benchmarks:**
```bash
python examples/benchmark_example.py
```

---

## 🚀 Main Application

### [main.py](main.py)
The main entry point with multiple modes:

#### Interactive Mode (Recommended)
```bash
python main.py
```

#### Command Line Usage
```bash
# Search for pattern
python main.py --text "HELLO WORLD" --pattern "WORLD" --algorithm kmp

# Visualize step-by-step
python main.py --text "AABAABA" --pattern "AABA" --visualize --algorithm kmp

# Run demo
python main.py --demo

# Get algorithm info
python main.py --info kmp

# Run benchmark
python main.py --benchmark
python main.py --quick-benchmark
```

#### Available Commands
- `--text TEXT` - Text to search in
- `--pattern PATTERN` - Pattern to search for
- `--algorithm ALGO` - Algorithm to use (naive, kmp, boyer-moore, rabin-karp, all)
- `--visualize` - Show step-by-step execution
- `--benchmark` - Run comprehensive benchmark
- `--quick-benchmark` - Run quick benchmark
- `--info ALGO` - Show algorithm information
- `--demo` - Run quick demo
- `--help` - Show help message

---

## 📦 Installation & Setup

### [requirements.txt](requirements.txt)
**Dependencies:**
- `pytest>=7.4.0` - Testing framework
- `colorama>=0.4.6` - Colored terminal output
- `tabulate>=0.9.0` - Table formatting
- `matplotlib>=3.7.0` - Plotting
- `numpy>=1.24.0` - Numerical operations

**Install:**
```bash
pip install -r requirements.txt
```

---

## 📊 Quick Comparison Table

| Algorithm | Time (Best) | Time (Avg) | Time (Worst) | Space | Preprocessing |
|-----------|-------------|------------|--------------|-------|---------------|
| **Naive** | O(n) | O(mn) | O(mn) | O(1) | None |
| **KMP** | O(n) | O(n) | O(n) | O(m) | O(m) |
| **Boyer-Moore** | O(n/m) ⚡ | O(n) | O(mn) | O(m+σ) | O(m+σ) |
| **Rabin-Karp** | O(n) | O(n+m) | O(mn) | O(1) | O(m) |

**Legend:**
- n = text length
- m = pattern length  
- σ = alphabet size
- ⚡ = Sublinear (faster than reading entire text!)

---

## 🎓 Learning Path

### For Beginners
1. ✅ Read [QUICKSTART.md](QUICKSTART.md)
2. ✅ Run `python main.py --demo`
3. ✅ Try interactive mode: `python main.py`
4. ✅ Read algorithm info: `python main.py --info naive`
5. ✅ Run examples: `python examples/basic_usage.py`

### For Intermediate Users
1. ✅ Study algorithm implementations in `algorithms/`
2. ✅ Run visualizations with `--visualize` flag
3. ✅ Explore test cases in `tests/test_algorithms.py`
4. ✅ Run benchmarks: `python main.py --benchmark`
5. ✅ Try [examples/benchmark_example.py](examples/benchmark_example.py)

### For Advanced Users
1. ✅ Read [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)
2. ✅ Analyze benchmark results
3. ✅ Study preprocessing techniques (LPS array, bad char table, etc.)
4. ✅ Understand trade-offs between algorithms
5. ✅ Extend with new algorithms

---

## 🔧 Project Structure

```
Pattern Search Study Case/
│
├── 📄 Documentation
│   ├── GETTING_STARTED.txt      ← Start here! Visual guide
│   ├── QUICKSTART.md            ← 5-minute tutorial
│   ├── README.md                ← Full documentation
│   ├── PROJECT_SUMMARY.md       ← Technical details
│   └── INDEX.md                 ← This file
│
├── 🧮 algorithms/               ← Core implementations
│   ├── __init__.py
│   ├── naive.py                 ← Brute force
│   ├── kmp.py                   ← Knuth-Morris-Pratt
│   ├── boyer_moore.py           ← Boyer-Moore
│   └── rabin_karp.py            ← Rabin-Karp
│
├── 🛠️ utils/                    ← Helper tools
│   ├── __init__.py
│   ├── visualizer.py            ← Visualization tools
│   └── benchmark.py             ← Benchmarking tools
│
├── 🧪 tests/                    ← Test suite
│   ├── __init__.py
│   └── test_algorithms.py       ← 30+ tests
│
├── 💡 examples/                 ← Example scripts
│   ├── __init__.py
│   ├── basic_usage.py           ← 6 usage examples
│   └── benchmark_example.py     ← Benchmark examples
│
├── 🚀 main.py                   ← Main application
├── 📦 requirements.txt          ← Dependencies
└── .gitignore                   ← Git ignore rules
```

---

## 🎯 Use Cases

### Educational
- 📚 Learning string matching algorithms
- 🎓 Teaching algorithm design
- 📊 Understanding complexity analysis
- 🔬 Algorithm comparison studies

### Practical
- 🔍 Text search implementations
- 🧬 DNA sequence analysis
- 📝 Plagiarism detection
- 💻 Building search functionality

### Research
- 📈 Performance benchmarking
- 🧪 Algorithm testing
- 📊 Comparative analysis
- 🔬 Baseline implementations

---

## ✨ Key Features

### ✅ Comprehensive
- 4 major algorithms implemented
- 30+ test cases
- Multiple usage modes
- Extensive documentation

### ✅ Educational
- Step-by-step visualization
- Detailed explanations
- Interactive learning
- Real-world examples

### ✅ Practical
- Production-quality code
- Performance benchmarking
- Multiple interfaces (CLI, library)
- Flexible usage

### ✅ Well-Tested
- Comprehensive test suite
- Edge case coverage
- Consistency verification
- Performance validation

---

## 🚀 Quick Commands Reference

```bash
# Installation
pip install -r requirements.txt

# Interactive mode (recommended)
python main.py

# Quick demo
python main.py --demo

# Search
python main.py --text "TEXT" --pattern "PAT" --algorithm kmp

# Visualize
python main.py --text "TEXT" --pattern "PAT" --visualize --algorithm kmp

# Get info
python main.py --info kmp

# Benchmark
python main.py --quick-benchmark
python main.py --benchmark

# Examples
python examples/basic_usage.py
python examples/benchmark_example.py

# Tests
python -m pytest tests/ -v
```

---

## 📞 Need Help?

1. **First time?** → Read [GETTING_STARTED.txt](GETTING_STARTED.txt)
2. **Quick tutorial?** → Read [QUICKSTART.md](QUICKSTART.md)
3. **Full details?** → Read [README.md](README.md)
4. **Technical info?** → Read [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)
5. **Code examples?** → Check `examples/` directory
6. **Want to understand?** → Use `--visualize` flag
7. **Performance questions?** → Run `--benchmark`

---

## 🎉 Ready to Start!

**Recommended first command:**
```bash
python main.py
```

This launches the interactive mode where you can explore all features with a user-friendly menu.

---

**Happy Pattern Searching! 🔍**

