package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Capitalization;
import com.thetylos.grammar.enums.SentenceRole;

import java.util.HashMap;
import java.util.Map;

public class MetaSentenceToken extends SentenceToken {
    private final String grammarInfo;

    public MetaSentenceToken(String grammarInfo) {
        super(null, createAttributes());
        this.grammarInfo = grammarInfo;
    }

    private static Map<Attribute, Enum<?>> createAttributes() {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.CAPITALIZATION, Capitalization.NOT_CAPITALIZED);
        attributes.put(Attribute.SENTENCE_ROLE, SentenceRole.META);
        return attributes;
    }

    @Override
    public boolean needsSpaceBefore() {
        return false;
    }

    @Override
    public boolean needsSpaceAfter() {
        return false;
    }

    @Override
    public String getText() {
        return "";
    }

    @Override
    public String getTextWithAttributes() {
        return "\n[" + this.grammarInfo + "]";
    }
}
