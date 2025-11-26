#include <iostream>
#include <vector>
#include <string>

std::vector<int> search(const std::string& text, const std::string& pattern) {
    std::vector<int> matches;
    for (int i = 0; i <= (int)text.length() - (int)pattern.length(); i++) {
        if (text.substr(i, pattern.length()) == pattern) {
            matches.push_back(i);
        }
    }
    return matches;
}

void printResult(const std::vector<int>& result) {
    std::cout << "[";
    for (size_t i = 0; i < result.size(); i++) {
        std::cout << result[i];
        if (i < result.size() - 1) std::cout << ", ";
    }
    std::cout << "]";
}

int main() {
    std::string text = "Hello World";
    std::string pattern = "World";
    
    std::vector<int> result = search(text, pattern);
    std::cout << "Text: " << text << std::endl;
    std::cout << "Pattern: " << pattern << std::endl;
    std::cout << "Found at: ";
    printResult(result);
    std::cout << std::endl;
    
    // More examples
    std::cout << "\n'hello' in 'hello world hello': ";
    printResult(search("hello world hello", "hello"));
    std::cout << std::endl;
    
    std::cout << "'aaa' in 'aaaaaaaa': ";
    printResult(search("aaaaaaaa", "aaa"));
    std::cout << std::endl;
    
    std::cout << "'xyz' in 'abcdefgh': ";
    printResult(search("abcdefgh", "xyz"));
    std::cout << std::endl;
    
    return 0;
}

