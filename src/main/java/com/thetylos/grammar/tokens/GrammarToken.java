package com.thetylos.grammar.tokens;

public class GrammarToken {
    private final String text;

    public GrammarToken(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public static boolean isVowel(char character) {
        return "aeiouAEIOU".indexOf(character) >= 0;
    }
}
