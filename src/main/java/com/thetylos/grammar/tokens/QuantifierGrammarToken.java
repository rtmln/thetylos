package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.Countability;
import com.thetylos.grammar.interfaces.WithCountability;
import com.thetylos.grammar.interfaces.WithNumber;

import java.util.Set;

public class QuantifierGrammarToken extends GrammarToken implements WithCountability, WithNumber {
    private final Set<Countability> countabilities;
    private final Set<Number> numbers;

    public QuantifierGrammarToken(String text, Set<Countability> countabilities, Set<Number> numbers) {
        super(text);
        this.countabilities = Set.copyOf(countabilities);
        this.numbers = Set.copyOf(numbers);
    }

    @Override
    public Boolean isNumber(Number number) {
        return this.numbers.contains(number);
    }

    @Override
    public Boolean isCountability(Countability countability) {
        return this.countabilities.contains(countability);
    }
}
