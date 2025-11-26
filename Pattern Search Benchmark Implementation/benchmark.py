import subprocess
import time
import os
import shutil
import matplotlib.pyplot as plt
import numpy as np

# Configuration
TEXT_SIZES = [1000, 5000, 10000, 50000, 100000]
PATTERN = "abc"
ITERATIONS = 5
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
    
    # Compile based on compiler type
    try:
        if compiler == "cl":  # MSVC
            cmd = [compiler, "/O2", f"/Fe:{exe_file}", cpp_file]
        else:  # g++ or clang++ - use static linking to avoid DLL issues on Windows
            cmd = [compiler, "-O2", "-static", "-o", exe_file, cpp_file]
        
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
        except Exception:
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

# ============== Main Benchmark ==============
def main():
    print("=" * 50)
    print("Pattern Search Benchmark: Python vs Java vs C++")
    print("=" * 50)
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
    print()
    
    # Run benchmarks
    results = {"Python": [], "Java": [], "C++": []}
    
    for size in TEXT_SIZES:
        print(f"Testing with text size: {size:,} characters...")
        text = generate_test_text(size)
        
        # Write input files for C++ and Java
        write_input_files(text, PATTERN)
        
        # Python
        py_time = benchmark_python(text, PATTERN, ITERATIONS)
        results["Python"].append(py_time)
        print(f"  Python: {py_time:.3f} ms")
        
        # Java
        if java_ready:
            java_time = benchmark_java(ITERATIONS)
            results["Java"].append(java_time)
            if java_time is not None:
                print(f"  Java:   {java_time:.3f} ms")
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
                print(f"  C++:    {cpp_time:.3f} ms")
            else:
                print(f"  C++:    Failed to run")
        else:
            results["C++"].append(None)
            print(f"  C++:    N/A")
        print()
    
    # Create graph
    create_graph(results)
    
    # Cleanup
    cleanup_files()

def create_graph(results):
    # Filter out languages with no results
    active_results = {k: v for k, v in results.items() if any(t is not None for t in v)}
    
    if not active_results:
        print("No benchmark results to graph!")
        return
    
    try:
        plt.style.use('seaborn-v0_8-darkgrid')
    except:
        plt.style.use('ggplot')  # Fallback style
    
    fig, ax = plt.subplots(figsize=(10, 6))
    
    x = np.arange(len(TEXT_SIZES))
    num_langs = len(active_results)
    width = 0.8 / num_langs
    
    colors = {'Python': '#3776ab', 'Java': '#f89820', 'C++': '#00599c'}
    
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
    ax.set_xlabel('Text Size (characters)', fontsize=12)
    ax.set_ylabel('Time (milliseconds)', fontsize=12)
    ax.set_title(f'Pattern Search Performance Comparison\n{tested_langs}', fontsize=14, fontweight='bold')
    ax.set_xticks(x)
    ax.set_xticklabels([f'{s:,}' for s in TEXT_SIZES])
    ax.legend(loc='upper left')
    
    plt.tight_layout()
    plt.savefig('benchmark_result.png', dpi=150, bbox_inches='tight')
    print("\nGraph saved as 'benchmark_result.png'")
    plt.show()

def cleanup_files():
    """Clean up temporary benchmark files"""
    script_dir = get_script_dir()
    files_to_remove = [
        "benchmark_cpp.cpp", "benchmark_cpp", "benchmark_cpp.exe",
        "BenchmarkJava.java", "BenchmarkJava.class",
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
