package com.changwenting.breezenotes;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class NoteTextTest {
    @Test public void nullBecomesEmpty() { assertEquals("", NoteText.normalize(null)); }
    @Test public void trimsWhitespace() { assertEquals("hello", NoteText.normalize("  hello \n")); }
    @Test public void keepsChinese() { assertEquals("今天的灵感", NoteText.normalize("今天的灵感")); }
    @Test public void limitsLength() {
        char[] chars = new char[1200];
        java.util.Arrays.fill(chars, 'a');
        assertEquals(1000, NoteText.normalize(new String(chars)).length());
    }
    @Test public void doesNotSplitSurrogatePair() {
        char[] chars = new char[999];
        java.util.Arrays.fill(chars, 'a');
        assertEquals(999, NoteText.normalize(new String(chars) + "\uD83D\uDE00extra").length());
    }
}
