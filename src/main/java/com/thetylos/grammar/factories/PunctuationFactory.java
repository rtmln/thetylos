package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.PunctuationGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class PunctuationFactory {
    private static class PunctuationData {
        String token;
    }

    private static final PunctuationFactory INSTANCE = new PunctuationFactory();

    private final Map<String, PunctuationGrammarToken> punctuations;

    private PunctuationFactory() {
        this.punctuations = loadPunctuation();
    }

    public static PunctuationFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, PunctuationGrammarToken> loadPunctuation() {
        try (InputStream inputStream = PunctuationFactory.class.getResourceAsStream("/grammar/Punctuation.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<PunctuationData>>(){}.getType();
            List<PunctuationData> punctuationDataList = gson.fromJson(reader, listType);

            return punctuationDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new PunctuationGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Punctuation.json.", e);
        }
    }

    public PunctuationGrammarToken get(String token) {
        PunctuationGrammarToken punctuationGrammarToken = punctuations.get(token);
        if (punctuationGrammarToken == null) {
            throw new IllegalArgumentException("No punctuation found for token: " + token + ".");
        }
        return punctuationGrammarToken;
    }
}
