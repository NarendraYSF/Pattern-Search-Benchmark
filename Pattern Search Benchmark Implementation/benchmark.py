"""
Pattern Search Benchmark - Multi-Language Performance Comparison

Benchmarks naive pattern search algorithm across Python, C++, Java, JavaScript (Node.js), and Go.
All compiled languages are built with optimizations for fair comparison:
- C++: -O3 with static linking on Windows (or MSVC /O2)
- Go: Compiled to native binary (go build)
- Java: JIT-compiled bytecode
- JavaScript: V8 JIT engine
- Python: CPython interpreter

Measurements are taken inside each program to avoid subprocess overhead.
"""
import subprocess
import time
import os
import shutil
import matplotlib.pyplot as plt
import numpy as np

# Configuration
TEXT_SIZES = [1000, 5000, 10000, 50000, 100000]
PATTERN = "abc"
ITERATIONS = 10  # Increased for better statistical accuracy
def get_script_dir():
    return os.path.dirname(os.path.abspath(__file__))

def generate_test_text(size):
    """Generate random text for testing"""
    import random
    chars = "abcdefghijklmnopqrstuvwxyz"
    return ''.join(random.choice(chars) for _ in range(size))

def write_input_files(text, pattern):
    """Write text and pattern to files for C++ and Java to read"""
    script_dir = get_script_dir()
    with open(os.path.join(script_dir, "benchmark_input.txt"), "w", encoding="utf-8") as f:
        f.write(text)
    with open(os.path.join(script_dir, "benchmark_pattern.txt"), "w", encoding="utf-8") as f:
        f.write(pattern)

def find_cpp_compiler():
    """Find available C++ compiler"""
    compilers = ["g++", "clang++", "cl"]
    for compiler in compilers:
        if shutil.which(compiler):
            return compiler
    return None

def find_java():
    """Check if Java is available"""
    return shutil.which("javac") and shutil.which("java")

def find_nodejs():
    """Check if Node.js is available"""
    return shutil.which("node")

def find_go():
    """Check if Go is available"""
    return shutil.which("go")

# ============== Python Benchmark ==============
def python_search(text, pattern):
    matches = []
    for i in range(len(text) - len(pattern) + 1):
        if text[i:i + len(pattern)] == pattern:
            matches.append(i)
    return matches

def benchmark_python(text, pattern, iterations):
    times = []
    for _ in range(iterations):
        start = time.perf_counter()
        python_search(text, pattern)
        end = time.perf_counter()
        times.append((end - start) * 1000)  # Convert to ms
    return np.mean(times)

# ============== C++ Benchmark ==============
def create_cpp_benchmark():
    compiler = find_cpp_compiler()
    if not compiler:
        return False, "No C++ compiler found (g++, clang++, or cl)"
    
    # Get the script directory
    script_dir = os.path.dirname(os.path.abspath(__file__))
    cpp_file = os.path.join(script_dir, "benchmark_cpp.cpp")
    exe_file = os.path.join(script_dir, "benchmark_cpp.exe")
    
    # C++ code that reads from files instead of command line args
    cpp_code = '''
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <string>
#include <chrono>

std::string readFile(const std::string& filename) {
    std::ifstream file(filename);
    if (!file.is_open()) {
        std::cerr << "Cannot open file: " << filename << std::endl;
        return "";
    }
    std::stringstream buffer;
    buffer << file.rdbuf();
    return buffer.str();
}

std::vector<int> search(const std::string& text, const std::string& pattern) {
    std::vector<int> matches;
    if (pattern.empty() || text.length() < pattern.length()) return matches;
    for (size_t i = 0; i <= text.length() - pattern.length(); i++) {
        if (text.substr(i, pattern.length()) == pattern) {
            matches.push_back(i);
        }
    }
    return matches;
}

int main() {
    std::string text = readFile("benchmark_input.txt");
    std::string pattern = readFile("benchmark_pattern.txt");
    
    if (text.empty()) {
        std::cerr << "Text is empty" << std::endl;
        return 1;
    }
    
    auto start = std::chrono::high_resolution_clock::now();
    search(text, pattern);
    auto end = std::chrono::high_resolution_clock::now();
    
    auto duration = std::chrono::duration_cast<std::chrono::microseconds>(end - start);
    std::cout << duration.count() / 1000.0 << std::endl;
    return 0;
}
'''
    with open(cpp_file, "w") as f:
        f.write(cpp_code)
    
    # Compile based on compiler type with optimizations
    try:
        if compiler == "cl":  # MSVC
            cmd = [compiler, "/O2", f"/Fe:{exe_file}", cpp_file]
        else:  # g++ or clang++ - use static linking on Windows to avoid DLL issues
            if os.name == 'nt':  # Windows
                cmd = [compiler, "-O3", "-static", "-o", exe_file, cpp_file]
            else:  # Linux/Mac
                cmd = [compiler, "-O3", "-o", exe_file, cpp_file]
        
        result = subprocess.run(cmd, capture_output=True, text=True, cwd=script_dir)
        
        if result.returncode != 0:
            return False, f"Compile error: {result.stderr}"
        
        if not os.path.exists(exe_file):
            return False, "Executable not created"
            
        return True, compiler
    except Exception as e:
        return False, str(e)

def benchmark_cpp(iterations):
    times = []
    script_dir = os.path.dirname(os.path.abspath(__file__))
    exe_file = os.path.join(script_dir, "benchmark_cpp.exe")
    
    if not os.path.exists(exe_file):
        return None
    
    for _ in range(iterations):
        try:
            result = subprocess.run([exe_file], capture_output=True, text=True, timeout=60, cwd=script_dir)
            if result.returncode == 0 and result.stdout.strip():
                times.append(float(result.stdout.strip()))
            elif result.returncode != 0 and len(times) == 0:
                # Print error only on first failure for debugging
                print(f"\n  C++ Error: {result.stderr}", end="")
        except Exception as e:
            if len(times) == 0:
                print(f"\n  C++ Exception: {str(e)}", end="")
            pass
    return np.mean(times) if times else None

# ============== Java Benchmark ==============
def create_java_benchmark():
    if not find_java():
        return False, "Java not found (javac/java not in PATH)"
    
    script_dir = get_script_dir()
    java_file = os.path.join(script_dir, "BenchmarkJava.java")
    
    # Java code that reads from files instead of command line args
    java_code = '''
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;

public class BenchmarkJava {
    public static List<Integer> search(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (text.substring(i, i + pattern.length()).equals(pattern)) {
                matches.add(i);
            }
        }
        return matches;
    }
    
    public static void main(String[] args) {
        try {
            String text = new String(Files.readAllBytes(Paths.get("benchmark_input.txt")));
            String pattern = new String(Files.readAllBytes(Paths.get("benchmark_pattern.txt")));
            
            long start = System.nanoTime();
            search(text, pattern);
            long end = System.nanoTime();
            
            System.out.println((end - start) / 1_000_000.0);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
'''
    with open(java_file, "w") as f:
        f.write(java_code)
    
    # Compile
    try:
        result = subprocess.run(["javac", java_file], capture_output=True, text=True, cwd=script_dir)
        if result.returncode != 0:
            return False, f"Compile error: {result.stderr}"
        return True, "javac"
    except Exception as e:
        return False, str(e)

def benchmark_java(iterations):
    times = []
    script_dir = get_script_dir()
    for _ in range(iterations):
        try:
            result = subprocess.run(["java", "BenchmarkJava"], 
                                  capture_output=True, text=True, timeout=60, cwd=script_dir)
            if result.returncode == 0 and result.stdout.strip():
                times.append(float(result.stdout.strip()))
        except Exception:
            pass
    return np.mean(times) if times else None

# ============== JavaScript Benchmark ==============
def create_javascript_benchmark():
    if not find_nodejs():
        return False, "Node.js not found (node not in PATH)"
    
    script_dir = get_script_dir()
    js_file = os.path.join(script_dir, "benchmark.js")
    
    # JavaScript code that reads from files
    js_code = '''
const fs = require('fs');

function search(text, pattern) {
    const matches = [];
    for (let i = 0; i <= text.length - pattern.length; i++) {
        if (text.substring(i, i + pattern.length) === pattern) {
            matches.push(i);
        }
    }
    return matches;
}

try {
    const text = fs.readFileSync('benchmark_input.txt', 'utf8');
    const pattern = fs.readFileSync('benchmark_pattern.txt', 'utf8');
    
    const start = process.hrtime.bigint();
    search(text, pattern);
    const end = process.hrtime.bigint();
    
    const durationMs = Number(end - start) / 1_000_000.0;
    console.log(durationMs);
} catch (error) {
    console.error('Error:', error.message);
    process.exit(1);
}
'''
    with open(js_file, "w") as f:
        f.write(js_code)
    
    return True, "node"

def benchmark_javascript(iterations):
    times = []
    script_dir = get_script_dir()
    js_file = os.path.join(script_dir, "benchmark.js")
    
    if not os.path.exists(js_file):
        return None
    
    for _ in range(iterations):
        try:
            result = subprocess.run(["node", js_file], 
                                  capture_output=True, text=True, timeout=60, cwd=script_dir)
            if result.returncode == 0 and result.stdout.strip():
                times.append(float(result.stdout.strip()))
        except Exception:
            pass
    return np.mean(times) if times else None

# ============== Go Benchmark ==============
def create_go_benchmark():
    if not find_go():
        return False, "Go not found (go not in PATH)"
    
    script_dir = get_script_dir()
    go_file = os.path.join(script_dir, "benchmark_go.go")
    exe_file = os.path.join(script_dir, "benchmark_go.exe")
    
    # Go code that reads from files
    go_code = '''
package main

import (
    "fmt"
    "os"
    "time"
)

func search(text, pattern string) []int {
    matches := []int{}
    if len(pattern) == 0 || len(text) < len(pattern) {
        return matches
    }
    for i := 0; i <= len(text)-len(pattern); i++ {
        if text[i:i+len(pattern)] == pattern {
            matches = append(matches, i)
        }
    }
    return matches
}

func main() {
    textBytes, err := os.ReadFile("benchmark_input.txt")
    if err != nil {
        fmt.Fprintf(os.Stderr, "Error reading text file: %v\\n", err)
        os.Exit(1)
    }
    
    patternBytes, err := os.ReadFile("benchmark_pattern.txt")
    if err != nil {
        fmt.Fprintf(os.Stderr, "Error reading pattern file: %v\\n", err)
        os.Exit(1)
    }
    
    text := string(textBytes)
    pattern := string(patternBytes)
    
    start := time.Now()
    search(text, pattern)
    duration := time.Since(start)
    
    fmt.Println(duration.Seconds() * 1000.0)
}
'''
    with open(go_file, "w") as f:
        f.write(go_code)
    
    # Compile Go binary with optimizations
    try:
        result = subprocess.run(["go", "build", "-o", exe_file, go_file], 
                              capture_output=True, text=True, cwd=script_dir)
        if result.returncode != 0:
            return False, f"Compile error: {result.stderr}"
        
        if not os.path.exists(exe_file):
            return False, "Executable not created"
            
        return True, "go"
    except Exception as e:
        return False, str(e)

def benchmark_go(iterations):
    times = []
    script_dir = get_script_dir()
    exe_file = os.path.join(script_dir, "benchmark_go.exe")
    
    if not os.path.exists(exe_file):
        return None
    
    for _ in range(iterations):
        try:
            result = subprocess.run([exe_file], 
                                  capture_output=True, text=True, timeout=60, cwd=script_dir)
            if result.returncode == 0 and result.stdout.strip():
                times.append(float(result.stdout.strip()))
        except Exception:
            pass
    return np.mean(times) if times else None

# ============== Main Benchmark ==============
def main():
    print("=" * 60)
    print("Pattern Search Benchmark: Python vs Java vs C++ vs JavaScript vs Go")
    print("=" * 60)
    print(f"Pattern: '{PATTERN}'")
    print(f"Iterations per test: {ITERATIONS}")
    print()
    
    # Prepare compilers
    print("Checking C++ compiler...", end=" ")
    cpp_result = create_cpp_benchmark()
    cpp_ready = cpp_result[0] if isinstance(cpp_result, tuple) else cpp_result
    cpp_info = cpp_result[1] if isinstance(cpp_result, tuple) else ""
    if cpp_ready:
        print(f"OK (using {cpp_info})")
    else:
        print(f"SKIPPED - {cpp_info}")
    
    print("Checking Java...", end=" ")
    java_result = create_java_benchmark()
    java_ready = java_result[0] if isinstance(java_result, tuple) else java_result
    java_info = java_result[1] if isinstance(java_result, tuple) else ""
    if java_ready:
        print(f"OK (using {java_info})")
    else:
        print(f"SKIPPED - {java_info}")
    
    print("Checking JavaScript...", end=" ")
    js_result = create_javascript_benchmark()
    js_ready = js_result[0] if isinstance(js_result, tuple) else js_result
    js_info = js_result[1] if isinstance(js_result, tuple) else ""
    if js_ready:
        print(f"OK (using {js_info})")
    else:
        print(f"SKIPPED - {js_info}")
    
    print("Checking Go...", end=" ")
    go_result = create_go_benchmark()
    go_ready = go_result[0] if isinstance(go_result, tuple) else go_result
    go_info = go_result[1] if isinstance(go_result, tuple) else ""
    if go_ready:
        print(f"OK (using {go_info})")
    else:
        print(f"SKIPPED - {go_info}")
    print()
    
    # Run benchmarks
    results = {"Python": [], "Java": [], "C++": [], "JavaScript": [], "Go": []}
    
    for size in TEXT_SIZES:
        print(f"Testing with text size: {size:,} characters...")
        text = generate_test_text(size)
        
        # Write input files for C++ and Java
        write_input_files(text, PATTERN)
        
        # Python
        py_time = benchmark_python(text, PATTERN, ITERATIONS)
        results["Python"].append(py_time)
        print(f"  Python: {py_time:.4f} ms")
        
        # Java
        if java_ready:
            java_time = benchmark_java(ITERATIONS)
            results["Java"].append(java_time)
            if java_time is not None:
                print(f"  Java:   {java_time:.4f} ms")
            else:
                print(f"  Java:   Failed to run")
        else:
            results["Java"].append(None)
            print(f"  Java:   N/A")
        
        # C++
        if cpp_ready:
            cpp_time = benchmark_cpp(ITERATIONS)
            results["C++"].append(cpp_time)
            if cpp_time is not None:
                print(f"  C++:    {cpp_time:.4f} ms")
            else:
                print(f"  C++:    Failed to run")
        else:
            results["C++"].append(None)
            print(f"  C++:    N/A")
        
        # JavaScript
        if js_ready:
            js_time = benchmark_javascript(ITERATIONS)
            results["JavaScript"].append(js_time)
            if js_time is not None:
                print(f"  JavaScript: {js_time:.4f} ms")
            else:
                print(f"  JavaScript: Failed to run")
        else:
            results["JavaScript"].append(None)
            print(f"  JavaScript: N/A")
        
        # Go
        if go_ready:
            go_time = benchmark_go(ITERATIONS)
            results["Go"].append(go_time)
            if go_time is not None:
                print(f"  Go:     {go_time:.4f} ms")
            else:
                print(f"  Go:     Failed to run")
        else:
            results["Go"].append(None)
            print(f"  Go:     N/A")
        print()
    
    # Create graphs
    create_bar_graph(results)
    create_line_graph(results)
    create_speedup_graph(results)
    create_combined_graph(results)
    
    # Cleanup
    cleanup_files()

def get_active_results(results):
    """Filter out languages with no results"""
    return {k: v for k, v in results.items() if any(t is not None for t in v)}

def get_colors():
    """Return color scheme for languages"""
    return {
        'Python': '#3776ab', 
        'Java': '#f89820', 
        'C++': '#00599c',
        'JavaScript': '#f7df1e',
        'Go': '#00add8'
    }

def create_bar_graph(results):
    """Create traditional bar chart comparison"""
    active_results = get_active_results(results)
    
    if not active_results:
        print("No benchmark results to graph!")
        return
    
    try:
        plt.style.use('seaborn-v0_8-darkgrid')
    except:
        plt.style.use('ggplot')
    
    fig, ax = plt.subplots(figsize=(12, 7))
    
    x = np.arange(len(TEXT_SIZES))
    num_langs = len(active_results)
    width = 0.8 / num_langs
    
    colors = get_colors()
    
    for i, (lang, times) in enumerate(active_results.items()):
        valid_times = [t if t is not None else 0 for t in times]
        offset = (i - num_langs/2 + 0.5) * width
        bars = ax.bar(x + offset, valid_times, width, label=lang, color=colors.get(lang, '#888888'))
        
        # Add value labels on bars
        for bar, time_val in zip(bars, times):
            if time_val is not None and time_val > 0:
                height = bar.get_height()
                ax.annotate(f'{time_val:.2f}',
                          xy=(bar.get_x() + bar.get_width() / 2, height),
                          xytext=(0, 3),
                          textcoords="offset points",
                          ha='center', va='bottom', fontsize=8)
    
    tested_langs = " vs ".join(active_results.keys())
    ax.set_xlabel('Text Size (characters)', fontsize=12, fontweight='bold')
    ax.set_ylabel('Time (milliseconds)', fontsize=12, fontweight='bold')
    ax.set_title(f'Pattern Search Performance - Bar Chart\n{tested_langs}', fontsize=14, fontweight='bold')
    ax.set_xticks(x)
    ax.set_xticklabels([f'{s:,}' for s in TEXT_SIZES])
    ax.legend(loc='upper left', fontsize=10)
    ax.grid(True, alpha=0.3)
    
    plt.tight_layout()
    plt.savefig('benchmark_bar_chart.png', dpi=150, bbox_inches='tight')
    print("\n📊 Bar chart saved as 'benchmark_bar_chart.png'")
    plt.close()

def create_line_graph(results):
    """Create line graph showing performance trends"""
    active_results = get_active_results(results)
    
    if not active_results:
        return
    
    try:
        plt.style.use('seaborn-v0_8-darkgrid')
    except:
        plt.style.use('ggplot')
    
    fig, ax = plt.subplots(figsize=(12, 7))
    
    colors = get_colors()
    markers = ['o', 's', '^', 'D', 'v']
    
    for i, (lang, times) in enumerate(active_results.items()):
        valid_times = [t if t is not None else 0 for t in times]
        ax.plot(TEXT_SIZES, valid_times, 
               marker=markers[i % len(markers)], 
               linewidth=2.5, 
               markersize=8,
               label=lang, 
               color=colors.get(lang, '#888888'))
    
    tested_langs = " vs ".join(active_results.keys())
    ax.set_xlabel('Text Size (characters)', fontsize=12, fontweight='bold')
    ax.set_ylabel('Time (milliseconds)', fontsize=12, fontweight='bold')
    ax.set_title(f'Pattern Search Performance Trends - Line Chart\n{tested_langs}', fontsize=14, fontweight='bold')
    ax.legend(loc='upper left', fontsize=10)
    ax.grid(True, alpha=0.3)
    
    # Format x-axis
    ax.set_xticklabels([f'{s:,}' for s in TEXT_SIZES])
    
    plt.tight_layout()
    plt.savefig('benchmark_line_chart.png', dpi=150, bbox_inches='tight')
    print("📈 Line chart saved as 'benchmark_line_chart.png'")
    plt.close()

def create_speedup_graph(results):
    """Create speedup comparison relative to Python"""
    active_results = get_active_results(results)
    
    if not active_results or 'Python' not in active_results:
        return
    
    try:
        plt.style.use('seaborn-v0_8-darkgrid')
    except:
        plt.style.use('ggplot')
    
    fig, ax = plt.subplots(figsize=(12, 7))
    
    python_times = active_results['Python']
    colors = get_colors()
    
    x = np.arange(len(TEXT_SIZES))
    width = 0.15
    
    # Calculate speedup for each language
    speedups = {}
    for lang, times in active_results.items():
        if lang != 'Python':
            speedup = []
            for i, t in enumerate(times):
                if t is not None and python_times[i] is not None and t > 0:
                    speedup.append(python_times[i] / t)
                else:
                    speedup.append(0)
            speedups[lang] = speedup
    
    # Plot bars
    for i, (lang, speedup_vals) in enumerate(speedups.items()):
        offset = (i - len(speedups)/2 + 0.5) * width
        bars = ax.bar(x + offset, speedup_vals, width, label=lang, color=colors.get(lang, '#888888'))
        
        # Add value labels
        for bar, val in zip(bars, speedup_vals):
            if val > 0:
                height = bar.get_height()
                ax.annotate(f'{val:.1f}x',
                          xy=(bar.get_x() + bar.get_width() / 2, height),
                          xytext=(0, 3),
                          textcoords="offset points",
                          ha='center', va='bottom', fontsize=8)
    
    ax.axhline(y=1, color='red', linestyle='--', linewidth=1.5, alpha=0.7, label='Python baseline')
    
    tested_langs = " vs ".join(speedups.keys())
    ax.set_xlabel('Text Size (characters)', fontsize=12, fontweight='bold')
    ax.set_ylabel('Speedup (relative to Python)', fontsize=12, fontweight='bold')
    ax.set_title(f'Performance Speedup vs Python\n{tested_langs}', fontsize=14, fontweight='bold')
    ax.set_xticks(x)
    ax.set_xticklabels([f'{s:,}' for s in TEXT_SIZES])
    ax.legend(loc='upper left', fontsize=10)
    ax.grid(True, alpha=0.3)
    
    plt.tight_layout()
    plt.savefig('benchmark_speedup.png', dpi=150, bbox_inches='tight')
    print("⚡ Speedup chart saved as 'benchmark_speedup.png'")
    plt.close()

def create_combined_graph(results):
    """Create a combined view with multiple subplots"""
    active_results = get_active_results(results)
    
    if not active_results:
        return
    
    try:
        plt.style.use('seaborn-v0_8-darkgrid')
    except:
        plt.style.use('ggplot')
    
    fig = plt.figure(figsize=(16, 10))
    colors = get_colors()
    
    # Subplot 1: Bar Chart
    ax1 = plt.subplot(2, 2, 1)
    x = np.arange(len(TEXT_SIZES))
    num_langs = len(active_results)
    width = 0.8 / num_langs
    
    for i, (lang, times) in enumerate(active_results.items()):
        valid_times = [t if t is not None else 0 for t in times]
        offset = (i - num_langs/2 + 0.5) * width
        ax1.bar(x + offset, valid_times, width, label=lang, color=colors.get(lang, '#888888'))
    
    ax1.set_xlabel('Text Size', fontsize=10)
    ax1.set_ylabel('Time (ms)', fontsize=10)
    ax1.set_title('Bar Comparison', fontsize=11, fontweight='bold')
    ax1.set_xticks(x)
    ax1.set_xticklabels([f'{s//1000}K' for s in TEXT_SIZES], fontsize=8)
    ax1.legend(fontsize=8)
    ax1.grid(True, alpha=0.3)
    
    # Subplot 2: Line Chart
    ax2 = plt.subplot(2, 2, 2)
    markers = ['o', 's', '^', 'D', 'v']
    
    for i, (lang, times) in enumerate(active_results.items()):
        valid_times = [t if t is not None else 0 for t in times]
        ax2.plot(TEXT_SIZES, valid_times, 
                marker=markers[i % len(markers)], 
                linewidth=2,
                markersize=6,
                label=lang, 
                color=colors.get(lang, '#888888'))
    
    ax2.set_xlabel('Text Size', fontsize=10)
    ax2.set_ylabel('Time (ms)', fontsize=10)
    ax2.set_title('Performance Trends', fontsize=11, fontweight='bold')
    ax2.legend(fontsize=8)
    ax2.grid(True, alpha=0.3)
    
    # Subplot 3: Log Scale
    ax3 = plt.subplot(2, 2, 3)
    
    for i, (lang, times) in enumerate(active_results.items()):
        valid_times = [t if t is not None and t > 0 else 0.001 for t in times]
        ax3.plot(TEXT_SIZES, valid_times, 
                marker=markers[i % len(markers)], 
                linewidth=2,
                markersize=6,
                label=lang, 
                color=colors.get(lang, '#888888'))
    
    ax3.set_yscale('log')
    ax3.set_xlabel('Text Size', fontsize=10)
    ax3.set_ylabel('Time (ms) - Log Scale', fontsize=10)
    ax3.set_title('Performance (Logarithmic Scale)', fontsize=11, fontweight='bold')
    ax3.legend(fontsize=8)
    ax3.grid(True, alpha=0.3, which='both')
    
    # Subplot 4: Speedup vs Python
    ax4 = plt.subplot(2, 2, 4)
    
    if 'Python' in active_results:
        python_times = active_results['Python']
        markers_used = []
        
        for i, (lang, times) in enumerate(active_results.items()):
            if lang != 'Python':
                speedup = []
                for j, t in enumerate(times):
                    if t is not None and python_times[j] is not None and t > 0:
                        speedup.append(python_times[j] / t)
                    else:
                        speedup.append(0)
                
                ax4.plot(TEXT_SIZES, speedup,
                        marker=markers[i % len(markers)],
                        linewidth=2,
                        markersize=6,
                        label=lang,
                        color=colors.get(lang, '#888888'))
        
        ax4.axhline(y=1, color='red', linestyle='--', linewidth=1, alpha=0.7)
    
    ax4.set_xlabel('Text Size', fontsize=10)
    ax4.set_ylabel('Speedup vs Python', fontsize=10)
    ax4.set_title('Speedup Comparison', fontsize=11, fontweight='bold')
    ax4.legend(fontsize=8)
    ax4.grid(True, alpha=0.3)
    
    tested_langs = " vs ".join(active_results.keys())
    fig.suptitle(f'Pattern Search Benchmark - Complete Analysis\n{tested_langs}', 
                fontsize=14, fontweight='bold', y=0.995)
    
    plt.tight_layout(rect=[0, 0, 1, 0.98])
    plt.savefig('benchmark_combined.png', dpi=150, bbox_inches='tight')
    print("📊 Combined analysis saved as 'benchmark_combined.png'")
    plt.close()

def cleanup_files():
    """Clean up temporary benchmark files"""
    script_dir = get_script_dir()
    files_to_remove = [
        "benchmark_cpp.cpp", "benchmark_cpp", "benchmark_cpp.exe",
        "BenchmarkJava.java", "BenchmarkJava.class",
        "benchmark.js", "benchmark_go.go", "benchmark_go.exe", "benchmark_go",
        "benchmark_input.txt", "benchmark_pattern.txt"
    ]
    for f in files_to_remove:
        filepath = os.path.join(script_dir, f)
        if os.path.exists(filepath):
            try:
                os.remove(filepath)
            except:
                pass

if __name__ == "__main__":
    main()
