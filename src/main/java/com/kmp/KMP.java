package com.kmp;

import java.util.ArrayList;
import java.util.List;

public class KMP {

    public static int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0; // This tracks the length of the previous longest prefix-suffix
        lps[0] = 0;  // The first element is always 0

        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                // Characters match — extend the prefix
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    // No match, but we have a fallback — go back using LPS
                    len = lps[len - 1];
                } else {
                    // No fallback — this position has no prefix-suffix
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static List<Integer> search(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        // I handle empty pattern — it matches at every position (including after last char)
        if (m == 0) {
            for (int i = 0; i <= n; i++) indices.add(i);
            return indices;
        }
        if (n == 0 || m > n) return indices; // Can't find longer pattern in shorter text

        int[] lps = computeLPS(pattern);
        int i = 0; // My pointer in the text
        int j = 0; // My pointer in the pattern

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == m) {
                // I found a match!
                indices.add(i - j);
                j = lps[j - 1]; // I continue to check for overlapping matches
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                // Mismatch — I use LPS to skip ahead
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++; // No progress in pattern — move text pointer
                }
            }
        }
        return indices;
    }
}