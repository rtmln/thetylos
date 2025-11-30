package com.thetylos.grammar.factories;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.NumberGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class NumberFactory {
    private static class NumberData {
        String token;
        String numeral;
        String number;
    }

    private static final NumberFactory INSTANCE = new NumberFactory();

    private final Map<String, NumberGrammarToken> numbers;

    private NumberFactory() {
        this.numbers = loadNumbers();
    }

    public static NumberFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, NumberGrammarToken> loadNumbers() {
        try (InputStream inputStream = NumberFactory.class.getResourceAsStream("/grammar/Numbers.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<NumberData>>(){}.getType();
            List<NumberData> numberDataList = gson.fromJson(reader, listType);

            return numberDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new NumberGrammarToken(data.token, data.numeral, Number.valueOf(data.number))
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Numbers.json.", e);
        }
    }

    public NumberGrammarToken get(String token) {
        NumberGrammarToken numberGrammarToken = numbers.get(token);
        if (numberGrammarToken == null) {
            throw new IllegalArgumentException("No number found for token: " + token + ".");
        }
        return numberGrammarToken;
    }

    public Iterable<NumberGrammarToken> getNumbers(Number number) {
        return numbers.values().stream()
            .filter(numberGrammarToken -> numberGrammarToken.isNumber(number))
            .collect(Collectors.toSet());
    }
}
