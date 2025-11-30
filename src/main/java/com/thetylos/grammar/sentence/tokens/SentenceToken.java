package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Capitalization;

import java.util.HashMap;
import java.util.Map;

public abstract class SentenceToken {
    protected GrammarToken grammarToken;
    private final Map<Attribute, Enum<?>> attributes = new HashMap<>();

    public SentenceToken(GrammarToken grammarToken, Map<Attribute, Enum<?>> attributes) {
        this.grammarToken = grammarToken;
        this.attributes.putAll(attributes);
    }

    public void setAttribute(Attribute attribute, Enum<?> value) {
        this.attributes.put(attribute, value);
    }

    public Enum<?> getAttribute(Attribute attribute) {
        return this.attributes.get(attribute);
    }

    public GrammarToken getGrammarToken() {
        return this.grammarToken;
    }

    public String getText() {
        return applyCapitalization(this.grammarToken.getText());
    }

    public String applyCapitalization(String text) {
        if (text == null || text.isBlank()) {
            return text;
        }
        if (getAttribute(Attribute.CAPITALIZATION) == Capitalization.NOT_CAPITALIZED) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public String getTextWithAttributes() {
        StringBuilder sb = new StringBuilder(getText());
        sb.append(" [");
        for (Map.Entry<Attribute, Enum<?>> entry : attributes.entrySet()) {
            sb.append(entry.getValue()).append(", ");
        }
        sb.delete(sb.length() - 2, sb.length());
        sb.append("]");
        return sb.toString();
    }

    @Override
    public String toString() {
        return getTextWithAttributes();
    }

    public boolean needsSpaceBefore() {
        return true;
    }

    public boolean needsSpaceAfter() {
        return true;
    }
}
