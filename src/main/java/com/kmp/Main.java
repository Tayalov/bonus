package com.kmp;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        runDemo();
    }

    private static void runDemo() {
        System.out.println("My KMP Algorithm — Demo\n");

        // I test with three different sizes to show scalability
        test("ABABC", "ABC", "Short Strings");
        test("ABABDABACDABABCABDABABCABD", "ABABCABD", "Medium Strings");

        // I built a long string to simulate real-world large input
        String longText = "A".repeat(1000) + "BCDEF" + "G".repeat(500) + "BCDEF" + "Z".repeat(1000);
        test(longText, "BCDEF", "Long Strings");
    }

    private static void test(String text, String pattern, String title) {
        System.out.println("=== " + title + " ===");
        System.out.println("Text:    " + truncate(text, 60));
        System.out.println("Pattern: " + pattern);
        List<Integer> result = KMP.search(text, pattern);
        System.out.println("Result:  " + (result.isEmpty() ? "Not found" : "Found at: " + result));
        System.out.println("Text length: " + text.length() + ", Pattern length: " + pattern.length() + "\n");
    }

    // I wrote this helper to avoid printing huge strings
    private static String truncate(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max) + "...";
    }
}