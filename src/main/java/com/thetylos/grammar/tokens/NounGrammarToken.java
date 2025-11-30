package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.*;

import java.util.HashSet;
import java.util.Set;

public class NounGrammarToken extends GrammarToken {
    private final String plural;
    private final Set<Countability> countabilities;
    private final Set<Register> registers;
    private final Phoneme firstPhoneme;

    public NounGrammarToken(String text, Phoneme firstPhoneme, Set<Countability> countabilities) {
        super(text);
        this.firstPhoneme = firstPhoneme;
        plural = null;
        this.countabilities = Set.copyOf(countabilities);
        this.registers = new HashSet<>();
    }

    public NounGrammarToken(String text, Phoneme firstPhoneme, Set<Countability> countabilities, Set<Register> registers) {
        super(text);
        this.firstPhoneme = firstPhoneme;
        plural = null;
        this.countabilities = Set.copyOf(countabilities);
        this.registers = Set.copyOf(registers);
    }

    public NounGrammarToken(String singular, String plural, Phoneme firstPhoneme, Set<Countability> countabilities) {
        super(singular);
        this.plural = plural;
        this.firstPhoneme = firstPhoneme;
        this.countabilities = Set.copyOf(countabilities);
        this.registers = new HashSet<>();
    }

    private String getPluralForm() {
        if (this.plural != null) {
            return this.plural;
        }

        String singular = getText();

        if (singular.endsWith("s") || singular.endsWith("x") ||
            singular.endsWith("z") || singular.endsWith("ch") ||
            singular.endsWith("sh")) {
            return singular + "es";
        } else if (singular.endsWith("y") && singular.length() > 1 &&
                   !isVowel(singular.charAt(singular.length() - 2))) {
            return singular.substring(0, singular.length() - 1) + "ies";
        } else {
            return singular + "s";
        }
    }

    public String getForm(Number number) {
        if (isCountability(Countability.UNCOUNTABLE) || Number.SINGULAR == number) {
            return getText();
        } else {
            return getPluralForm();
        }
    }

    public Boolean isCountability(Countability countability) {
        return this.countabilities.contains(countability);
    }

    public Phoneme getFirstPhoneme() {
        return this.firstPhoneme;
    }
}
