package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.PronounCase;
import com.thetylos.grammar.enums.Person;
import com.thetylos.grammar.interfaces.WithNumber;

import java.util.Set;

public class PronounGrammarToken extends GrammarToken implements WithNumber {
    private final String subjective;
    private final String objective;
    private final String possessive;
    private final Person person;
    private final Set<Number> numbers;

    public PronounGrammarToken(String subjective, String objective, String possessive, Person person,
                               Set<Number> numbers) {
        super(subjective);
        this.subjective = subjective;
        this.objective = objective;
        this.possessive = possessive;
        this.person = person;
        this.numbers = Set.copyOf(numbers);
    }

    public String getCase(PronounCase pronounCase) {
        return switch (pronounCase) {
            case SUBJECTIVE -> this.subjective;
            case OBJECTIVE -> this.objective;
            case POSSESSIVE -> this.possessive;
        };
    }

    @Override
    public Boolean isNumber(Number number) {
        return this.numbers.contains(number);
    }

    public Person getPersonType() {
        return this.person;
    }
}
