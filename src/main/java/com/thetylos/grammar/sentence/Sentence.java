package com.thetylos.grammar.sentence;

import com.thetylos.grammar.sentence.tokens.SentenceToken;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sentence {
    private static final char SPACE = ' ';
    private final List<SentenceToken> tokens;

    public Sentence() {
        this.tokens = new ArrayList<>();
    }

    public List<SentenceToken> getTokens() {
        return Collections.unmodifiableList(tokens);
    }

    public void addToken(SentenceToken token) {
        tokens.add(token);
    }

    public String getText() {
        StringBuilder sb = new StringBuilder();

        tokens.forEach(token -> {
            if (!token.needsSpaceBefore()) {
                if (!sb.isEmpty() && sb.charAt(sb.length() - 1) == SPACE) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
            sb.append(token.getText());
            if (token.needsSpaceAfter()) {
                sb.append(SPACE);
            }
        });

        if (!sb.isEmpty()) {
            char first = sb.charAt(0);
            sb.setCharAt(0, Character.toUpperCase(first));
        }

        return sb.toString();
    }

    public String getTextWithGrammarInfo() {
        StringBuilder sb = new StringBuilder();

        tokens.forEach(token -> {
            sb.append(token.getTextWithAttributes());
            sb.append(" ");
        });

        if (!sb.isEmpty()) {
            char first = sb.charAt(0);
            sb.setCharAt(0, Character.toUpperCase(first));
        }

        if (!sb.isEmpty()) {
            sb.setLength(sb.length() - 1);
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return getTextWithGrammarInfo();
    }
}
