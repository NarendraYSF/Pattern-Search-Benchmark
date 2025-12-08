// API Base URL
const API_BASE_URL = 'http://localhost:8080/api/quran';
const DS_API_URL = 'http://localhost:8080/api/datastructures';
const FEATURES_API_URL = 'http://localhost:8080/api/features';
const NOTES_API_URL = 'http://localhost:8080/api/notes';
const VISUALIZER_API_URL = 'http://localhost:8080/api/visualizer';
const CODE_API_URL = 'http://localhost:8080/api/code';

// Visualizer state
let vizData = null;
let vizCurrentStep = 0;
let vizIsPlaying = false;
let vizPlayInterval = null;

// Code viewer state
let currentCodeSnippet = null;
let currentLanguage = 'pseudocode';
let currentDataStructureType = null;

// Initialize application
document.addEventListener('DOMContentLoaded', function() {
    initializeNavigation();
    initializeSearch();
    loadStatistics();
    loadThemes();
});

// Navigation
function initializeNavigation() {
    const navLinks = document.querySelectorAll('.nav-link');
    const sections = document.querySelectorAll('.section');

    navLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            const targetId = this.getAttribute('href').substring(1);

            // Update active nav link
            navLinks.forEach(l => l.classList.remove('active'));
            this.classList.add('active');

            // Show target section
            sections.forEach(s => s.classList.remove('active'));
            document.getElementById(targetId).classList.add('active');

            // Load data for specific sections
            if (targetId === 'statistik') {
                loadStatistics();
            } else if (targetId === 'tema') {
                loadThemes();
            } else if (targetId === 'datastructures' || targetId === 'struktur-data') {
                loadDataStructures();
            }
        });
    });
}

// Search Functionality
function initializeSearch() {
    const searchBtn = document.getElementById('searchBtn');
    const searchQuery = document.getElementById('searchQuery');

    searchBtn.addEventListener('click', performSearch);
    
    searchQuery.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            performSearch();
        }
    });
}

async function performSearch() {
    const query = document.getElementById('searchQuery').value.trim();
    const algorithm = document.getElementById('algorithm').value;
    const searchIn = document.getElementById('searchIn').value;

    if (!query) {
        alert('Silakan masukkan kata atau frasa untuk dicari');
        return;
    }

    showLoading(true);
    hideResults();

    try {
        const response = await fetch(`${API_BASE_URL}/search`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                query: query,
                algorithm: algorithm,
                searchIn: searchIn
            })
        });

        if (!response.ok) {
            throw new Error('Search failed');
        }

        const data = await response.json();
        displayResults(data);
    } catch (error) {
        console.error('Error:', error);
        alert('Terjadi kesalahan saat mencari. Pastikan server backend berjalan.');
    } finally {
        showLoading(false);
    }
}

// Display search results
function displayResults(data) {
    const resultsContainer = document.getElementById('searchResults');
    const resultsList = document.getElementById('resultsList');
    const resultCount = document.getElementById('resultCount');

    if (data.results && data.results.length > 0) {
        resultCount.textContent = `${data.resultCount} hasil ditemukan`;
        
        resultsList.innerHTML = data.results.map(result => `
            <div class="result-item">
                <div class="result-header">
                    <span class="result-reference">QS ${result.reference}</span>
                    <span class="result-meta">
                        Juz ${result.juzNumber} | Hal. ${result.pageNumber}
                    </span>
                </div>
                <div class="result-arabic">${result.arabicText}</div>
                <div class="result-transliteration">${result.transliteration}</div>
                <div class="result-translation">${result.translation}</div>
                ${result.themes && result.themes.length > 0 ? `
                    <div class="result-tags">
                        ${result.themes.map(theme => `<span class="tag">${theme}</span>`).join('')}
                    </div>
                ` : ''}
                ${result.hasSajdah ? `
                    <div class="result-tags">
                        <span class="tag" style="background: #ffebee; color: #c62828;">
                            <i class="fas fa-praying-hands"></i> Sajdah ${result.sajdahType}
                        </span>
                    </div>
                ` : ''}
            </div>
        `).join('');

        resultsContainer.style.display = 'block';
    } else {
        resultCount.textContent = 'Tidak ada hasil ditemukan';
        resultsList.innerHTML = '<p style="text-align:center; padding: 2rem;">Tidak ada hasil yang sesuai dengan pencarian Anda.</p>';
        resultsContainer.style.display = 'block';
    }
}

// Advanced search functions
async function searchByJuz() {
    const juz = prompt('Masukkan nomor Juz (1-30):');
    if (!juz || juz < 1 || juz > 30) {
        alert('Nomor Juz tidak valid');
        return;
    }

    showLoading(true);
    hideResults();

    try {
        const response = await fetch(`${API_BASE_URL}/search/juz/${juz}`);
        const data = await response.json();
        
        displayResults({
            query: `Juz ${juz}`,
            resultCount: data.length,
            results: data
        });
    } catch (error) {
        console.error('Error:', error);
        alert('Terjadi kesalahan saat mencari');
    } finally {
        showLoading(false);
    }
}

async function searchByTheme() {
    const theme = prompt('Masukkan tema (contoh: Tawhid, Worship, Prayer):');
    if (!theme) return;

    showLoading(true);
    hideResults();

    try {
        const response = await fetch(`${API_BASE_URL}/search/theme/${encodeURIComponent(theme)}`);
        const data = await response.json();
        
        displayResults({
            query: `Tema: ${theme}`,
            resultCount: data.length,
            results: data
        });
    } catch (error) {
        console.error('Error:', error);
        alert('Terjadi kesalahan saat mencari');
    } finally {
        showLoading(false);
    }
}

async function searchByKeyword() {
    const keyword = prompt('Masukkan kata kunci (contoh: Allah, Rahman, Sabr):');
    if (!keyword) return;

    showLoading(true);
    hideResults();

    try {
        const response = await fetch(`${API_BASE_URL}/search/keyword/${encodeURIComponent(keyword)}`);
        const data = await response.json();
        
        displayResults({
            query: `Kata Kunci: ${keyword}`,
            resultCount: data.length,
            results: data
        });
    } catch (error) {
        console.error('Error:', error);
        alert('Terjadi kesalahan saat mencari');
    } finally {
        showLoading(false);
    }
}

async function getSajdahVerses() {
    showLoading(true);
    hideResults();

    try {
        const response = await fetch(`${API_BASE_URL}/search/sajdah`);
        const data = await response.json();
        
        displayResults({
            query: 'Ayat Sajdah',
            resultCount: data.length,
            results: data
        });
    } catch (error) {
        console.error('Error:', error);
        alert('Terjadi kesalahan saat mencari');
    } finally {
        showLoading(false);
    }
}

// Load statistics
async function loadStatistics() {
    try {
        const response = await fetch(`${API_BASE_URL}/statistics`);
        const stats = await response.json();
        
        const statsContent = document.getElementById('statisticsContent');
        statsContent.innerHTML = `
            <div class="stat-card">
                <div class="stat-value">${stats.totalSurahs || 0}</div>
                <div class="stat-label">Total Surah</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${stats.totalAyats || 0}</div>
                <div class="stat-label">Total Ayat</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${stats.totalWords || 0}</div>
                <div class="stat-label">Total Kata</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${stats.totalLetters || 0}</div>
                <div class="stat-label">Total Huruf</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${Math.round((stats.estimatedReadingTime || 0) / 60)}</div>
                <div class="stat-label">Waktu Baca (menit)</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${stats.makkiSurahs || 0}</div>
                <div class="stat-label">Surah Makkiyah</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${stats.madaniSurahs || 0}</div>
                <div class="stat-label">Surah Madaniyah</div>
            </div>
            <div class="stat-card">
                <div class="stat-value">${stats.sajdahCount || 0}</div>
                <div class="stat-label">Ayat Sajdah</div>
            </div>
        `;
    } catch (error) {
        console.error('Error loading statistics:', error);
        document.getElementById('statisticsContent').innerHTML = 
            '<p style="text-align:center; padding:2rem;">Gagal memuat statistik. Pastikan server backend berjalan.</p>';
    }
}

// Load themes
async function loadThemes() {
    try {
        const response = await fetch(`${API_BASE_URL}/themes`);
        const analysis = await response.json();
        
        const themeContent = document.getElementById('themeContent');
        
        let html = '';
        
        // Top Themes
        if (analysis.topThemes && analysis.topThemes.length > 0) {
            html += `
                <div class="theme-section">
                    <h3><i class="fas fa-star"></i> Tema Teratas</h3>
                    <div class="theme-list">
                        ${analysis.topThemes.map(item => `
                            <div class="theme-item" onclick="searchByTheme('${item.theme}')">
                                ${item.theme}
                                <span class="theme-count">${item.count}</span>
                            </div>
                        `).join('')}
                    </div>
                </div>
            `;
        }
        
        // Top Keywords
        if (analysis.topKeywords && analysis.topKeywords.length > 0) {
            html += `
                <div class="theme-section">
                    <h3><i class="fas fa-key"></i> Kata Kunci Teratas</h3>
                    <div class="theme-list">
                        ${analysis.topKeywords.map(item => `
                            <div class="theme-item" onclick="searchByKeyword('${item.keyword}')">
                                ${item.keyword}
                                <span class="theme-count">${item.count}</span>
                            </div>
                        `).join('')}
                    </div>
                </div>
            `;
        }
        
        themeContent.innerHTML = html || '<p style="text-align:center; padding:2rem;">Tidak ada data tema tersedia.</p>';
    } catch (error) {
        console.error('Error loading themes:', error);
        document.getElementById('themeContent').innerHTML = 
            '<p style="text-align:center; padding:2rem;">Gagal memuat tema. Pastikan server backend berjalan.</p>';
    }
}

// Helper functions
function showLoading(show) {
    document.getElementById('loading').style.display = show ? 'block' : 'none';
}

function hideResults() {
    document.getElementById('searchResults').style.display = 'none';
}

// Load Data Structure
async function loadDataStructure(type) {
    showLoading(true);
    
    try {
        const response = await fetch(`${DS_API_URL}/demo/${type}`);
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        const data = await response.json();
        displayDataStructure(type, data);
    } catch (error) {
        console.error('Error loading data structure:', error);
        alert('Gagal memuat struktur data. Pastikan server backend berjalan.');
    } finally {
        showLoading(false);
    }
}

// Display Data Structure information
function displayDataStructure(type, data) {
    const display = document.getElementById('dataStructureDisplay');
    display.style.display = 'block';
    
    // Store current type for code viewer
    currentDataStructureType = type;

    // Header
    document.getElementById('dsName').textContent = data.name || type.toUpperCase();
    document.getElementById('dsExecutionTime').textContent = 
        `Execution: ${data.executionTimeMs || 'N/A'}ms`;

    // Description
    document.getElementById('dsDescription').textContent = data.description || '';

    // Complexity
    const complexity = data.complexity || {};
    let timeComplexityText = '';
    let spaceComplexityText = '';
    
    if (typeof complexity === 'object') {
        timeComplexityText = Object.entries(complexity)
            .map(([op, val]) => `${op}: ${val}`)
            .join(', ');
        spaceComplexityText = 'O(n)';
    } else {
        timeComplexityText = data.timeComplexity || 'N/A';
        spaceComplexityText = data.spaceComplexity || 'N/A';
    }
    
    document.getElementById('dsTimeComplexity').textContent = timeComplexityText;
    document.getElementById('dsSpaceComplexity').textContent = spaceComplexityText;

    // Operations (from complexity object)
    const operationsDiv = document.getElementById('dsOperations');
    operationsDiv.innerHTML = '';
    if (complexity && typeof complexity === 'object') {
        for (const [operation, value] of Object.entries(complexity)) {
            operationsDiv.innerHTML += `
                <div class="operation-item">
                    <span class="operation-name">${operation}</span>
                    <span class="operation-complexity">${value}</span>
                </div>
            `;
        }
    }

    // Use Cases
    const useCasesList = document.getElementById('dsUseCases');
    useCasesList.innerHTML = '';
    const useCase = data.useCase || '';
    if (useCase) {
        useCase.split(',').forEach(uc => {
            useCasesList.innerHTML += `<li>${uc.trim()}</li>`;
        });
    }

    // Analysis
    let analysisText = '';
    analysisText += `Name: ${data.name}\n`;
    analysisText += `Description: ${data.description}\n`;
    analysisText += `Size: ${data.size || 0}\n`;
    if (data.example) {
        analysisText += `\nExample:\n${JSON.stringify(data.example, null, 2)}`;
    }
    document.getElementById('dsAnalysis').textContent = analysisText;

    // Data
    const dataDiv = document.getElementById('dsData');
    dataDiv.innerHTML = '<pre>' + JSON.stringify(data, null, 2) + '</pre>';
    
    // Show "View Code" button
    const viewCodeBtn = document.getElementById('dsViewCodeBtn');
    viewCodeBtn.style.display = 'block';

    // Scroll to display
    display.scrollIntoView({ behavior: 'smooth' });
}

// Show code for current data structure
async function showDataStructureCode() {
    console.log('showDataStructureCode called, currentDataStructureType:', currentDataStructureType);
    
    if (!currentDataStructureType) {
        alert('No data structure selected. Please select a data structure first.');
        return;
    }
    
    // Map data structure types to code snippet names
    const typeMapping = {
        'array': null,  // No code snippet yet
        'linkedlist': 'linkedlist',
        'list': 'linkedlist',
        'stack': 'stack',
        'queue': 'queue',
        'priorityqueue': null,  // No code snippet yet
        'hashmap': 'hashmap',
        'hashset': null,  // No code snippet yet
        'tree': 'bst',  // Use BST as tree example
        'bst': 'bst',
        'graph': null,  // No code snippet yet
        'matrix': null,  // No code snippet yet
        'heap': null,  // No code snippet yet
        'trie': 'trie'
    };
    
    const normalizedType = currentDataStructureType.toLowerCase().trim();
    const codeSnippetName = typeMapping[normalizedType];
    
    console.log('Mapped type:', normalizedType, '-> code snippet:', codeSnippetName);
    
    if (!codeSnippetName) {
        const available = ['Stack', 'Queue', 'HashMap', 'Binary Search Tree (BST)', 'LinkedList', 'Trie'].join('\n- ');
        alert(`Code implementation not available for "${currentDataStructureType}".\n\nAvailable implementations:\n- ${available}\n\nNote: Some data structures (Array, Graph, Matrix, Heap) don't have code snippets yet.`);
        return;
    }
    
    await loadCodeSnippet(codeSnippetName);
}

// ===== INTERACTIVE FEATURES FUNCTIONS =====

// Autocomplete with Trie
let autocompleteTimeout;
document.addEventListener('DOMContentLoaded', function() {
    const autocompleteInput = document.getElementById('autocompleteInput');
    if (autocompleteInput) {
        autocompleteInput.addEventListener('input', function() {
            clearTimeout(autocompleteTimeout);
            const prefix = this.value.trim();
            
            if (prefix.length < 2) {
                document.getElementById('autocompleteSuggestions').innerHTML = '';
                return;
            }
            
            autocompleteTimeout = setTimeout(() => performAutocomplete(prefix), 300);
        });
    }
});

async function performAutocomplete(prefix) {
    try {
        const response = await fetch(`${FEATURES_API_URL}/autocomplete`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ prefix: prefix, limit: 10 })
        });
        
        const data = await response.json();
        const suggestionsDiv = document.getElementById('autocompleteSuggestions');
        const timeDiv = document.getElementById('autocompleteTime');
        
        if (data.suggestions && data.suggestions.length > 0) {
            suggestionsDiv.innerHTML = data.suggestions
                .map(s => {
                    const hasTranslation = s.indonesian && s.arabic;
                    const tooltipContent = hasTranslation ? 
                        `<div class="tooltip-content">
                            <div class="tooltip-category">${s.category}</div>
                            <div class="tooltip-arabic">${s.arabic}</div>
                            <div class="tooltip-indonesian">${s.indonesian}</div>
                        </div>` : '';
                    
                    return `
                        <div class="suggestion-item ${hasTranslation ? 'has-tooltip' : ''}" 
                             data-term="${s.term}"
                             onclick="selectSuggestion('${s.term}')">
                            <span class="suggestion-text">${s.english || s.term}</span>
                            ${hasTranslation ? '<i class="fas fa-info-circle tooltip-icon"></i>' : ''}
                            ${tooltipContent}
                        </div>
                    `;
                })
                .join('');
        } else {
            suggestionsDiv.innerHTML = '<div class="no-results">Tidak ada saran</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (Trie - O(p+n)) • ${data.count} terms`;
    } catch (error) {
        console.error('Autocomplete error:', error);
    }
}

// Select a suggestion (optional: fill input or trigger search)
function selectSuggestion(term) {
    document.getElementById('autocompleteInput').value = term;
    document.getElementById('autocompleteSuggestions').innerHTML = '';
}

// Fast Lookup with HashMap
async function performFastLookup() {
    const reference = document.getElementById('lookupInput').value.trim();
    if (!reference) {
        alert('Masukkan referensi (contoh: 1:1)');
        return;
    }
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/lookup/${reference}`);
        const data = await response.json();
        const resultDiv = document.getElementById('lookupResult');
        const timeDiv = document.getElementById('lookupTime');
        
        if (data.found) {
            const ayat = data.ayat;
            resultDiv.innerHTML = `
                <div class="ayat-result">
                    <div class="ayat-ref">${ayat.reference}</div>
                    <div class="ayat-arabic">${ayat.arabicText || ''}</div>
                    <div class="ayat-trans">${ayat.transliteration}</div>
                    <div class="ayat-meaning">${ayat.translation}</div>
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Ayat tidak ditemukan</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (HashMap - O(1))`;
    } catch (error) {
        console.error('Lookup error:', error);
        alert('Gagal melakukan lookup');
    }
}

// Related Surahs with Graph
async function findRelatedSurahs() {
    const surahNumber = document.getElementById('relatedInput').value;
    if (!surahNumber || surahNumber < 1 || surahNumber > 114) {
        alert('Masukkan nomor surah yang valid (1-114)');
        return;
    }
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/related-surahs/${surahNumber}`);
        const data = await response.json();
        const resultDiv = document.getElementById('relatedResult');
        const timeDiv = document.getElementById('relatedTime');
        
        if (data.relatedSurahs && data.relatedSurahs.length > 0) {
            resultDiv.innerHTML = `
                <div class="related-list">
                    ${data.relatedSurahs.map(s => `
                        <div class="related-item">
                            ${s.number}. ${s.nameEnglish} (${s.nameArabic})
                            <span class="badge">${s.primaryTheme || ''}</span>
                        </div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Tidak ada surah terkait</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (Graph - BFS/DFS)`;
    } catch (error) {
        console.error('Related surahs error:', error);
        alert('Gagal mencari surah terkait');
    }
}

// Reading History with Stack
async function addToHistory() {
    const reference = document.getElementById('historyInput').value.trim();
    if (!reference) {
        alert('Masukkan referensi (contoh: 1:1)');
        return;
    }
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/history/push`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ reference: reference })
        });
        
        const data = await response.json();
        if (data.success) {
            document.getElementById('historyResult').innerHTML = 
                `<div class="success-msg">✓ ${data.message}</div>`;
            document.getElementById('historyInput').value = '';
        } else {
            alert(data.message);
        }
    } catch (error) {
        console.error('Add to history error:', error);
        alert('Gagal menambah ke history');
    }
}

async function undoHistory() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/history/undo`, {
            method: 'POST'
        });
        
        const data = await response.json();
        const resultDiv = document.getElementById('historyResult');
        
        if (data.success) {
            resultDiv.innerHTML = `<div class="success-msg">✓ Undo: ${data.removed.reference}</div>`;
        } else {
            resultDiv.innerHTML = `<div class="info-msg">${data.message}</div>`;
        }
    } catch (error) {
        console.error('Undo error:', error);
    }
}

async function viewHistory() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/history?limit=5`);
        const data = await response.json();
        const resultDiv = document.getElementById('historyResult');
        
        if (data.history && data.history.length > 0) {
            resultDiv.innerHTML = `
                <div class="history-list">
                    <strong>Last ${data.count} reads (LIFO):</strong>
                    ${data.history.map(h => `
                        <div class="history-item">${h.reference} - ${h.transliteration}</div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">History kosong</div>';
        }
    } catch (error) {
        console.error('View history error:', error);
    }
}

// Reading Plan with Queue
async function addToPlan() {
    const reference = document.getElementById('planInput').value.trim();
    if (!reference) {
        alert('Masukkan referensi (contoh: 1:1)');
        return;
    }
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/reading-plan/add`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ reference: reference })
        });
        
        const data = await response.json();
        if (data.success) {
            document.getElementById('planResult').innerHTML = 
                `<div class="success-msg">✓ ${data.message}</div>`;
            document.getElementById('planInput').value = '';
        } else {
            alert(data.message);
        }
    } catch (error) {
        console.error('Add to plan error:', error);
        alert('Gagal menambah ke rencana');
    }
}

async function readNext() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/reading-plan/next`, {
            method: 'POST'
        });
        
        const data = await response.json();
        const resultDiv = document.getElementById('planResult');
        
        if (data.success) {
            const ayat = data.ayat;
            resultDiv.innerHTML = `
                <div class="ayat-result">
                    <strong>Next to read (FIFO):</strong>
                    <div class="ayat-ref">${ayat.reference}</div>
                    <div class="ayat-trans">${ayat.transliteration}</div>
                    <div class="info-msg">Remaining: ${data.remaining}</div>
                </div>
            `;
        } else {
            resultDiv.innerHTML = `<div class="info-msg">${data.message}</div>`;
        }
    } catch (error) {
        console.error('Read next error:', error);
    }
}

async function viewPlan() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/reading-plan`);
        const data = await response.json();
        const resultDiv = document.getElementById('planResult');
        
        if (data.plan && data.plan.length > 0) {
            resultDiv.innerHTML = `
                <div class="plan-list">
                    <strong>Reading Plan (${data.count} items, ~${data.estimatedTimeMinutes} min):</strong>
                    ${data.plan.map(p => `
                        <div class="plan-item">${p.reference} - ${p.transliteration}</div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Rencana bacaan kosong</div>';
        }
    } catch (error) {
        console.error('View plan error:', error);
    }
}

// Sorted Ayats with BST
async function getSortedAyats() {
    const limit = document.getElementById('sortedLimit').value || 10;
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/sorted-ayats?limit=${limit}`);
        const data = await response.json();
        const resultDiv = document.getElementById('sortedResult');
        const timeDiv = document.getElementById('sortedTime');
        
        if (data.ayats && data.ayats.length > 0) {
            resultDiv.innerHTML = `
                <div class="sorted-list">
                    ${data.ayats.map(a => `
                        <div class="sorted-item">${a.reference} - ${a.transliteration.substring(0, 50)}...</div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Tidak ada data</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (BST In-Order Traversal)`;
    } catch (error) {
        console.error('Sorted ayats error:', error);
    }
}

// Priority Read with Heap
async function getPriorityRead() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/priority-read`);
        const data = await response.json();
        const resultDiv = document.getElementById('priorityResult');
        const timeDiv = document.getElementById('priorityTime');
        
        if (data.found) {
            const ayat = data.ayat;
            resultDiv.innerHTML = `
                <div class="ayat-result">
                    <div class="priority-badge">${data.priority}</div>
                    <div class="ayat-ref">${ayat.reference}</div>
                    <div class="ayat-trans">${ayat.transliteration}</div>
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Heap kosong</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (Min-Heap - O(1) peek)`;
    } catch (error) {
        console.error('Priority read error:', error);
    }
}

// Matrix Access
async function getFromMatrix() {
    const surah = document.getElementById('matrixSurah').value;
    const ayat = document.getElementById('matrixAyat').value;
    
    if (!surah || !ayat) {
        alert('Masukkan nomor surah dan ayat');
        return;
    }
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/matrix/${surah}/${ayat}`);
        const data = await response.json();
        const resultDiv = document.getElementById('matrixResult');
        const timeDiv = document.getElementById('matrixTime');
        
        if (data.found) {
            const ayatData = data.ayat;
            resultDiv.innerHTML = `
                <div class="ayat-result">
                    <div class="ayat-ref">${ayatData.reference}</div>
                    <div class="ayat-trans">${ayatData.transliteration}</div>
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Posisi kosong di matrix</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (Matrix[${surah}][${ayat}] - O(1))`;
    } catch (error) {
        console.error('Matrix access error:', error);
    }
}

// ===== NEW FEATURES =====

// Favorites Management (HashSet)
async function addToFavorites() {
    const reference = document.getElementById('favoritesInput').value.trim();
    if (!reference) {
        alert('Masukkan referensi (contoh: 1:1)');
        return;
    }
    
    try {
        const response = await fetch(`${FEATURES_API_URL}/favorites/add`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ reference: reference })
        });
        
        const data = await response.json();
        const resultDiv = document.getElementById('favoritesResult');
        
        if (data.success) {
            resultDiv.innerHTML = `
                <div class="success-msg">
                    <i class="fas fa-heart"></i> ${data.message}
                    <div class="tech-info">⚡ ${data.complexity} - ${data.dataStructure}</div>
                </div>
            `;
            document.getElementById('favoritesInput').value = '';
        } else {
            resultDiv.innerHTML = `<div class="error-msg">${data.message}</div>`;
        }
    } catch (error) {
        console.error('Add to favorites error:', error);
    }
}

async function viewFavorites() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/favorites`);
        const data = await response.json();
        const resultDiv = document.getElementById('favoritesResult');
        
        if (data.favorites && data.favorites.length > 0) {
            resultDiv.innerHTML = `
                <div class="favorites-list">
                    <strong><i class="fas fa-heart"></i> ${data.count} Favorites (HashSet):</strong>
                    ${data.favorites.map(f => `
                        <div class="favorite-item">
                            <span class="fav-ref">${f.reference}</span>
                            <span class="fav-text">${f.transliteration.substring(0, 40)}...</span>
                            <button onclick="removeFromFavorites('${f.reference}')" class="btn-remove">
                                <i class="fas fa-times"></i>
                            </button>
                        </div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Belum ada favorites</div>';
        }
    } catch (error) {
        console.error('View favorites error:', error);
    }
}

async function removeFromFavorites(reference) {
    try {
        const response = await fetch(`${FEATURES_API_URL}/favorites/remove`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ reference: reference })
        });
        
        const data = await response.json();
        if (data.success) {
            viewFavorites(); // Refresh the list
        }
    } catch (error) {
        console.error('Remove from favorites error:', error);
    }
}

// Preset Reading Plans
async function loadPresetPlan(planType) {
    try {
        const response = await fetch(`${FEATURES_API_URL}/reading-plan/preset`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ planType: planType })
        });
        
        const data = await response.json();
        const resultDiv = document.getElementById('presetResult');
        
        if (data.success) {
            resultDiv.innerHTML = `
                <div class="success-msg">
                    <i class="fas fa-check-circle"></i> ${data.message}
                    <div class="plan-info">
                        <strong>Remaining:</strong> ${data.remaining} ayats
                        <button onclick="viewPlan()" class="btn btn-sm btn-secondary" style="margin-left: 10px;">
                            <i class="fas fa-eye"></i> View Plan
                        </button>
                    </div>
                </div>
            `;
        }
    } catch (error) {
        console.error('Load preset plan error:', error);
    }
}

// Statistics Dashboard
async function loadStats() {
    try {
        const response = await fetch(`${FEATURES_API_URL}/statistics`);
        const data = await response.json();
        const resultDiv = document.getElementById('statsResult');
        
        resultDiv.innerHTML = `
            <div class="stats-grid">
                <div class="stat-item">
                    <i class="fas fa-history"></i>
                    <div class="stat-number">${data.historySize}</div>
                    <div class="stat-label">History Items (Stack)</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-list"></i>
                    <div class="stat-number">${data.queueSize}</div>
                    <div class="stat-label">Queue Size</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-heart"></i>
                    <div class="stat-number">${data.favoritesCount}</div>
                    <div class="stat-label">Favorites (HashSet)</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-database"></i>
                    <div class="stat-number">${data.totalAyatsInSystem}</div>
                    <div class="stat-label">Total Ayats (HashMap)</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-book"></i>
                    <div class="stat-number">${data.vocabularyTerms}</div>
                    <div class="stat-label">Vocabulary Terms (Trie)</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-sitemap"></i>
                    <div class="stat-number">${data.bstSize}</div>
                    <div class="stat-label">BST Size</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-project-diagram"></i>
                    <div class="stat-number">${data.graphVertices}</div>
                    <div class="stat-label">Graph Vertices</div>
                </div>
                <div class="stat-item">
                    <i class="fas fa-link"></i>
                    <div class="stat-number">${data.graphEdges}</div>
                    <div class="stat-label">Graph Edges</div>
                </div>
            </div>
        `;
    } catch (error) {
        console.error('Load stats error:', error);
    }
}

// Auto-load statistics on page load
document.addEventListener('DOMContentLoaded', function() {
    // Load stats when switching to interactive features tab
    const interactiveTab = document.querySelector('a[href="#fitur-interaktif"]');
    if (interactiveTab) {
        interactiveTab.addEventListener('click', function() {
            setTimeout(loadStats, 100);
            setTimeout(loadTagsCloud, 200);
        });
    }
});

// ===== NOTES & TAGS SYSTEM =====

// Add Note (LinkedList)
async function addNote() {
    const ayatRef = document.getElementById('notesAyatRef').value.trim();
    const content = document.getElementById('notesContent').value.trim();
    
    if (!ayatRef || !content) {
        alert('Masukkan referensi ayat dan isi catatan');
        return;
    }
    
    try {
        const response = await fetch(`${NOTES_API_URL}/add`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ ayatReference: ayatRef, content: content })
        });
        
        const data = await response.json();
        const resultDiv = document.getElementById('notesResult');
        
        if (data.success) {
            resultDiv.innerHTML = `
                <div class="success-msg">
                    <i class="fas fa-check-circle"></i> ${data.message}
                    <div class="tech-info">
                        ⚡ ${data.executionTimeMs}ms - ${data.dataStructure} (${data.complexity})
                    </div>
                </div>
            `;
            
            // Clear inputs
            document.getElementById('notesAyatRef').value = '';
            document.getElementById('notesContent').value = '';
            
            // Auto-refresh list
            setTimeout(viewAllNotes, 500);
        } else {
            resultDiv.innerHTML = `<div class="error-msg">${data.message}</div>`;
        }
    } catch (error) {
        console.error('Add note error:', error);
        alert('Gagal menambah catatan');
    }
}

// View All Notes
async function viewAllNotes() {
    try {
        const response = await fetch(`${NOTES_API_URL}?limit=20`);
        const data = await response.json();
        const resultDiv = document.getElementById('notesResult');
        
        if (data.success && data.notes && data.notes.length > 0) {
            resultDiv.innerHTML = `
                <div class="notes-header">
                    <strong><i class="fas fa-sticky-note"></i> ${data.count} Notes (LinkedList - Newest First)</strong>
                    <button onclick="clearNotesDisplay()" class="btn-sm btn-secondary">Hide</button>
                </div>
                <div class="notes-display">
                    ${data.notes.map(note => `
                        <div class="note-item" style="border-left: 4px solid ${note.color}">
                            <div class="note-header-item">
                                <span class="note-ref"><i class="fas fa-bookmark"></i> ${note.ayatReference}</span>
                                <div class="note-actions">
                                    <button onclick="deleteNote('${note.id}')" class="btn-remove btn-sm">
                                        <i class="fas fa-trash"></i>
                                    </button>
                                </div>
                            </div>
                            <div class="note-content">${note.content}</div>
                            <div class="note-tags">
                                ${Array.from(note.tags).map(tag => `
                                    <span class="tag-badge" onclick="filterByTag('${tag}')">${tag}</span>
                                `).join('')}
                                <button onclick="showAddTagDialog('${note.id}')" class="btn-add-tag">
                                    <i class="fas fa-plus"></i> Tag
                                </button>
                            </div>
                            <div class="note-meta">
                                <small>${new Date(note.createdAt).toLocaleString('id-ID')}</small>
                            </div>
                        </div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = '<div class="no-results">Belum ada catatan. Tambah catatan pertama Anda!</div>';
        }
    } catch (error) {
        console.error('View notes error:', error);
    }
}

// Delete Note
async function deleteNote(noteId) {
    if (!confirm('Hapus catatan ini?')) return;
    
    try {
        const response = await fetch(`${NOTES_API_URL}/${noteId}`, {
            method: 'DELETE'
        });
        
        const data = await response.json();
        if (data.success) {
            viewAllNotes(); // Refresh list
        }
    } catch (error) {
        console.error('Delete note error:', error);
    }
}

// Show Add Tag Dialog
function showAddTagDialog(noteId) {
    const tag = prompt('Masukkan tag (contoh: Important, ToStudy):');
    if (tag) {
        addTagToNote(noteId, tag);
    }
}

// Add Tag to Note
async function addTagToNote(noteId, tag) {
    try {
        const response = await fetch(`${NOTES_API_URL}/${noteId}/tags`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ tag: tag })
        });
        
        const data = await response.json();
        if (data.success) {
            viewAllNotes(); // Refresh to show new tag
            loadTagsCloud(); // Refresh tags cloud
        }
    } catch (error) {
        console.error('Add tag error:', error);
    }
}

// Filter Notes by Tag
async function filterByTag(tag) {
    try {
        const response = await fetch(`${NOTES_API_URL}/tags/${tag}`);
        const data = await response.json();
        const resultDiv = document.getElementById('notesResult');
        
        if (data.success && data.notes && data.notes.length > 0) {
            resultDiv.innerHTML = `
                <div class="notes-header">
                    <strong><i class="fas fa-filter"></i> Notes tagged "${tag}" (${data.count})</strong>
                    <button onclick="viewAllNotes()" class="btn-sm btn-secondary">Show All</button>
                </div>
                <div class="notes-display">
                    ${data.notes.map(note => `
                        <div class="note-item" style="border-left: 4px solid ${note.color}">
                            <div class="note-header-item">
                                <span class="note-ref">${note.ayatReference}</span>
                            </div>
                            <div class="note-content">${note.content}</div>
                            <div class="note-tags">
                                ${Array.from(note.tags).map(t => `
                                    <span class="tag-badge">${t}</span>
                                `).join('')}
                            </div>
                        </div>
                    `).join('')}
                </div>
            `;
        } else {
            resultDiv.innerHTML = `<div class="no-results">Tidak ada catatan dengan tag "${tag}"</div>`;
        }
    } catch (error) {
        console.error('Filter by tag error:', error);
    }
}

// Load Tags Cloud (HashSet)
async function loadTagsCloud() {
    try {
        const response = await fetch(`${NOTES_API_URL}/tags`);
        const data = await response.json();
        const cloudDiv = document.getElementById('tagsCloud');
        
        if (data.success && data.tags && data.tags.length > 0) {
            cloudDiv.innerHTML = `
                <div class="tags-cloud-display">
                    ${data.tags.map(tag => {
                        const size = Math.min(20 + tag.count * 2, 32); // Scale by usage
                        return `
                            <span class="tag-cloud-item" 
                                  style="background: ${tag.color}; font-size: ${size}px"
                                  onclick="filterByTag('${tag.name}')">
                                ${tag.name}
                                <span class="tag-count">${tag.count}</span>
                            </span>
                        `;
                    }).join('')}
                </div>
                <div class="tech-info">💡 HashSet - O(1) operations • ${data.count} unique tags</div>
            `;
        } else {
            cloudDiv.innerHTML = '<div class="no-results">Belum ada tags. Buat tag pertama!</div>';
        }
    } catch (error) {
        console.error('Load tags error:', error);
    }
}

// Create New Tag
async function createNewTag() {
    const tagName = document.getElementById('newTagName').value.trim();
    const tagColor = document.getElementById('newTagColor').value;
    
    if (!tagName) {
        alert('Masukkan nama tag');
        return;
    }
    
    try {
        const response = await fetch(`${NOTES_API_URL}/tags/create`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ tag: tagName, color: tagColor })
        });
        
        const data = await response.json();
        if (data.success) {
            document.getElementById('newTagName').value = '';
            loadTagsCloud(); // Refresh cloud
            alert(`✓ Tag "${tagName}" created!`);
        }
    } catch (error) {
        console.error('Create tag error:', error);
    }
}

// Export Notes Data
async function exportNotesData() {
    try {
        const response = await fetch(`${NOTES_API_URL}/export`);
        const data = await response.json();
        
        // Create download
        const dataStr = JSON.stringify(data, null, 2);
        const dataBlob = new Blob([dataStr], { type: 'application/json' });
        const url = URL.createObjectURL(dataBlob);
        const link = document.createElement('a');
        link.href = url;
        link.download = `quran-notes-export-${new Date().toISOString().split('T')[0]}.json`;
        link.click();
        URL.revokeObjectURL(url);
        
        alert(`✓ Exported ${data.notes.length} notes and ${data.tags.length} tags!`);
    } catch (error) {
        console.error('Export error:', error);
        alert('Gagal export data');
    }
}

// Clear Notes Display
function clearNotesDisplay() {
    document.getElementById('notesResult').innerHTML = '';
}

// ===== ALGORITHM VISUALIZER =====

// Run Visualizer
async function runVisualizer() {
    const text = document.getElementById('vizText').value.trim();
    const pattern = document.getElementById('vizPattern').value.trim();
    const algorithm = document.getElementById('vizAlgorithm').value;
    
    if (!text || !pattern) {
        alert('Masukkan text dan pattern');
        return;
    }
    
    try {
        showLoading(true);
        const response = await fetch(`${VISUALIZER_API_URL}/run`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ text, pattern, algorithm })
        });
        
        vizData = await response.json();
        vizCurrentStep = 0;
        
        // Show canvas
        document.getElementById('vizCanvas').style.display = 'block';
        document.getElementById('vizComparison').style.display = 'none';
        
        // Initialize display
        document.getElementById('vizAlgoName').textContent = vizData.algorithm;
        document.getElementById('vizTimeInfo').textContent = 
            `⚡ ${vizData.executionTimeMs.toFixed(3)}ms total`;
        
        // Render first step
        renderVizStep();
    } catch (error) {
        console.error('Visualizer error:', error);
        alert('Gagal menjalankan visualizer');
    } finally {
        showLoading(false);
    }
}

// Render current step
function renderVizStep() {
    if (!vizData || !vizData.steps[vizCurrentStep]) return;
    
    const step = vizData.steps[vizCurrentStep];
    const text = vizData.text;
    const pattern = vizData.pattern;
    
    // Render text with highlighting
    let textHTML = '';
    for (let i = 0; i < text.length; i++) {
        let className = 'viz-char';
        
        if (step.highlights.includes(i)) {
            if (step.type === 'MATCH' || step.type === 'FOUND') {
                className += ' viz-char-match';
            } else if (step.type === 'MISMATCH') {
                className += ' viz-char-mismatch';
            } else if (step.type === 'COMPARE') {
                className += ' viz-char-checking';
            }
        }
        
        if (i === step.textPosition) {
            className += ' viz-char-current';
        }
        
        textHTML += `<span class="${className}">${text[i]}</span>`;
    }
    document.getElementById('vizTextDisplay').innerHTML = textHTML;
    
    // Render pattern (shifted to align with text position)
    let patternHTML = '';
    const patternStart = step.textPosition - step.patternPosition;
    
    // Add spacing
    for (let i = 0; i < patternStart; i++) {
        patternHTML += '<span class="viz-char viz-char-space">·</span>';
    }
    
    // Add pattern characters
    for (let i = 0; i < pattern.length; i++) {
        let className = 'viz-char viz-char-pattern';
        if (i === step.patternPosition) {
            className += ' viz-char-current';
        }
        patternHTML += `<span class="${className}">${pattern[i]}</span>`;
    }
    
    document.getElementById('vizPatternDisplay').innerHTML = patternHTML;
    
    // Update explanation
    const explanationDiv = document.getElementById('vizExplanation');
    explanationDiv.innerHTML = `
        <div class="step-type step-type-${step.type.toLowerCase()}">${step.type}</div>
        <p>${step.explanation}</p>
    `;
    
    // Update stats
    document.getElementById('vizCurrentStep').textContent = 
        `${vizCurrentStep + 1} / ${vizData.steps.length}`;
    document.getElementById('vizStepInfo').textContent = 
        `Step ${vizCurrentStep + 1} of ${vizData.steps.length}`;
    document.getElementById('vizComparisons').textContent = vizData.totalComparisons;
    document.getElementById('vizShifts').textContent = vizData.totalShifts;
    document.getElementById('vizMatches').textContent = vizData.matchPositions.length;
    
    // Update progress bar
    const progress = ((vizCurrentStep + 1) / vizData.steps.length) * 100;
    document.getElementById('vizProgress').style.width = progress + '%';
}

// Playback controls
function vizFirstStep() {
    vizCurrentStep = 0;
    vizStopPlaying();
    renderVizStep();
}

function vizPrevStep() {
    if (vizCurrentStep > 0) {
        vizCurrentStep--;
        renderVizStep();
    }
}

function vizNextStep() {
    if (vizData && vizCurrentStep < vizData.steps.length - 1) {
        vizCurrentStep++;
        renderVizStep();
    } else {
        vizStopPlaying();
    }
}

function vizLastStep() {
    if (vizData) {
        vizCurrentStep = vizData.steps.length - 1;
        vizStopPlaying();
        renderVizStep();
    }
}

function vizTogglePlay() {
    if (vizIsPlaying) {
        vizStopPlaying();
    } else {
        vizStartPlaying();
    }
}

function vizStartPlaying() {
    if (!vizData) return;
    
    vizIsPlaying = true;
    document.getElementById('playPauseBtn').innerHTML = '<i class="fas fa-pause"></i>';
    
    const speed = parseInt(document.getElementById('vizSpeed').value);
    
    vizPlayInterval = setInterval(() => {
        if (vizCurrentStep < vizData.steps.length - 1) {
            vizNextStep();
        } else {
            vizStopPlaying();
        }
    }, speed);
}

function vizStopPlaying() {
    vizIsPlaying = false;
    if (vizPlayInterval) {
        clearInterval(vizPlayInterval);
        vizPlayInterval = null;
    }
    document.getElementById('playPauseBtn').innerHTML = '<i class="fas fa-play"></i>';
}

// Load Example
async function loadExample() {
    try {
        const response = await fetch(`${VISUALIZER_API_URL}/examples`);
        const examples = await response.json();
        
        if (examples && examples.length > 0) {
            const example = examples[Math.floor(Math.random() * examples.length)];
            document.getElementById('vizText').value = example.text;
            document.getElementById('vizPattern').value = example.pattern;
            alert(`Loaded: ${example.name}\n${example.description}`);
        }
    } catch (error) {
        console.error('Load example error:', error);
    }
}

// Compare All Algorithms
async function runComparison() {
    const text = document.getElementById('vizText').value.trim();
    const pattern = document.getElementById('vizPattern').value.trim();
    
    if (!text || !pattern) {
        alert('Masukkan text dan pattern');
        return;
    }
    
    try {
        showLoading(true);
        const response = await fetch(`${VISUALIZER_API_URL}/compare`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ 
                text, 
                pattern, 
                algorithms: ['naive', 'kmp', 'boyer-moore'] 
            })
        });
        
        const data = await response.json();
        
        // Hide single viz, show comparison
        document.getElementById('vizCanvas').style.display = 'none';
        document.getElementById('vizComparison').style.display = 'block';
        
        renderComparison(data);
    } catch (error) {
        console.error('Comparison error:', error);
        alert('Gagal menjalankan comparison');
    } finally {
        showLoading(false);
    }
}

// Render Comparison Results
function renderComparison(data) {
    const resultsDiv = document.getElementById('comparisonResults');
    const stats = data.statistics;
    
    let html = '<h4>📊 Performance Comparison</h4>';
    
    // Create comparison cards
    Object.keys(data.algorithms).forEach(algoName => {
        const result = data.algorithms[algoName];
        const algoStats = stats[algoName];
        const isFastest = stats.fastest === algoName;
        
        html += `
            <div class="comparison-card ${isFastest ? 'fastest' : ''}">
                <div class="comparison-header">
                    <h4>${result.algorithm}</h4>
                    ${isFastest ? '<span class="badge-fastest">🏆 Fastest</span>' : ''}
                </div>
                <div class="comparison-stats">
                    <div class="comparison-stat">
                        <span class="stat-label">Time:</span>
                        <span class="stat-value">${result.executionTimeMs.toFixed(3)}ms</span>
                    </div>
                    <div class="comparison-stat">
                        <span class="stat-label">Steps:</span>
                        <span class="stat-value">${algoStats.steps}</span>
                    </div>
                    <div class="comparison-stat">
                        <span class="stat-label">Comparisons:</span>
                        <span class="stat-value">${algoStats.comparisons}</span>
                    </div>
                    <div class="comparison-stat">
                        <span class="stat-label">Shifts:</span>
                        <span class="stat-value">${algoStats.shifts}</span>
                    </div>
                    <div class="comparison-stat">
                        <span class="stat-label">Matches:</span>
                        <span class="stat-value">${algoStats.matches}</span>
                    </div>
                </div>
                <button onclick="loadComparisonToViz('${algoName}')" class="btn btn-sm btn-secondary">
                    <i class="fas fa-eye"></i> Visualize This
                </button>
            </div>
        `;
    });
    
    resultsDiv.innerHTML = html;
    
    // Create comparison chart
    renderComparisonChart(stats, data.algorithms);
}

// Render Comparison Chart
function renderComparisonChart(stats, algorithms) {
    const chartDiv = document.getElementById('comparisonChart');
    
    const algoNames = Object.keys(algorithms);
    const maxTime = Math.max(...algoNames.map(a => stats[a].timeMs));
    const maxComparisons = Math.max(...algoNames.map(a => stats[a].comparisons));
    
    let chartHTML = '<h4>📈 Visual Comparison</h4>';
    
    // Time comparison
    chartHTML += '<div class="chart-section"><h5>Execution Time</h5>';
    algoNames.forEach(algo => {
        const time = stats[algo].timeMs;
        const percentage = (time / maxTime) * 100;
        chartHTML += `
            <div class="chart-bar-container">
                <div class="chart-label">${algorithms[algo].algorithm}</div>
                <div class="chart-bar-wrapper">
                    <div class="chart-bar" style="width: ${percentage}%"></div>
                    <span class="chart-value">${time.toFixed(3)}ms</span>
                </div>
            </div>
        `;
    });
    chartHTML += '</div>';
    
    // Comparisons chart
    chartHTML += '<div class="chart-section"><h5>Number of Comparisons</h5>';
    algoNames.forEach(algo => {
        const comparisons = stats[algo].comparisons;
        const percentage = (comparisons / maxComparisons) * 100;
        chartHTML += `
            <div class="chart-bar-container">
                <div class="chart-label">${algorithms[algo].algorithm}</div>
                <div class="chart-bar-wrapper">
                    <div class="chart-bar chart-bar-secondary" style="width: ${percentage}%"></div>
                    <span class="chart-value">${comparisons}</span>
                </div>
            </div>
        `;
    });
    chartHTML += '</div>';
    
    chartDiv.innerHTML = chartHTML;
}

// Load comparison result to visualizer
function loadComparisonToViz(algoName) {
    // This would load the specific algorithm for step-by-step viewing
    document.getElementById('vizAlgorithm').value = algoName;
    runVisualizer();
}

// ===== CODE VIEWER =====

// Show Code Viewer for current algorithm
async function showCodeViewer() {
    const algorithm = document.getElementById('vizAlgorithm').value;
    await loadCodeSnippet(algorithm);
}

// Load and display code snippet
async function loadCodeSnippet(name) {
    try {
        const response = await fetch(`${CODE_API_URL}/${name}`);
        if (!response.ok) {
            if (response.status === 404) {
                alert(`Code implementation not found for "${name}".\n\nPlease check if the code snippet exists in the repository.`);
            } else {
                alert(`Failed to load code: HTTP ${response.status}`);
            }
            return;
        }
        
        currentCodeSnippet = await response.json();
        currentLanguage = 'pseudocode';
        
        // Update modal title
        document.getElementById('codeTitle').textContent = 
            `${currentCodeSnippet.name} - ${currentCodeSnippet.description}`;
        document.getElementById('codeComplexity').textContent = 
            `⏱️ ${currentCodeSnippet.complexity}`;
        
        // Display code
        displayCodeForLanguage(currentLanguage);
        
        // Show modal
        document.getElementById('codeViewerModal').style.display = 'flex';
        
        // Activate first tab
        document.querySelectorAll('.code-tab').forEach(tab => tab.classList.remove('active'));
        const firstTab = document.querySelector('.code-tab');
        if (firstTab) {
            firstTab.classList.add('active');
        }
    } catch (error) {
        console.error('Load code error:', error);
        alert(`Gagal memuat code: ${error.message}`);
    }
}

// Switch language tab
function switchCodeLanguage(language) {
    currentLanguage = language;
    displayCodeForLanguage(language);
    
    // Update active tab
    document.querySelectorAll('.code-tab').forEach(tab => tab.classList.remove('active'));
    event.target.closest('.code-tab').classList.add('active');
}

// Display code for selected language
function displayCodeForLanguage(language) {
    if (!currentCodeSnippet || !currentCodeSnippet.code[language]) {
        document.getElementById('codeContent').textContent = 'Code not available for this language';
        return;
    }
    
    const code = currentCodeSnippet.code[language];
    const codeElement = document.getElementById('codeContent');
    
    // Set language class for Prism.js
    const languageClass = language === 'pseudocode' ? 'language-plaintext' : 
                         language === 'cpp' ? 'language-cpp' :
                         `language-${language}`;
    
    codeElement.className = languageClass;
    codeElement.textContent = code;
    
    // Trigger Prism.js syntax highlighting
    if (typeof Prism !== 'undefined') {
        Prism.highlightElement(codeElement);
    }
}

// Close code viewer
function closeCodeViewer() {
    document.getElementById('codeViewerModal').style.display = 'none';
}

// Copy code to clipboard
function copyCode() {
    if (!currentCodeSnippet || !currentCodeSnippet.code[currentLanguage]) return;
    
    const code = currentCodeSnippet.code[currentLanguage];
    navigator.clipboard.writeText(code).then(() => {
        alert('✓ Code copied to clipboard!');
    }).catch(err => {
        console.error('Copy failed:', err);
    });
}

// Close modal when clicking outside
window.onclick = function(event) {
    const modal = document.getElementById('codeViewerModal');
    if (event.target === modal) {
        closeCodeViewer();
    }
}

// Make functions available globally
window.searchByJuz = searchByJuz;
window.searchByTheme = searchByTheme;
window.searchByKeyword = searchByKeyword;
window.getSajdahVerses = getSajdahVerses;
window.loadDataStructure = loadDataStructure;
window.performFastLookup = performFastLookup;
window.findRelatedSurahs = findRelatedSurahs;
window.addToHistory = addToHistory;
window.undoHistory = undoHistory;
window.viewHistory = viewHistory;
window.addToPlan = addToPlan;
window.readNext = readNext;
window.viewPlan = viewPlan;
window.getSortedAyats = getSortedAyats;
window.getPriorityRead = getPriorityRead;
window.getFromMatrix = getFromMatrix;
window.addToFavorites = addToFavorites;
window.viewFavorites = viewFavorites;
window.removeFromFavorites = removeFromFavorites;
window.loadPresetPlan = loadPresetPlan;
window.loadStats = loadStats;
window.selectSuggestion = selectSuggestion;
window.addNote = addNote;
window.viewAllNotes = viewAllNotes;
window.deleteNote = deleteNote;
window.showAddTagDialog = showAddTagDialog;
window.addTagToNote = addTagToNote;
window.filterByTag = filterByTag;
window.loadTagsCloud = loadTagsCloud;
window.createNewTag = createNewTag;
window.exportNotesData = exportNotesData;
window.clearNotesDisplay = clearNotesDisplay;
window.runVisualizer = runVisualizer;
window.vizFirstStep = vizFirstStep;
window.vizPrevStep = vizPrevStep;
window.vizNextStep = vizNextStep;
window.vizLastStep = vizLastStep;
window.vizTogglePlay = vizTogglePlay;
window.loadExample = loadExample;
window.runComparison = runComparison;
window.loadComparisonToViz = loadComparisonToViz;
window.showCodeViewer = showCodeViewer;
window.loadCodeSnippet = loadCodeSnippet;
window.switchCodeLanguage = switchCodeLanguage;
window.closeCodeViewer = closeCodeViewer;
window.copyCode = copyCode;
window.showDataStructureCode = showDataStructureCode;
