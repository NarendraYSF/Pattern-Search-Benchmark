// API Base URL
const API_BASE_URL = 'http://localhost:8080/api/quran';
const DS_API_URL = 'http://localhost:8080/api/datastructures';
const FEATURES_API_URL = 'http://localhost:8080/api/features';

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

    // Scroll to display
    display.scrollIntoView({ behavior: 'smooth' });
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
                .map(s => `<div class="suggestion-item">${s}</div>`)
                .join('');
        } else {
            suggestionsDiv.innerHTML = '<div class="no-results">Tidak ada saran</div>';
        }
        
        timeDiv.textContent = `⚡ ${data.executionTimeMs}ms (Trie - O(p+n))`;
    } catch (error) {
        console.error('Autocomplete error:', error);
    }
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
