package com.kmp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class KMPTest {

    @Test
    void testShortString() {
        // I expect "ABC" to appear at index 2 in "ABABC"
        List<Integer> result = KMP.search("ABABC", "ABC");
        assertEquals(List.of(2), result);
    }

    @Test
    void testMediumString() {
        // I know this pattern appears twice — at 10 and 19
        List<Integer> result = KMP.search("ABABDABACDABABCABDABABCABD", "ABABCABD");
        assertEquals(List.of(10, 19), result);
    }

    @Test
    void testLongString() {
        // I constructed this long text — "BCDEF" appears after 1000 A's and after 500 G's
        String text = "A".repeat(1000) + "BCDEF" + "G".repeat(500) + "BCDEF" + "Z".repeat(1000);
        List<Integer> result = KMP.search(text, "BCDEF");
        assertEquals(List.of(1000, 1506), result);
    }

    @Test
    void testNoMatch() {
        // I make sure it returns empty when no match
        assertTrue(KMP.search("hello", "world").isEmpty());
    }

    @Test
    void testEmptyPattern() {
        // I follow the convention: empty pattern matches everywhere
        List<Integer> result = KMP.search("abc", "");
        assertEquals(List.of(0, 1, 2, 3), result);
    }
}