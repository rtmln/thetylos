package com.thetylos.grammar.factories;

import com.thetylos.grammar.enums.Transitivity;
import com.thetylos.grammar.tokens.VerbGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class VerbFactory {
    private static class VerbData {
        String token;
        String infinitive;
        Boolean regular;
        String thirdPersonSingular;
        String pastSimple;
        String pastParticiple;
        String presentParticiple;
        Set<String> transitivity;
    }

    private static final VerbFactory INSTANCE = new VerbFactory();

    private final Map<String, VerbGrammarToken> verbs;

    private VerbFactory() {
        this.verbs = loadVerbs();
    }

    public static VerbFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, VerbGrammarToken> loadVerbs() {
        try (InputStream inputStream = VerbFactory.class.getResourceAsStream("/grammar/Verbs.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<VerbData>>(){}.getType();
            List<VerbData> verbDataList = gson.fromJson(reader, listType);

            return verbDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    this::createVerbToken
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Verbs.json.", e);
        }
    }

    private VerbGrammarToken createVerbToken(VerbData data) {
        EnumSet<Transitivity> transitivitySet = data.transitivity.stream()
            .map(Transitivity::valueOf)
            .collect(Collectors.toCollection(() -> EnumSet.noneOf(Transitivity.class)));

        if (data.regular != null && data.regular) {
            return VerbGrammarToken.regular(data.infinitive, transitivitySet);
        } else {
            return new VerbGrammarToken(
                data.infinitive,
                data.thirdPersonSingular,
                data.pastSimple,
                data.pastParticiple,
                data.presentParticiple,
                transitivitySet
            );
        }
    }

    public VerbGrammarToken get(String token) {
        VerbGrammarToken verbGrammarToken = verbs.get(token);
        if (verbGrammarToken == null) {
            throw new IllegalArgumentException("No verb found for token: " + token + ".");
        }
        return verbGrammarToken;
    }

    public Iterable<VerbGrammarToken> getVerbs() {
        return Collections.unmodifiableCollection(verbs.values());
    }
}
