package com.islamic.study.models;

import java.util.*;

/**
 * Model representing code snippets in multiple languages
 */
public class CodeSnippet {
    private String name;
    private String type; // "algorithm" or "datastructure"
    private String description;
    private String complexity;
    private Map<String, String> code; // language -> code
    
    public CodeSnippet() {
        this.code = new LinkedHashMap<>();
    }
    
    public CodeSnippet(String name, String type, String description, String complexity) {
        this();
        this.name = name;
        this.type = type;
        this.description = description;
        this.complexity = complexity;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getComplexity() {
        return complexity;
    }
    
    public void setComplexity(String complexity) {
        this.complexity = complexity;
    }
    
    public Map<String, String> getCode() {
        return code;
    }
    
    public void setCode(Map<String, String> code) {
        this.code = code;
    }
    
    public void addCode(String language, String codeContent) {
        this.code.put(language, codeContent);
    }
    
    public String getCodeForLanguage(String language) {
        return code.get(language);
    }
    
    public Set<String> getAvailableLanguages() {
        return code.keySet();
    }
}


