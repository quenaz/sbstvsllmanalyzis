package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class StringProcessorLLMTest {

    private final StringProcessor processor = new StringProcessor();

    @Test
    public void testReverseNormal() {
        assertEquals("cba", processor.reverse("abc"));
    }

    @Test
    public void testReverseEmpty() {
        assertEquals("", processor.reverse(""));
    }

    @Test
    public void testReverseNull() {
        assertNull(processor.reverse(null));
    }

    @Test
    public void testIsPalindromeTrue() {
        assertTrue(processor.isPalindrome("Aba"));
        assertTrue(processor.isPalindrome("race car"));
    }

    @Test
    public void testIsPalindromeFalse() {
        assertFalse(processor.isPalindrome("hello"));
    }

    @Test
    public void testIsPalindromeEmpty() {
        assertTrue(processor.isPalindrome(""));
    }

    @Test
    public void testIsPalindromeNull() {
        assertFalse(processor.isPalindrome(null));
    }

    @Test
    public void testCountVowels() {
        assertEquals(3, processor.countVowels("Hello World"));
        assertEquals(0, processor.countVowels("bcd"));
        assertEquals(0, processor.countVowels(null));
    }

    @Test
    public void testTruncateNormal() {
        assertEquals("Hello...", processor.truncate("Hello World", 8));
    }

    @Test
    public void testTruncateShort() {
        assertEquals("Hello", processor.truncate("Hello", 10));
    }

    @Test
    public void testTruncateNull() {
        assertNull(processor.truncate(null, 5));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTruncateNegativeLength() {
        processor.truncate("abc", -1);
    }

    @Test
    public void testTruncateVeryShort() {
        assertEquals("He", processor.truncate("Hello", 2));
    }
}
