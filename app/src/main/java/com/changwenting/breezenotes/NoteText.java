package com.changwenting.breezenotes;

/** Pure Java note normalization shared by app and unit tests. */
public final class NoteText {
    public static final int MAX_LENGTH = 1000;
    private NoteText() { }
    public static String normalize(String text) {
        if (text == null) return "";
        String value = text.trim();
        if (value.length() <= MAX_LENGTH) return value;
        int end = MAX_LENGTH;
        if (Character.isHighSurrogate(value.charAt(end - 1))) end--;
        return value.substring(0, end);
    }
}
