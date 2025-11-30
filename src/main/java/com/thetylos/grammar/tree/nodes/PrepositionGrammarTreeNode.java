package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.tokens.PrepositionGrammarToken;
import com.thetylos.grammar.sentence.tokens.PrepositionSentenceToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.factories.PrepositionFactory;

import java.util.HashMap;
import java.util.Map;

public class PrepositionGrammarTreeNode extends GrammarTreeNode {
    public PrepositionGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        for (PrepositionGrammarToken prepositionGrammarToken : PrepositionFactory.getInstance().getPrepositions()) {
            PrepositionSentenceToken prepositionToken = new PrepositionSentenceToken(prepositionGrammarToken, attributes);
            sentenceTokens.put(prepositionToken.getText(), prepositionToken);
        }
        return sentenceTokens;
    }
}
