package com.thetylos.grammar.factories;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.QuantifierGrammarToken;
import com.thetylos.grammar.enums.Countability;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class QuantifierFactory {
    private static class QuantifierData {
        String token;
        Set<String> countabilities;
        Set<String> numbers;
    }

    private static final QuantifierFactory INSTANCE = new QuantifierFactory();

    private final Set<QuantifierGrammarToken> quantifiers;

    private QuantifierFactory() {
        this.quantifiers = loadQuantifiers();
    }

    public static QuantifierFactory getInstance() {
        return INSTANCE;
    }

    private Set<QuantifierGrammarToken> loadQuantifiers() {
        try (InputStream inputStream = QuantifierFactory.class.getResourceAsStream("/grammar/Quantifiers.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<QuantifierData>>(){}.getType();
            List<QuantifierData> quantifierDataList = gson.fromJson(reader, listType);

            return quantifierDataList.stream()
                .map(data -> {
                    Set<Countability> countabilities = data.countabilities.stream()
                        .map(Countability::valueOf)
                        .collect(Collectors.toSet());
                    Set<Number> numbers = data.numbers.stream()
                        .map(Number::valueOf)
                        .collect(Collectors.toSet());
                    return new QuantifierGrammarToken(
                        data.token,
                        countabilities,
                        numbers
                    );
                })
                .collect(Collectors.toSet());
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Quantifiers.json.", e);
        }
    }

    public QuantifierGrammarToken get(String token) {
        return quantifiers.stream()
            .filter(quantifier -> quantifier.getText().equals(token))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No quantifier found for token: " + token + "."));
    }

    public Iterable<QuantifierGrammarToken> getQuantifiers(Number number, Countability countability) {
        return quantifiers.stream()
            .filter(quantifier -> quantifier.isNumber(number))
            .filter(quantifier -> quantifier.isCountability(countability))
            .collect(Collectors.toSet());
    }
}
