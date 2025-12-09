package com.islamic.study.utils;

import com.islamic.study.models.CodeSnippet;
import java.util.*;

/**
 * Repository of code snippets for algorithms and data structures
 * Provides pseudocode and implementations in Java, Python, C++
 */
public class CodeSnippetsRepository {
    
    private static final Map<String, CodeSnippet> SNIPPETS = new LinkedHashMap<>();
    
    static {
        initializeAlgorithms();
        initializeDataStructures();
    }
    
    private static void initializeAlgorithms() {
        // === NAIVE ALGORITHM ===
        CodeSnippet naive = new CodeSnippet("Naive", "algorithm", 
            "Brute force pattern matching", "Time: O(n*m), Space: O(1)");
        
        naive.addCode("pseudocode", 
            "function naiveSearch(text, pattern):\n" +
            "    n = length(text)\n" +
            "    m = length(pattern)\n" +
            "    \n" +
            "    for i from 0 to n-m:\n" +
            "        j = 0\n" +
            "        while j < m AND text[i+j] == pattern[j]:\n" +
            "            j = j + 1\n" +
            "        \n" +
            "        if j == m:\n" +
            "            print \"Pattern found at position\", i\n" +
            "    \n" +
            "    return matches");
        
        naive.addCode("java",
            "public List<Integer> naiveSearch(String text, String pattern) {\n" +
            "    List<Integer> matches = new ArrayList<>();\n" +
            "    int n = text.length();\n" +
            "    int m = pattern.length();\n" +
            "    \n" +
            "    for (int i = 0; i <= n - m; i++) {\n" +
            "        int j;\n" +
            "        for (j = 0; j < m; j++) {\n" +
            "            if (text.charAt(i + j) != pattern.charAt(j)) {\n" +
            "                break;\n" +
            "            }\n" +
            "        }\n" +
            "        \n" +
            "        if (j == m) {\n" +
            "            matches.add(i);\n" +
            "        }\n" +
            "    }\n" +
            "    \n" +
            "    return matches;\n" +
            "}");
        
        naive.addCode("python",
            "def naive_search(text, pattern):\n" +
            "    matches = []\n" +
            "    n = len(text)\n" +
            "    m = len(pattern)\n" +
            "    \n" +
            "    for i in range(n - m + 1):\n" +
            "        j = 0\n" +
            "        while j < m and text[i + j] == pattern[j]:\n" +
            "            j += 1\n" +
            "        \n" +
            "        if j == m:\n" +
            "            matches.append(i)\n" +
            "    \n" +
            "    return matches");
        
        naive.addCode("cpp",
            "vector<int> naiveSearch(string text, string pattern) {\n" +
            "    vector<int> matches;\n" +
            "    int n = text.length();\n" +
            "    int m = pattern.length();\n" +
            "    \n" +
            "    for (int i = 0; i <= n - m; i++) {\n" +
            "        int j;\n" +
            "        for (j = 0; j < m; j++) {\n" +
            "            if (text[i + j] != pattern[j]) {\n" +
            "                break;\n" +
            "            }\n" +
            "        }\n" +
            "        \n" +
            "        if (j == m) {\n" +
            "            matches.push_back(i);\n" +
            "        }\n" +
            "    }\n" +
            "    \n" +
            "    return matches;\n" +
            "}");
        
        SNIPPETS.put("naive", naive);
        
        // === KMP ALGORITHM ===
        CodeSnippet kmp = new CodeSnippet("KMP", "algorithm",
            "Knuth-Morris-Pratt with LPS array", "Time: O(n+m), Space: O(m)");
        
        kmp.addCode("pseudocode",
            "function KMP(text, pattern):\n" +
            "    // Build LPS array\n" +
            "    lps = computeLPS(pattern)\n" +
            "    \n" +
            "    i = 0  // text index\n" +
            "    j = 0  // pattern index\n" +
            "    \n" +
            "    while i < length(text):\n" +
            "        if text[i] == pattern[j]:\n" +
            "            i++, j++\n" +
            "        \n" +
            "        if j == length(pattern):\n" +
            "            print \"Found at\", i - j\n" +
            "            j = lps[j - 1]  // Use LPS to skip\n" +
            "        \n" +
            "        else if text[i] != pattern[j]:\n" +
            "            if j != 0:\n" +
            "                j = lps[j - 1]  // Smart skip!\n" +
            "            else:\n" +
            "                i++\n" +
            "\n" +
            "function computeLPS(pattern):\n" +
            "    lps = array of zeros\n" +
            "    len = 0, i = 1\n" +
            "    \n" +
            "    while i < length(pattern):\n" +
            "        if pattern[i] == pattern[len]:\n" +
            "            len++\n" +
            "            lps[i] = len\n" +
            "            i++\n" +
            "        else if len != 0:\n" +
            "            len = lps[len - 1]\n" +
            "        else:\n" +
            "            lps[i] = 0\n" +
            "            i++");
        
        kmp.addCode("java",
            "public List<Integer> KMP(String text, String pattern) {\n" +
            "    List<Integer> matches = new ArrayList<>();\n" +
            "    int[] lps = computeLPS(pattern);\n" +
            "    \n" +
            "    int i = 0, j = 0;\n" +
            "    while (i < text.length()) {\n" +
            "        if (text.charAt(i) == pattern.charAt(j)) {\n" +
            "            i++; j++;\n" +
            "        }\n" +
            "        \n" +
            "        if (j == pattern.length()) {\n" +
            "            matches.add(i - j);\n" +
            "            j = lps[j - 1];\n" +
            "        } else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {\n" +
            "            if (j != 0) {\n" +
            "                j = lps[j - 1];\n" +
            "            } else {\n" +
            "                i++;\n" +
            "            }\n" +
            "        }\n" +
            "    }\n" +
            "    return matches;\n" +
            "}\n\n" +
            "private int[] computeLPS(String pattern) {\n" +
            "    int[] lps = new int[pattern.length()];\n" +
            "    int len = 0, i = 1;\n" +
            "    \n" +
            "    while (i < pattern.length()) {\n" +
            "        if (pattern.charAt(i) == pattern.charAt(len)) {\n" +
            "            len++;\n" +
            "            lps[i] = len;\n" +
            "            i++;\n" +
            "        } else if (len != 0) {\n" +
            "            len = lps[len - 1];\n" +
            "        } else {\n" +
            "            lps[i] = 0;\n" +
            "            i++;\n" +
            "        }\n" +
            "    }\n" +
            "    return lps;\n" +
            "}");
        
        kmp.addCode("python",
            "def kmp_search(text, pattern):\n" +
            "    matches = []\n" +
            "    lps = compute_lps(pattern)\n" +
            "    \n" +
            "    i = j = 0\n" +
            "    while i < len(text):\n" +
            "        if text[i] == pattern[j]:\n" +
            "            i += 1\n" +
            "            j += 1\n" +
            "        \n" +
            "        if j == len(pattern):\n" +
            "            matches.append(i - j)\n" +
            "            j = lps[j - 1]\n" +
            "        elif i < len(text) and text[i] != pattern[j]:\n" +
            "            if j != 0:\n" +
            "                j = lps[j - 1]\n" +
            "            else:\n" +
            "                i += 1\n" +
            "    \n" +
            "    return matches\n\n" +
            "def compute_lps(pattern):\n" +
            "    lps = [0] * len(pattern)\n" +
            "    length = 0\n" +
            "    i = 1\n" +
            "    \n" +
            "    while i < len(pattern):\n" +
            "        if pattern[i] == pattern[length]:\n" +
            "            length += 1\n" +
            "            lps[i] = length\n" +
            "            i += 1\n" +
            "        elif length != 0:\n" +
            "            length = lps[length - 1]\n" +
            "        else:\n" +
            "            lps[i] = 0\n" +
            "            i += 1\n" +
            "    \n" +
            "    return lps");
        
        kmp.addCode("cpp",
            "vector<int> KMP(string text, string pattern) {\n" +
            "    vector<int> matches;\n" +
            "    vector<int> lps = computeLPS(pattern);\n" +
            "    \n" +
            "    int i = 0, j = 0;\n" +
            "    while (i < text.length()) {\n" +
            "        if (text[i] == pattern[j]) {\n" +
            "            i++; j++;\n" +
            "        }\n" +
            "        \n" +
            "        if (j == pattern.length()) {\n" +
            "            matches.push_back(i - j);\n" +
            "            j = lps[j - 1];\n" +
            "        } else if (i < text.length() && text[i] != pattern[j]) {\n" +
            "            if (j != 0) {\n" +
            "                j = lps[j - 1];\n" +
            "            } else {\n" +
            "                i++;\n" +
            "            }\n" +
            "        }\n" +
            "    }\n" +
            "    return matches;\n" +
            "}\n\n" +
            "vector<int> computeLPS(string pattern) {\n" +
            "    vector<int> lps(pattern.length(), 0);\n" +
            "    int len = 0, i = 1;\n" +
            "    \n" +
            "    while (i < pattern.length()) {\n" +
            "        if (pattern[i] == pattern[len]) {\n" +
            "            len++;\n" +
            "            lps[i] = len;\n" +
            "            i++;\n" +
            "        } else if (len != 0) {\n" +
            "            len = lps[len - 1];\n" +
            "        } else {\n" +
            "            lps[i] = 0;\n" +
            "            i++;\n" +
            "        }\n" +
            "    }\n" +
            "    return lps;\n" +
            "}");
        
        SNIPPETS.put("kmp", kmp);
        
        // === BOYER-MOORE ALGORITHM ===
        CodeSnippet boyerMoore = new CodeSnippet("Boyer-Moore", "algorithm",
            "Boyer-Moore with bad character rule", "Time: O(n/m) best, Space: O(k)");
        
        boyerMoore.addCode("pseudocode",
            "function boyerMoore(text, pattern):\n" +
            "    // Build bad character table\n" +
            "    badChar = buildBadCharTable(pattern)\n" +
            "    \n" +
            "    shift = 0\n" +
            "    while shift <= length(text) - length(pattern):\n" +
            "        j = length(pattern) - 1  // Compare from RIGHT\n" +
            "        \n" +
            "        while j >= 0 AND pattern[j] == text[shift + j]:\n" +
            "            j--\n" +
            "        \n" +
            "        if j < 0:\n" +
            "            print \"Found at\", shift\n" +
            "            shift += 1\n" +
            "        else:\n" +
            "            // Use bad character rule\n" +
            "            shift += max(1, j - badChar[text[shift + j]])\n");
        
        boyerMoore.addCode("java",
            "public List<Integer> boyerMoore(String text, String pattern) {\n" +
            "    List<Integer> matches = new ArrayList<>();\n" +
            "    Map<Character, Integer> badChar = buildBadCharTable(pattern);\n" +
            "    \n" +
            "    int shift = 0;\n" +
            "    while (shift <= text.length() - pattern.length()) {\n" +
            "        int j = pattern.length() - 1;\n" +
            "        \n" +
            "        while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {\n" +
            "            j--;\n" +
            "        }\n" +
            "        \n" +
            "        if (j < 0) {\n" +
            "            matches.add(shift);\n" +
            "            shift++;\n" +
            "        } else {\n" +
            "            shift += Math.max(1, j - badChar.getOrDefault(text.charAt(shift + j), -1));\n" +
            "        }\n" +
            "    }\n" +
            "    return matches;\n" +
            "}");
        
        boyerMoore.addCode("python",
            "def boyer_moore(text, pattern):\n" +
            "    matches = []\n" +
            "    bad_char = build_bad_char_table(pattern)\n" +
            "    \n" +
            "    shift = 0\n" +
            "    while shift <= len(text) - len(pattern):\n" +
            "        j = len(pattern) - 1\n" +
            "        \n" +
            "        while j >= 0 and pattern[j] == text[shift + j]:\n" +
            "            j -= 1\n" +
            "        \n" +
            "        if j < 0:\n" +
            "            matches.append(shift)\n" +
            "            shift += 1\n" +
            "        else:\n" +
            "            shift += max(1, j - bad_char.get(text[shift + j], -1))\n" +
            "    \n" +
            "    return matches");
        
        boyerMoore.addCode("cpp",
            "vector<int> boyerMoore(string text, string pattern) {\n" +
            "    vector<int> matches;\n" +
            "    unordered_map<char, int> badChar = buildBadCharTable(pattern);\n" +
            "    \n" +
            "    int shift = 0;\n" +
            "    while (shift <= text.length() - pattern.length()) {\n" +
            "        int j = pattern.length() - 1;\n" +
            "        \n" +
            "        while (j >= 0 && pattern[j] == text[shift + j]) {\n" +
            "            j--;\n" +
            "        }\n" +
            "        \n" +
            "        if (j < 0) {\n" +
            "            matches.push_back(shift);\n" +
            "            shift++;\n" +
            "        } else {\n" +
            "            shift += max(1, j - (badChar.count(text[shift + j]) ? badChar[text[shift + j]] : -1));\n" +
            "        }\n" +
            "    }\n" +
            "    return matches;\n" +
            "}");
        
        SNIPPETS.put("boyer-moore", boyerMoore);
    }
    
    private static void initializeDataStructures() {
        // === STACK ===
        CodeSnippet stack = new CodeSnippet("Stack", "datastructure",
            "LIFO (Last In First Out)", "Push/Pop/Peek: O(1)");
        
        stack.addCode("pseudocode",
            "class Stack:\n" +
            "    items = []\n" +
            "    \n" +
            "    function push(item):\n" +
            "        items.append(item)  // O(1)\n" +
            "    \n" +
            "    function pop():\n" +
            "        if isEmpty():\n" +
            "            return null\n" +
            "        return items.removeLast()  // O(1)\n" +
            "    \n" +
            "    function peek():\n" +
            "        if isEmpty():\n" +
            "            return null\n" +
            "        return items.last()  // O(1)\n" +
            "    \n" +
            "    function isEmpty():\n" +
            "        return items.length == 0");
        
        stack.addCode("java",
            "public class Stack<T> {\n" +
            "    private List<T> items = new ArrayList<>();\n" +
            "    \n" +
            "    public void push(T item) {\n" +
            "        items.add(item);\n" +
            "    }\n" +
            "    \n" +
            "    public T pop() {\n" +
            "        if (isEmpty()) return null;\n" +
            "        return items.remove(items.size() - 1);\n" +
            "    }\n" +
            "    \n" +
            "    public T peek() {\n" +
            "        if (isEmpty()) return null;\n" +
            "        return items.get(items.size() - 1);\n" +
            "    }\n" +
            "    \n" +
            "    public boolean isEmpty() {\n" +
            "        return items.isEmpty();\n" +
            "    }\n" +
            "}");
        
        stack.addCode("python",
            "class Stack:\n" +
            "    def __init__(self):\n" +
            "        self.items = []\n" +
            "    \n" +
            "    def push(self, item):\n" +
            "        self.items.append(item)\n" +
            "    \n" +
            "    def pop(self):\n" +
            "        if self.is_empty():\n" +
            "            return None\n" +
            "        return self.items.pop()\n" +
            "    \n" +
            "    def peek(self):\n" +
            "        if self.is_empty():\n" +
            "            return None\n" +
            "        return self.items[-1]\n" +
            "    \n" +
            "    def is_empty(self):\n" +
            "        return len(self.items) == 0");
        
        stack.addCode("cpp",
            "template <typename T>\n" +
            "class Stack {\n" +
            "private:\n" +
            "    vector<T> items;\n" +
            "    \n" +
            "public:\n" +
            "    void push(T item) {\n" +
            "        items.push_back(item);\n" +
            "    }\n" +
            "    \n" +
            "    T pop() {\n" +
            "        if (isEmpty()) throw runtime_error(\"Stack empty\");\n" +
            "        T item = items.back();\n" +
            "        items.pop_back();\n" +
            "        return item;\n" +
            "    }\n" +
            "    \n" +
            "    T peek() {\n" +
            "        if (isEmpty()) throw runtime_error(\"Stack empty\");\n" +
            "        return items.back();\n" +
            "    }\n" +
            "    \n" +
            "    bool isEmpty() {\n" +
            "        return items.empty();\n" +
            "    }\n" +
            "};");
        
        SNIPPETS.put("stack", stack);
        
        // === QUEUE ===
        CodeSnippet queue = new CodeSnippet("Queue", "datastructure",
            "FIFO (First In First Out)", "Enqueue/Dequeue: O(1)");
        
        queue.addCode("pseudocode",
            "class Queue:\n" +
            "    items = []\n" +
            "    \n" +
            "    function enqueue(item):\n" +
            "        items.append(item)  // Add to end, O(1)\n" +
            "    \n" +
            "    function dequeue():\n" +
            "        if isEmpty():\n" +
            "            return null\n" +
            "        return items.removeFirst()  // Remove from front, O(1)\n" +
            "    \n" +
            "    function peek():\n" +
            "        if isEmpty():\n" +
            "            return null\n" +
            "        return items.first()");
        
        queue.addCode("java",
            "public class Queue<T> {\n" +
            "    private LinkedList<T> items = new LinkedList<>();\n" +
            "    \n" +
            "    public void enqueue(T item) {\n" +
            "        items.addLast(item);\n" +
            "    }\n" +
            "    \n" +
            "    public T dequeue() {\n" +
            "        if (isEmpty()) return null;\n" +
            "        return items.removeFirst();\n" +
            "    }\n" +
            "    \n" +
            "    public T peek() {\n" +
            "        if (isEmpty()) return null;\n" +
            "        return items.getFirst();\n" +
            "    }\n" +
            "    \n" +
            "    public boolean isEmpty() {\n" +
            "        return items.isEmpty();\n" +
            "    }\n" +
            "}");
        
        queue.addCode("python",
            "from collections import deque\n\n" +
            "class Queue:\n" +
            "    def __init__(self):\n" +
            "        self.items = deque()\n" +
            "    \n" +
            "    def enqueue(self, item):\n" +
            "        self.items.append(item)\n" +
            "    \n" +
            "    def dequeue(self):\n" +
            "        if self.is_empty():\n" +
            "            return None\n" +
            "        return self.items.popleft()\n" +
            "    \n" +
            "    def peek(self):\n" +
            "        if self.is_empty():\n" +
            "            return None\n" +
            "        return self.items[0]\n" +
            "    \n" +
            "    def is_empty(self):\n" +
            "        return len(self.items) == 0");
        
        queue.addCode("cpp",
            "template <typename T>\n" +
            "class Queue {\n" +
            "private:\n" +
            "    deque<T> items;\n" +
            "    \n" +
            "public:\n" +
            "    void enqueue(T item) {\n" +
            "        items.push_back(item);\n" +
            "    }\n" +
            "    \n" +
            "    T dequeue() {\n" +
            "        if (isEmpty()) throw runtime_error(\"Queue empty\");\n" +
            "        T item = items.front();\n" +
            "        items.pop_front();\n" +
            "        return item;\n" +
            "    }\n" +
            "    \n" +
            "    T peek() {\n" +
            "        if (isEmpty()) throw runtime_error(\"Queue empty\");\n" +
            "        return items.front();\n" +
            "    }\n" +
            "    \n" +
            "    bool isEmpty() {\n" +
            "        return items.empty();\n" +
            "    }\n" +
            "};");
        
        SNIPPETS.put("queue", queue);
        
        // === HASHMAP ===
        CodeSnippet hashmap = new CodeSnippet("HashMap", "datastructure",
            "Key-value pairs with O(1) lookup", "Insert/Search/Delete: O(1) average");
        
        hashmap.addCode("pseudocode",
            "class HashMap:\n" +
            "    buckets = array of linked lists\n" +
            "    size = 0\n" +
            "    \n" +
            "    function put(key, value):\n" +
            "        index = hash(key) % buckets.length\n" +
            "        bucket = buckets[index]\n" +
            "        \n" +
            "        // Check if key exists\n" +
            "        for each entry in bucket:\n" +
            "            if entry.key == key:\n" +
            "                entry.value = value\n" +
            "                return\n" +
            "        \n" +
            "        // Add new entry\n" +
            "        bucket.add(key, value)\n" +
            "        size++\n" +
            "    \n" +
            "    function get(key):\n" +
            "        index = hash(key) % buckets.length\n" +
            "        bucket = buckets[index]\n" +
            "        \n" +
            "        for each entry in bucket:\n" +
            "            if entry.key == key:\n" +
            "                return entry.value\n" +
            "        \n" +
            "        return null");
        
        hashmap.addCode("java",
            "public class HashMap<K, V> {\n" +
            "    private LinkedList<Entry<K, V>>[] buckets;\n" +
            "    private int size;\n" +
            "    \n" +
            "    public void put(K key, V value) {\n" +
            "        int index = Math.abs(key.hashCode() % buckets.length);\n" +
            "        LinkedList<Entry<K, V>> bucket = buckets[index];\n" +
            "        \n" +
            "        for (Entry<K, V> entry : bucket) {\n" +
            "            if (entry.key.equals(key)) {\n" +
            "                entry.value = value;\n" +
            "                return;\n" +
            "            }\n" +
            "        }\n" +
            "        \n" +
            "        bucket.add(new Entry<>(key, value));\n" +
            "        size++;\n" +
            "    }\n" +
            "    \n" +
            "    public V get(K key) {\n" +
            "        int index = Math.abs(key.hashCode() % buckets.length);\n" +
            "        LinkedList<Entry<K, V>> bucket = buckets[index];\n" +
            "        \n" +
            "        for (Entry<K, V> entry : bucket) {\n" +
            "            if (entry.key.equals(key)) {\n" +
            "                return entry.value;\n" +
            "            }\n" +
            "        }\n" +
            "        return null;\n" +
            "    }\n" +
            "}");
        
        hashmap.addCode("python",
            "class HashMap:\n" +
            "    def __init__(self, capacity=16):\n" +
            "        self.capacity = capacity\n" +
            "        self.buckets = [[] for _ in range(capacity)]\n" +
            "        self.size = 0\n" +
            "    \n" +
            "    def put(self, key, value):\n" +
            "        index = hash(key) % self.capacity\n" +
            "        bucket = self.buckets[index]\n" +
            "        \n" +
            "        for entry in bucket:\n" +
            "            if entry[0] == key:\n" +
            "                entry[1] = value\n" +
            "                return\n" +
            "        \n" +
            "        bucket.append([key, value])\n" +
            "        self.size += 1\n" +
            "    \n" +
            "    def get(self, key):\n" +
            "        index = hash(key) % self.capacity\n" +
            "        bucket = self.buckets[index]\n" +
            "        \n" +
            "        for entry in bucket:\n" +
            "            if entry[0] == key:\n" +
            "                return entry[1]\n" +
            "        \n" +
            "        return None");
        
        hashmap.addCode("cpp",
            "template <typename K, typename V>\n" +
            "class HashMap {\n" +
            "private:\n" +
            "    vector<list<pair<K, V>>> buckets;\n" +
            "    int size;\n" +
            "    \n" +
            "public:\n" +
            "    HashMap(int capacity = 16) : size(0) {\n" +
            "        buckets.resize(capacity);\n" +
            "    }\n" +
            "    \n" +
            "    void put(K key, V value) {\n" +
            "        int index = hash<K>{}(key) % buckets.size();\n" +
            "        auto& bucket = buckets[index];\n" +
            "        \n" +
            "        for (auto& entry : bucket) {\n" +
            "            if (entry.first == key) {\n" +
            "                entry.second = value;\n" +
            "                return;\n" +
            "            }\n" +
            "        }\n" +
            "        \n" +
            "        bucket.push_back({key, value});\n" +
            "        size++;\n" +
            "    }\n" +
            "    \n" +
            "    V get(K key) {\n" +
            "        int index = hash<K>{}(key) % buckets.size();\n" +
            "        auto& bucket = buckets[index];\n" +
            "        \n" +
            "        for (auto& entry : bucket) {\n" +
            "            if (entry.first == key) {\n" +
            "                return entry.second;\n" +
            "            }\n" +
            "        }\n" +
            "        \n" +
            "        return V();\n" +
            "    }\n" +
            "};");
        
        SNIPPETS.put("hashmap", hashmap);
        
        // Add more data structures here...
        addBinarySearchTreeSnippet();
        addLinkedListSnippet();
        addTrieSnippet();
    }
    
    private static void addBinarySearchTreeSnippet() {
        CodeSnippet bst = new CodeSnippet("Binary Search Tree", "datastructure",
            "Sorted tree structure", "Insert/Search: O(log n) average");
        
        bst.addCode("pseudocode",
            "class BST:\n" +
            "    class Node:\n" +
            "        data, left, right\n" +
            "    \n" +
            "    root = null\n" +
            "    \n" +
            "    function insert(data):\n" +
            "        root = insertRec(root, data)\n" +
            "    \n" +
            "    function insertRec(node, data):\n" +
            "        if node == null:\n" +
            "            return new Node(data)\n" +
            "        \n" +
            "        if data < node.data:\n" +
            "            node.left = insertRec(node.left, data)\n" +
            "        else:\n" +
            "            node.right = insertRec(node.right, data)\n" +
            "        \n" +
            "        return node\n" +
            "    \n" +
            "    function search(data):\n" +
            "        return searchRec(root, data)\n" +
            "    \n" +
            "    function searchRec(node, data):\n" +
            "        if node == null OR node.data == data:\n" +
            "            return node\n" +
            "        \n" +
            "        if data < node.data:\n" +
            "            return searchRec(node.left, data)\n" +
            "        else:\n" +
            "            return searchRec(node.right, data)");
        
        bst.addCode("java",
            "class BST {\n" +
            "    class Node {\n" +
            "        int data;\n" +
            "        Node left, right;\n" +
            "        \n" +
            "        Node(int data) {\n" +
            "            this.data = data;\n" +
            "            left = right = null;\n" +
            "        }\n" +
            "    }\n" +
            "    \n" +
            "    private Node root;\n" +
            "    \n" +
            "    public void insert(int data) {\n" +
            "        root = insertRec(root, data);\n" +
            "    }\n" +
            "    \n" +
            "    private Node insertRec(Node node, int data) {\n" +
            "        if (node == null) {\n" +
            "            return new Node(data);\n" +
            "        }\n" +
            "        \n" +
            "        if (data < node.data) {\n" +
            "            node.left = insertRec(node.left, data);\n" +
            "        } else if (data > node.data) {\n" +
            "            node.right = insertRec(node.right, data);\n" +
            "        }\n" +
            "        \n" +
            "        return node;\n" +
            "    }\n" +
            "    \n" +
            "    public boolean search(int data) {\n" +
            "        return searchRec(root, data) != null;\n" +
            "    }\n" +
            "    \n" +
            "    private Node searchRec(Node node, int data) {\n" +
            "        if (node == null || node.data == data) {\n" +
            "            return node;\n" +
            "        }\n" +
            "        \n" +
            "        if (data < node.data) {\n" +
            "            return searchRec(node.left, data);\n" +
            "        }\n" +
            "        return searchRec(node.right, data);\n" +
            "    }\n" +
            "}");
        
        bst.addCode("python",
            "class BST:\n" +
            "    class Node:\n" +
            "        def __init__(self, data):\n" +
            "            self.data = data\n" +
            "            self.left = None\n" +
            "            self.right = None\n" +
            "    \n" +
            "    def __init__(self):\n" +
            "        self.root = None\n" +
            "    \n" +
            "    def insert(self, data):\n" +
            "        self.root = self._insert_rec(self.root, data)\n" +
            "    \n" +
            "    def _insert_rec(self, node, data):\n" +
            "        if node is None:\n" +
            "            return self.Node(data)\n" +
            "        \n" +
            "        if data < node.data:\n" +
            "            node.left = self._insert_rec(node.left, data)\n" +
            "        elif data > node.data:\n" +
            "            node.right = self._insert_rec(node.right, data)\n" +
            "        \n" +
            "        return node\n" +
            "    \n" +
            "    def search(self, data):\n" +
            "        return self._search_rec(self.root, data) is not None\n" +
            "    \n" +
            "    def _search_rec(self, node, data):\n" +
            "        if node is None or node.data == data:\n" +
            "            return node\n" +
            "        \n" +
            "        if data < node.data:\n" +
            "            return self._search_rec(node.left, data)\n" +
            "        return self._search_rec(node.right, data)");
        
        bst.addCode("cpp",
            "class BST {\n" +
            "private:\n" +
            "    struct Node {\n" +
            "        int data;\n" +
            "        Node *left, *right;\n" +
            "        Node(int data) : data(data), left(nullptr), right(nullptr) {}\n" +
            "    };\n" +
            "    \n" +
            "    Node* root;\n" +
            "    \n" +
            "    Node* insertRec(Node* node, int data) {\n" +
            "        if (node == nullptr) {\n" +
            "            return new Node(data);\n" +
            "        }\n" +
            "        \n" +
            "        if (data < node->data) {\n" +
            "            node->left = insertRec(node->left, data);\n" +
            "        } else if (data > node->data) {\n" +
            "            node->right = insertRec(node->right, data);\n" +
            "        }\n" +
            "        \n" +
            "        return node;\n" +
            "    }\n" +
            "    \n" +
            "public:\n" +
            "    BST() : root(nullptr) {}\n" +
            "    \n" +
            "    void insert(int data) {\n" +
            "        root = insertRec(root, data);\n" +
            "    }\n" +
            "    \n" +
            "    bool search(int data) {\n" +
            "        return searchRec(root, data) != nullptr;\n" +
            "    }\n" +
            "    \n" +
            "    Node* searchRec(Node* node, int data) {\n" +
            "        if (node == nullptr || node->data == data) {\n" +
            "            return node;\n" +
            "        }\n" +
            "        \n" +
            "        if (data < node->data) {\n" +
            "            return searchRec(node->left, data);\n" +
            "        }\n" +
            "        return searchRec(node->right, data);\n" +
            "    }\n" +
            "};");
        
        SNIPPETS.put("bst", bst);
    }
    
    private static void addLinkedListSnippet() {
        CodeSnippet linkedList = new CodeSnippet("LinkedList", "datastructure",
            "Doubly linked list", "Insert/Delete at ends: O(1)");
        
        linkedList.addCode("pseudocode",
            "class LinkedList:\n" +
            "    class Node:\n" +
            "        data, next, prev\n" +
            "    \n" +
            "    head = null\n" +
            "    tail = null\n" +
            "    size = 0\n" +
            "    \n" +
            "    function addFirst(data):\n" +
            "        newNode = new Node(data)\n" +
            "        if head == null:\n" +
            "            head = tail = newNode\n" +
            "        else:\n" +
            "            newNode.next = head\n" +
            "            head.prev = newNode\n" +
            "            head = newNode\n" +
            "        size++\n" +
            "    \n" +
            "    function addLast(data):\n" +
            "        newNode = new Node(data)\n" +
            "        if tail == null:\n" +
            "            head = tail = newNode\n" +
            "        else:\n" +
            "            tail.next = newNode\n" +
            "            newNode.prev = tail\n" +
            "            tail = newNode\n" +
            "        size++");
        
        linkedList.addCode("java",
            "class LinkedList<T> {\n" +
            "    class Node {\n" +
            "        T data;\n" +
            "        Node next, prev;\n" +
            "        Node(T data) { this.data = data; }\n" +
            "    }\n" +
            "    \n" +
            "    private Node head, tail;\n" +
            "    private int size;\n" +
            "    \n" +
            "    public void addFirst(T data) {\n" +
            "        Node newNode = new Node(data);\n" +
            "        if (head == null) {\n" +
            "            head = tail = newNode;\n" +
            "        } else {\n" +
            "            newNode.next = head;\n" +
            "            head.prev = newNode;\n" +
            "            head = newNode;\n" +
            "        }\n" +
            "        size++;\n" +
            "    }\n" +
            "    \n" +
            "    public void addLast(T data) {\n" +
            "        Node newNode = new Node(data);\n" +
            "        if (tail == null) {\n" +
            "            head = tail = newNode;\n" +
            "        } else {\n" +
            "            tail.next = newNode;\n" +
            "            newNode.prev = tail;\n" +
            "            tail = newNode;\n" +
            "        }\n" +
            "        size++;\n" +
            "    }\n" +
            "}");
        
        linkedList.addCode("python",
            "class LinkedList:\n" +
            "    class Node:\n" +
            "        def __init__(self, data):\n" +
            "            self.data = data\n" +
            "            self.next = None\n" +
            "            self.prev = None\n" +
            "    \n" +
            "    def __init__(self):\n" +
            "        self.head = None\n" +
            "        self.tail = None\n" +
            "        self.size = 0\n" +
            "    \n" +
            "    def add_first(self, data):\n" +
            "        new_node = self.Node(data)\n" +
            "        if self.head is None:\n" +
            "            self.head = self.tail = new_node\n" +
            "        else:\n" +
            "            new_node.next = self.head\n" +
            "            self.head.prev = new_node\n" +
            "            self.head = new_node\n" +
            "        self.size += 1\n" +
            "    \n" +
            "    def add_last(self, data):\n" +
            "        new_node = self.Node(data)\n" +
            "        if self.tail is None:\n" +
            "            self.head = self.tail = new_node\n" +
            "        else:\n" +
            "            self.tail.next = new_node\n" +
            "            new_node.prev = self.tail\n" +
            "            self.tail = new_node\n" +
            "        self.size += 1");
        
        linkedList.addCode("cpp",
            "template <typename T>\n" +
            "class LinkedList {\n" +
            "private:\n" +
            "    struct Node {\n" +
            "        T data;\n" +
            "        Node *next, *prev;\n" +
            "        Node(T data) : data(data), next(nullptr), prev(nullptr) {}\n" +
            "    };\n" +
            "    \n" +
            "    Node *head, *tail;\n" +
            "    int size;\n" +
            "    \n" +
            "public:\n" +
            "    LinkedList() : head(nullptr), tail(nullptr), size(0) {}\n" +
            "    \n" +
            "    void addFirst(T data) {\n" +
            "        Node* newNode = new Node(data);\n" +
            "        if (head == nullptr) {\n" +
            "            head = tail = newNode;\n" +
            "        } else {\n" +
            "            newNode->next = head;\n" +
            "            head->prev = newNode;\n" +
            "            head = newNode;\n" +
            "        }\n" +
            "        size++;\n" +
            "    }\n" +
            "    \n" +
            "    void addLast(T data) {\n" +
            "        Node* newNode = new Node(data);\n" +
            "        if (tail == nullptr) {\n" +
            "            head = tail = newNode;\n" +
            "        } else {\n" +
            "            tail->next = newNode;\n" +
            "            newNode->prev = tail;\n" +
            "            tail = newNode;\n" +
            "        }\n" +
            "        size++;\n" +
            "    }\n" +
            "};");
        
        SNIPPETS.put("linkedlist", linkedList);
    }
    
    private static void addTrieSnippet() {
        CodeSnippet trie = new CodeSnippet("Trie", "datastructure",
            "Prefix tree for autocomplete", "Insert/Search: O(m) where m=word length");
        
        trie.addCode("pseudocode",
            "class Trie:\n" +
            "    class TrieNode:\n" +
            "        children = HashMap\n" +
            "        isEndOfWord = false\n" +
            "    \n" +
            "    root = new TrieNode()\n" +
            "    \n" +
            "    function insert(word):\n" +
            "        current = root\n" +
            "        for each character in word:\n" +
            "            if character not in current.children:\n" +
            "                current.children[character] = new TrieNode()\n" +
            "            current = current.children[character]\n" +
            "        current.isEndOfWord = true\n" +
            "    \n" +
            "    function search(word):\n" +
            "        current = root\n" +
            "        for each character in word:\n" +
            "            if character not in current.children:\n" +
            "                return false\n" +
            "            current = current.children[character]\n" +
            "        return current.isEndOfWord");
        
        trie.addCode("java",
            "class Trie {\n" +
            "    class TrieNode {\n" +
            "        Map<Character, TrieNode> children = new HashMap<>();\n" +
            "        boolean isEndOfWord = false;\n" +
            "    }\n" +
            "    \n" +
            "    private TrieNode root = new TrieNode();\n" +
            "    \n" +
            "    public void insert(String word) {\n" +
            "        TrieNode current = root;\n" +
            "        for (char ch : word.toCharArray()) {\n" +
            "            current.children.putIfAbsent(ch, new TrieNode());\n" +
            "            current = current.children.get(ch);\n" +
            "        }\n" +
            "        current.isEndOfWord = true;\n" +
            "    }\n" +
            "    \n" +
            "    public boolean search(String word) {\n" +
            "        TrieNode current = root;\n" +
            "        for (char ch : word.toCharArray()) {\n" +
            "            if (!current.children.containsKey(ch)) {\n" +
            "                return false;\n" +
            "            }\n" +
            "            current = current.children.get(ch);\n" +
            "        }\n" +
            "        return current.isEndOfWord;\n" +
            "    }\n" +
            "}");
        
        trie.addCode("python",
            "class Trie:\n" +
            "    class TrieNode:\n" +
            "        def __init__(self):\n" +
            "            self.children = {}\n" +
            "            self.is_end_of_word = False\n" +
            "    \n" +
            "    def __init__(self):\n" +
            "        self.root = self.TrieNode()\n" +
            "    \n" +
            "    def insert(self, word):\n" +
            "        current = self.root\n" +
            "        for char in word:\n" +
            "            if char not in current.children:\n" +
            "                current.children[char] = self.TrieNode()\n" +
            "            current = current.children[char]\n" +
            "        current.is_end_of_word = True\n" +
            "    \n" +
            "    def search(self, word):\n" +
            "        current = self.root\n" +
            "        for char in word:\n" +
            "            if char not in current.children:\n" +
            "                return False\n" +
            "            current = current.children[char]\n" +
            "        return current.is_end_of_word");
        
        trie.addCode("cpp",
            "class Trie {\n" +
            "private:\n" +
            "    struct TrieNode {\n" +
            "        unordered_map<char, TrieNode*> children;\n" +
            "        bool isEndOfWord;\n" +
            "        TrieNode() : isEndOfWord(false) {}\n" +
            "    };\n" +
            "    \n" +
            "    TrieNode* root;\n" +
            "    \n" +
            "public:\n" +
            "    Trie() {\n" +
            "        root = new TrieNode();\n" +
            "    }\n" +
            "    \n" +
            "    void insert(string word) {\n" +
            "        TrieNode* current = root;\n" +
            "        for (char ch : word) {\n" +
            "            if (current->children.find(ch) == current->children.end()) {\n" +
            "                current->children[ch] = new TrieNode();\n" +
            "            }\n" +
            "            current = current->children[ch];\n" +
            "        }\n" +
            "        current->isEndOfWord = true;\n" +
            "    }\n" +
            "    \n" +
            "    bool search(string word) {\n" +
            "        TrieNode* current = root;\n" +
            "        for (char ch : word) {\n" +
            "            if (current->children.find(ch) == current->children.end()) {\n" +
            "                return false;\n" +
            "            }\n" +
            "            current = current->children[ch];\n" +
            "        }\n" +
            "        return current->isEndOfWord;\n" +
            "    }\n" +
            "};");
        
        SNIPPETS.put("trie", trie);
    }
    
    /**
     * Get code snippet by name
     */
    public static CodeSnippet getSnippet(String name) {
        return SNIPPETS.get(name.toLowerCase());
    }
    
    /**
     * Get all available snippets
     */
    public static Map<String, CodeSnippet> getAllSnippets() {
        return new LinkedHashMap<>(SNIPPETS);
    }
    
    /**
     * Get snippets by type
     */
    public static List<CodeSnippet> getSnippetsByType(String type) {
        List<CodeSnippet> result = new ArrayList<>();
        for (CodeSnippet snippet : SNIPPETS.values()) {
            if (snippet.getType().equalsIgnoreCase(type)) {
                result.add(snippet);
            }
        }
        return result;
    }
    
    /**
     * Get available algorithms
     */
    public static List<String> getAvailableAlgorithms() {
        return Arrays.asList("naive", "kmp", "boyer-moore");
    }
    
    /**
     * Get available data structures
     */
    public static List<String> getAvailableDataStructures() {
        return Arrays.asList("stack", "queue", "hashmap", "bst", "linkedlist", "trie");
    }
}


