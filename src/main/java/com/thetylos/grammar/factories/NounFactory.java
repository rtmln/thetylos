package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.NounGrammarToken;
import com.thetylos.grammar.enums.Countability;
import com.thetylos.grammar.enums.Phoneme;
import com.thetylos.grammar.enums.Register;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class NounFactory {
    private static class NounData {
        String token;
        String singular;
        String plural;
        String firstPhoneme;
        Set<String> countabilities;
        Set<String> registers;
    }

    private static final NounFactory INSTANCE = new NounFactory();

    private final Map<String, NounGrammarToken> nouns;

    private NounFactory() {
        this.nouns = loadNouns();
    }

    public static NounFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, NounGrammarToken> loadNouns() {
        try (InputStream inputStream = NounFactory.class.getResourceAsStream("/grammar/Nouns.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<NounData>>(){}.getType();
            List<NounData> nounDataList = gson.fromJson(reader, listType);

            return nounDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    this::createNounToken
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Nouns.json.", e);
        }
    }

    private NounGrammarToken createNounToken(NounData data) {
        Set<Countability> countabilities = data.countabilities.stream()
            .map(Countability::valueOf)
            .collect(Collectors.toSet());

        Phoneme phoneme = Phoneme.valueOf(data.firstPhoneme);

        if (data.registers != null && !data.registers.isEmpty()) {
            Set<Register> registerSet = data.registers.stream()
                .map(Register::valueOf)
                .collect(Collectors.toSet());
            return new NounGrammarToken(data.singular, phoneme, countabilities, registerSet);
        } else if (data.plural != null) {
            return new NounGrammarToken(data.singular, data.plural, phoneme, countabilities);
        } else {
            return new NounGrammarToken(data.singular, phoneme, countabilities);
        }
    }

    public NounGrammarToken get(String token) {
        NounGrammarToken nounGrammarToken = nouns.get(token);
        if (nounGrammarToken == null) {
            throw new IllegalArgumentException("No noun found for token: " + token + ".");
        }
        return nounGrammarToken;
    }

    public Iterable<NounGrammarToken> getNouns(Countability countability) {
        return nouns.values().stream()
                .filter(nounGrammarToken -> nounGrammarToken.isCountability(countability))
                .collect(Collectors.toSet());
    }
}
