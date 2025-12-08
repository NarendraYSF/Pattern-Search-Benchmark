# Enhanced Data Types Documentation

## Overview
This document describes the enhanced data types added to the Islamic Study Case Pattern Search project. These additions provide comprehensive metadata and analytical capabilities for Quranic text analysis.

---

## Table of Contents
1. [Ayat (Verse) Data Types](#ayat-verse-data-types)
2. [Surah (Chapter) Data Types](#surah-chapter-data-types)
3. [Usage Examples](#usage-examples)
4. [Data Type Categories](#data-type-categories)

---

## Ayat (Verse) Data Types

### Original Data Types
| Field | Type | Description |
|-------|------|-------------|
| `surahNumber` | `int` | Surah number (1-114) |
| `ayatNumber` | `int` | Verse number within surah |
| `arabicText` | `String` | Original Arabic text |
| `transliteration` | `String` | Romanized Arabic text |
| `translation` | `String` | Indonesian translation |

### Enhanced Data Types

#### Location & Structure
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `juzNumber` | `int` | Juz (part) number (1-30) | 1 |
| `pageNumber` | `int` | Page number in standard Mushaf | 42 |
| `hizbNumber` | `int` | Hizb (quarter) number (1-60) | 1 |
| `manzilNumber` | `String` | Manzil for weekly reading (1-7) | "1" |

#### Ritual Information
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `hasSajdah` | `boolean` | Whether verse requires prostration | true/false |
| `sajdahType` | `String` | Type of sajdah | "recommended", "obligatory", "none" |

#### Thematic Data
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `themes` | `List<String>` | Thematic tags for the verse | ["Tawhid", "Worship"] |
| `keywords` | `List<String>` | Key concepts in the verse | ["Allah", "Rahman", "Rahim"] |
| `historicalContext` | `String` | Asbabun Nuzul (reason for revelation) | "Revealed when..." |

#### References & Resources
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `tafsirReference` | `String` | Commentary reference | "See Ibn Kathir..." |
| `audioUrl` | `String` | URL to audio recitation | "https://..." |

#### Statistics
| Field | Type | Description | Calculation |
|-------|------|-------------|-------------|
| `wordCount` | `int` | Number of words in Arabic | Automatically calculated |
| `letterCount` | `int` | Number of letters in Arabic | Automatically calculated |
| `readingTime` | `double` | Estimated reading time (seconds) | wordCount / 2.0 |

---

## Surah (Chapter) Data Types

### Original Data Types
| Field | Type | Description |
|-------|------|-------------|
| `number` | `int` | Surah number (1-114) |
| `nameArabic` | `String` | Arabic name |
| `nameEnglish` | `String` | English transliteration |
| `meaning` | `String` | English translation of name |
| `revelationType` | `String` | "Makkiyah" or "Madaniyah" |
| `numberOfAyats` | `int` | Total number of verses |
| `ayats` | `List<Ayat>` | List of verses |

### Enhanced Data Types

#### Revelation Information
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `revelationOrder` | `int` | Chronological revelation order | 5 (for Al-Fatihah) |
| `revelationPlace` | `String` | Place of revelation | "Makkah", "Madinah", "Mixed" |
| `occasion` | `String` | Occasion/context of revelation | "After Battle of Badr..." |
| `historicalBackground` | `String` | Detailed historical context | "Revealed when..." |

#### Naming & Classification
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `alternateNames` | `List<String>` | Other names for the surah | ["Ummul Kitab", "As-Sab'ul Mathani"] |
| `primaryTheme` | `String` | Main theme/topic | "Prayer and Guidance" |
| `subThemes` | `List<String>` | Secondary themes | ["Tawhid", "Worship"] |
| `keyMessage` | `String` | Central message | "The essence of worship..." |

#### Structure & Location
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `startJuz` | `int` | Starting Juz number | 1 |
| `endJuz` | `int` | Ending Juz number | 3 |
| `startPage` | `int` | Starting page in Mushaf | 2 |
| `endPage` | `int` | Ending page in Mushaf | 49 |
| `hasBasmala` | `boolean` | Begins with Bismillah | true (most surahs) |
| `rukuCount` | `int` | Number of Ruku (sections) | 40 |

#### Special Features
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `sajdahCount` | `int` | Number of sajdah verses | 1 |
| `famousAyats` | `List<String>` | Well-known verses | ["2:255", "2:286"] |
| `relatedSurahs` | `List<String>` | Thematically related surahs | ["Al-Imran"] |

#### Analytics
| Field | Type | Description | Calculation |
|-------|------|-------------|-------------|
| `totalWords` | `int` | Total word count | Sum of all ayat words |
| `totalLetters` | `int` | Total letter count | Sum of all ayat letters |
| `estimatedReadingTime` | `double` | Total reading time (seconds) | Sum of all ayat reading times |
| `letterFrequency` | `Map<String,Integer>` | Letter frequency analysis | Character distribution |

#### Resources
| Field | Type | Description | Example |
|-------|------|-------------|---------|
| `audioUrlComplete` | `String` | Complete surah audio | "https://..." |

---

## Usage Examples

### Creating an Ayat with Enhanced Data

```java
Ayat ayat = new Ayat(1, 1, 
    "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
    "Bismillahir Rahmanir Rahim",
    "Dengan nama Allah Yang Maha Pengasih, Maha Penyayang");

// Set location data
ayat.setJuzNumber(1);
ayat.setPageNumber(1);
ayat.setHizbNumber(1);
ayat.setManzilNumber("1");

// Add themes and keywords
ayat.addTheme("Basmalah");
ayat.addTheme("Divine Names");
ayat.addKeyword("Rahman");
ayat.addKeyword("Rahim");
ayat.addKeyword("Allah");

// Set historical context
ayat.setHistoricalContext("Opening verse of the Quran");

// Set sajdah if applicable
ayat.setSajdah(true, "obligatory"); // Only for sajdah verses
```

### Creating a Surah with Enhanced Data

```java
Surah surah = new Surah(1, "الفاتحة", "Al-Fatihah", "The Opening", "Makkiyah", 7);

// Set revelation information
surah.setRevelationOrder(5);
surah.setRevelationPlace("Makkah");
surah.setOccasion("Revealed early in Makkah");

// Add alternate names
surah.addAlternateName("Ummul Kitab");
surah.addAlternateName("As-Sab'ul Mathani");

// Set themes
surah.setPrimaryTheme("Prayer and Guidance");
surah.addSubTheme("Tawhid");
surah.addSubTheme("Worship");

// Set location
surah.setJuzRange(1, 1);
surah.setPageRange(1, 1);
surah.setRukuCount(1);

// Set key information
surah.setKeyMessage("The essence of worship and seeking guidance");
surah.addFamousAyat("1:5");
surah.addRelatedSurah("Al-Baqarah");

// Add verses
surah.addAyat(ayat); // Automatically updates statistics
```

### Querying Enhanced Data

```java
// Find all verses in a specific Juz
for (Surah surah : surahs) {
    for (Ayat ayat : surah.getAyats()) {
        if (ayat.getJuzNumber() == 1) {
            System.out.println(ayat.getReference());
        }
    }
}

// Find verses by theme
for (Surah surah : surahs) {
    for (Ayat ayat : surah.getAyats()) {
        if (ayat.getThemes().contains("Tawhid")) {
            System.out.println(ayat);
        }
    }
}

// Find verses with sajdah
for (Surah surah : surahs) {
    for (Ayat ayat : surah.getAyats()) {
        if (ayat.hasSajdah()) {
            System.out.println(ayat.getReference() + " - " + ayat.getSajdahType());
        }
    }
}

// Get surah statistics
System.out.println("Total words: " + surah.getTotalWords());
System.out.println("Reading time: " + surah.getEstimatedReadingTime() / 60.0 + " minutes");
System.out.println("Themes: " + String.join(", ", surah.getSubThemes()));
```

---

## Data Type Categories

### 1. **Structural Data Types**
Data about the physical organization of the Quran:
- Juz, Hizb, Manzil
- Page numbers
- Ruku sections
- Surah/Ayat numbering

### 2. **Textual Data Types**
Different representations of the text:
- Arabic text
- Transliteration
- Translation
- Word/letter counts

### 3. **Thematic Data Types**
Content classification:
- Themes (Tawhid, Worship, etc.)
- Keywords
- Primary/secondary themes
- Key messages

### 4. **Historical Data Types**
Contextual information:
- Revelation order
- Revelation place
- Occasion of revelation
- Historical background

### 5. **Ritual Data Types**
Information for worship:
- Sajdah indicators
- Sajdah type
- Famous verses for memorization
- Basmalah presence

### 6. **Reference Data Types**
Links to external resources:
- Audio URLs
- Tafsir references
- Related surahs
- Alternate names

### 7. **Analytical Data Types**
Computed metrics:
- Word counts
- Letter counts
- Reading time estimates
- Letter frequency
- Statistical aggregates

---

## Benefits of Enhanced Data Types

### 1. **Comprehensive Search**
- Search by location (Juz, Page, Hizb)
- Search by theme or keyword
- Find related verses
- Filter by revelation type or place

### 2. **Academic Research**
- Statistical analysis
- Thematic studies
- Historical context analysis
- Comparative studies

### 3. **Practical Applications**
- Prayer assistance (sajdah indicators)
- Reading plans (Manzil, Juz)
- Memorization aids (famous verses)
- Time management (reading estimates)

### 4. **Educational Tools**
- Thematic learning
- Historical context
- Tafsir integration
- Multimedia resources (audio)

### 5. **Pattern Recognition**
- Theme frequency analysis
- Keyword co-occurrence
- Letter pattern analysis
- Structural patterns

---

## Running the Demo

To see all enhanced data types in action:

```bash
# Compile
javac -d bin src/models/*.java src/utils/*.java src/EnhancedDataTypesDemo.java

# Run
java -cp bin EnhancedDataTypesDemo
```

The demo showcases:
1. Enhanced Surah information display
2. Enhanced Ayat metadata
3. Search by Juz
4. Search by Theme
5. Search by Keyword
6. Finding Sajdah verses
7. Statistical analysis
8. Thematic analysis

---

## Future Enhancements

Potential additional data types to consider:
- **Recitation styles** (Tajweed rules)
- **Language variations** (multiple translations)
- **Semantic relationships** (word roots, morphology)
- **Cross-references** (similar verses, parallel passages)
- **User annotations** (personal notes, bookmarks)
- **Audio metadata** (reciter, speed, quality)
- **Visual data** (calligraphy styles, illumination)
- **Didactic data** (teaching notes, exercises)

---

## Conclusion

These enhanced data types transform the Islamic Study Case from a simple pattern search tool into a comprehensive Quranic analysis platform. The additions support:
- Academic research
- Educational applications
- Personal study
- Ritual practice
- Statistical analysis
- Thematic exploration

All while maintaining backward compatibility with existing code.
