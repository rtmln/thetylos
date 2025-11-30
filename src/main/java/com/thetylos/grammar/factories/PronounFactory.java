package com.thetylos.grammar.factories;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.Person;
import com.thetylos.grammar.enums.PronounCase;
import com.thetylos.grammar.tokens.PronounGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class PronounFactory {
    private static class PronounData {
        String token;
        String subjective;
        String objective;
        String possessive;
        String person;
        Set<String> numbers;
    }

    private static final PronounFactory INSTANCE = new PronounFactory();

    private final Map<String, PronounGrammarToken> pronouns;

    private PronounFactory() {
        this.pronouns = loadPronouns();
    }

    public static PronounFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, PronounGrammarToken> loadPronouns() {
        try (InputStream inputStream = PronounFactory.class.getResourceAsStream("/grammar/Pronouns.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<PronounData>>(){}.getType();
            List<PronounData> pronounDataList = gson.fromJson(reader, listType);

            return pronounDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new PronounGrammarToken(
                        data.subjective,
                        data.objective,
                        data.possessive,
                        Person.valueOf(data.person),
                        data.numbers.stream()
                            .map(Number::valueOf)
                            .collect(Collectors.toSet())
                    )
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Pronouns.json.", e);
        }
    }

    public PronounGrammarToken get(String token) {
        PronounGrammarToken pronoun = pronouns.get(token);
        if (pronoun == null) {
            throw new IllegalArgumentException("No pronoun found for token: " + token + ".");
        }
        return pronoun;
    }

    public Iterable<PronounGrammarToken> getPronouns() {
        return Collections.unmodifiableCollection(pronouns.values());
    }

    public Iterable<PronounGrammarToken> getPronouns(Person person, Number number) {
        return pronouns.values().stream()
            .filter(pronounGrammarToken -> pronounGrammarToken.getPersonType() == person
                    && pronounGrammarToken.isNumber(number))
            .collect(Collectors.toSet());
    }
}
