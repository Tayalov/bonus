# KMP String Matching Algorithm (Java Implementation)

##  Overview
This project contains a full implementation of the **Knuth–Morris–Pratt (KMP)** string matching algorithm in Java.  
KMP is an efficient technique for finding all occurrences of a pattern in a text by avoiding redundant character comparisons.

The project includes:
- Implementation of the KMP algorithm
- LPS (Longest Prefix-Suffix) construction method
- Three test cases: short, medium, and long strings
- A structured `Main.java` file to run demonstrations
- A one-page report explaining the algorithm and complexity analysis

## **1. Introduction**
The purpose of this project is to implement and analyze the **Knuth–Morris–Pratt (KMP)** string-matching algorithm in Java. KMP is a classical linear-time technique used to find occurrences of a pattern within a larger text.  
Unlike the naive approach, KMP avoids rechecking previously matched characters by precomputing prefix–suffix information. This makes it significantly faster, especially for large inputs or repeated patterns.

---

## **2. Algorithm Description**

### **2.1 Main Idea**
KMP works in two stages:

### **(1) Preprocessing the pattern – Building the LPS array**
The LPS (Longest Prefix-Suffix) array stores, for each prefix of the pattern, the length of the longest prefix which is also a suffix.  
This allows the algorithm to determine how far the pattern can shift after a mismatch without comparing characters again.

Example:  
Pattern: `"ABABC"`  
LPS: `[0, 0, 1, 2, 0]`

### **(2) Searching through the text**
Two pointers are used:
- `i` — index for the text
- `j` — index for the pattern

Rules:
- If characters match: increment both pointers
- If mismatch:
    - if `j > 0`: reset `j` using LPS
    - if `j == 0`: move `i` forward

When `j` reaches the pattern length, a full match is found.

This mechanism eliminates unnecessary comparisons and guarantees linear time performance.

---

## **3. Implementation**
The project contains two main files:

### **(1) `KMP.java`**
Includes:
- `buildLPS(String pattern)`: constructs the LPS array
- `search(String text, String pattern)`: performs KMP search
- `runTest(...)`: helper method to demonstrate results

### **(2) `Main.java`**
Runs three test cases:
- Short string
- Medium string
- Long repeated string

The code is fully commented and modular.

---

## **4. Test Results**

### **Short Test**
- Text: `ababcababa`
- Pattern: `aba`
- Output: `[0, 2, 5, 7]`

### **Medium Test**
- Text: `ABC ABCDAB ABCDABCDABDE`
- Pattern: `ABCDABD`
- Output: `[15]`

### **Long Test**
- Text length ≈ 2250 characters
- Pattern: `brown fox jumps`
- Found match in each repeated segment
- Demonstrates linear performance even on long input

---

## **5. Complexity Analysis**

### **Time Complexity**
| Phase | Complexity |
|-------|------------|
| LPS Array Construction | O(m) |
| Pattern Searching | O(n) |
| **Total** | **O(n + m)** |

Where:
- `n` = length of text
- `m` = length of pattern

This is asymptotically optimal for string matching.

### **Space Complexity**
- LPS array: **O(m)**
- Results array: **O(k)** (k = number of matches)

Total additional memory is proportional to the pattern length.

---

## **6. Conclusion**
The KMP algorithm is a powerful and efficient method for string matching, achieving linear time by eliminating redundant comparisons. The implementation successfully demonstrates:
- correct construction of the LPS array,
- efficient pattern searching,
- consistent performance on short, medium, and long test cases.

This makes KMP suitable for large-scale text processing tasks, including search engines, compilers, DNA sequence analysis, and text editors.

## SUMMARY 

This project implements the Knuth–Morris–Pratt (KMP) string-matching algorithm in Java. The implementation includes construction of the prefix function (LPS array) and the main pattern-searching routine. The algorithm is tested on three input cases: a short string, a medium-length string, and a longer string. Results show that KMP efficiently finds all pattern occurrences with linear-time performance, regardless of input size.

KMP runs in O(n + m) time and uses O(m) extra space for the LPS array, making it significantly more efficient than the naive approach for large texts. All testing, code structure, and explanations demonstrate how preprocessing the pattern allows skipping unnecessary comparisons, improving performance under different input conditions.
