package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.Person;
import com.thetylos.grammar.enums.TenseTime;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Triple {
    public final Person person;
    public final Number number;
    public final TenseTime tenseTime;
    public Triple(Person person, Number number, TenseTime tenseTime) {
        this.person = person;
        this.number = number;
        this.tenseTime = tenseTime;
    }

    @Override
    public int hashCode() {
        return Objects.hash(person, number, tenseTime);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Triple triple = (Triple) o;
        return person == triple.person && number == triple.number && tenseTime == triple.tenseTime;
    }
}

public class ToBeVerbGrammarToken extends GrammarToken {
    private final Map<Triple, String> forms = new HashMap<>();
    private final String base = "be";

    public ToBeVerbGrammarToken() {
        super("to be");
        this.forms.put(new Triple(Person.FIRST, Number.SINGULAR, TenseTime.PRESENT), "am");
        this.forms.put(new Triple(Person.FIRST, Number.PLURAL, TenseTime.PRESENT), "are");
        this.forms.put(new Triple(Person.SECOND, Number.SINGULAR, TenseTime.PRESENT), "are");
        this.forms.put(new Triple(Person.SECOND, Number.PLURAL, TenseTime.PRESENT), "are");
        this.forms.put(new Triple(Person.THIRD, Number.SINGULAR, TenseTime.PRESENT), "is");
        this.forms.put(new Triple(Person.THIRD, Number.PLURAL, TenseTime.PRESENT), "are");

        this.forms.put(new Triple(Person.FIRST, Number.SINGULAR, TenseTime.PAST), "was");
        this.forms.put(new Triple(Person.FIRST, Number.PLURAL, TenseTime.PAST), "were");
        this.forms.put(new Triple(Person.SECOND, Number.SINGULAR, TenseTime.PAST), "were");
        this.forms.put(new Triple(Person.SECOND, Number.PLURAL, TenseTime.PAST), "were");
        this.forms.put(new Triple(Person.THIRD, Number.SINGULAR, TenseTime.PAST), "was");
        this.forms.put(new Triple(Person.THIRD, Number.PLURAL, TenseTime.PAST), "were");

        this.forms.put(new Triple(Person.FIRST, Number.SINGULAR, TenseTime.FUTURE), "will be");
        this.forms.put(new Triple(Person.FIRST, Number.PLURAL, TenseTime.FUTURE), "will be");
        this.forms.put(new Triple(Person.SECOND, Number.SINGULAR, TenseTime.FUTURE), "will be");
        this.forms.put(new Triple(Person.SECOND, Number.PLURAL, TenseTime.FUTURE), "will be");
        this.forms.put(new Triple(Person.THIRD, Number.SINGULAR, TenseTime.FUTURE), "will be");
        this.forms.put(new Triple(Person.THIRD, Number.PLURAL, TenseTime.FUTURE), "will be");
    }

    public String getForm(Person person, Number number, TenseTime tenseTime) {
        return this.forms.getOrDefault(new Triple(person, number, tenseTime), base);
    }
}
