package com.thetylos.grammar.enums;

import com.thetylos.grammar.enums.Person;

import com.thetylos.grammar.enums.Number;

public enum VerbForm {
    BASE("base"),
    THIRD_PERSON_SINGULAR("third singular"),
    PAST_SIMPLE("past"),
    PAST_PARTICIPLE("past participle"),
    PRESENT_PARTICIPLE("present participle"),
    INFINITIVE("infinitive");

    private final String displayName;

    VerbForm(String displayName) {
        this.displayName = displayName;
    }

    public static VerbForm from(Number number, Person person, TenseTime tenseTime, TenseAspect tenseAspect) {
        if (tenseTime == TenseTime.PRESENT) {
            if (tenseAspect == TenseAspect.SIMPLE) {
                if (person == Person.THIRD && number == Number.SINGULAR) {
                    return THIRD_PERSON_SINGULAR;
                } else {
                    return BASE;
                }
            } else if (tenseAspect == TenseAspect.CONTINUOUS) {
                return PRESENT_PARTICIPLE;
            }
        } else if (tenseTime == TenseTime.PAST) {
            if (tenseAspect == TenseAspect.SIMPLE) {
                return PAST_SIMPLE;
            } else if (tenseAspect == TenseAspect.PERFECT) {
                return PAST_PARTICIPLE;
            }
        }
        throw new IllegalArgumentException("Invalid combination of tense and aspect");
    }

    @Override
    public String toString() {
        return displayName;
    }
}
