package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringProcessorTest {

    @Test
    public void testRepeatString() {
        assertEquals("abcabcabc", StringProcessor.repeatString("abc", 3));
    }

    @Test
    public void testCountOccurrences() {
        int count = StringProcessor.countOccurrences("бан барабан", "бан");
        assertEquals(2, count);
    }

    @Test
    public void testReplaceDigits() {
        assertEquals("одинодин4 и два", StringProcessor.replaceDigits("114 и 2"));
    }

    @Test
    public void testRemoveEverySecondChar() {
        StringBuilder sb = new StringBuilder("ABCDE");
        StringProcessor.removeEverySecondChar(sb);
        assertEquals("ACE", sb.toString());
    }

    @Test
    public void testReverseWords() {
        String result = StringProcessor.reverseWords("aaa  bb cc  ");
        assertEquals("cc  bb aaa  ", result);
    }

    @Test
    public void testReplaceHexWithDecimal() {
        assertEquals("Васе 16 17 лет", StringProcessor.replaceHexWithDecimal("Васе 0x00000010 0x00000011 лет"));
    }
}