package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.Person;
import com.thetylos.grammar.enums.Transitivity;
import com.thetylos.grammar.enums.VerbForm;

import java.util.EnumSet;

public class VerbGrammarToken extends GrammarToken {
    private final String base;
    private final String thirdPersonSingular;
    private final String pastSimple;
    private final String pastParticiple;
    private final String presentParticiple;
    private final EnumSet<Transitivity> transitives;

    public VerbGrammarToken(String base, String thirdPersonSingular, String pastSimple,
                String pastParticiple, String presentParticiple, EnumSet<Transitivity> transitives) {
        super(base);
        this.base = base;
        this.thirdPersonSingular = thirdPersonSingular;
        this.pastSimple = pastSimple;
        this.pastParticiple = pastParticiple;
        this.presentParticiple = presentParticiple;
        this.transitives = transitives;
    }

    public static VerbGrammarToken regular(String base, EnumSet<Transitivity> transitives) {
        String thirdPerson;
        String past;
        String participle;

        if (base.endsWith("y") && base.length() > 1 && !isVowel(base.charAt(base.length() - 2))) {
            String stem = base.substring(0, base.length() - 1);
            thirdPerson = stem + "ies";
            past = stem + "ied";
            participle = base + "ing";
        } else {
            if (base.endsWith("sh") || base.endsWith("ch") || base.endsWith("x") ||
                base.endsWith("s") || base.endsWith("z") || base.endsWith("o")) {
                thirdPerson = base + "es";
            } else {
                thirdPerson = base + "s";
            }

            if (base.endsWith("e")) {
                past = base + "d";
                participle = base.substring(0, base.length() - 1) + "ing";
            } else {
                past = base + "ed";
                participle = base + "ing";
            }
        }

        return new VerbGrammarToken(base, thirdPerson, past, past, participle, transitives);
    }

    public EnumSet<Transitivity> getTransitives() {
        return this.transitives;
    }

    public boolean is(Transitivity transitivity) {
        return this.transitives.contains(transitivity);
    }

    public String getForm(VerbForm verbForm) {
        switch (verbForm) {
            case BASE:
            case INFINITIVE:
                return this.base;
            case THIRD_PERSON_SINGULAR:
                return this.thirdPersonSingular;
            case PAST_SIMPLE:
                return this.pastSimple;
            case PAST_PARTICIPLE:
                return this.pastParticiple;
            case PRESENT_PARTICIPLE:
                return this.presentParticiple;
            default:
                return this.base;
        }
    }

    public String getFormForSubject(Number number, Person person) {
        if (number == Number.SINGULAR && person == Person.THIRD) {
            return this.thirdPersonSingular;
        }
        return this.base;
    }

    public String getBase() {
        return this.base;
    }
}
