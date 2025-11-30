package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.tokens.AdjectiveGrammarToken;
import com.thetylos.grammar.sentence.tokens.AdjectiveSentenceToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.factories.AdjectiveFactory;

import java.util.HashMap;
import java.util.Map;

public class AdjectiveGrammarTreeNode extends GrammarTreeNode {
    public AdjectiveGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        for (AdjectiveGrammarToken adjectiveGrammarToken : AdjectiveFactory.getInstance().getAdjectives()) {
            AdjectiveSentenceToken adjectiveToken = new AdjectiveSentenceToken(adjectiveGrammarToken, attributes);
            sentenceTokens.put(adjectiveToken.getText(), adjectiveToken);
        }
        return sentenceTokens;
    }
}
