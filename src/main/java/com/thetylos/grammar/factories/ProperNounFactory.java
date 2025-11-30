package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.ProperNounGrammarToken;
import com.thetylos.grammar.enums.Number;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class ProperNounFactory {
    private static class ProperNounData {
        String token;
    }

    private static final ProperNounFactory INSTANCE = new ProperNounFactory();

    private final Map<String, ProperNounGrammarToken> properNouns;

    private ProperNounFactory() {
        this.properNouns = loadProperNouns();
    }

    public static ProperNounFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, ProperNounGrammarToken> loadProperNouns() {
        try (InputStream inputStream = ProperNounFactory.class.getResourceAsStream("/grammar/ProperNouns.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<ProperNounData>>(){}.getType();
            List<ProperNounData> properNounDataList = gson.fromJson(reader, listType);

            return properNounDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new ProperNounGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load ProperNouns.json.", e);
        }
    }

    public ProperNounGrammarToken get(String token) {
        ProperNounGrammarToken properNounGrammarToken = properNouns.get(token);
        if (properNounGrammarToken == null) {
            throw new IllegalArgumentException("No proper noun found for token: " + token + ".");
        }
        return properNounGrammarToken;
    }

    public Iterable<ProperNounGrammarToken> getProperNouns(Number number) {
        return properNouns.values().stream()
            .filter(properNoun -> properNoun.getNumber() == number)
            .collect(Collectors.toSet());
    }
}
