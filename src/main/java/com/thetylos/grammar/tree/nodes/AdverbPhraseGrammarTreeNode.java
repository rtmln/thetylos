package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.tokens.AdverbPhraseGrammarToken;
import com.thetylos.grammar.sentence.tokens.AdverbPhraseSentenceToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.factories.AdverbPhraseFactory;

import java.util.HashMap;
import java.util.Map;

public class AdverbPhraseGrammarTreeNode extends GrammarTreeNode {

    public AdverbPhraseGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        tokens = compileSentenceTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileSentenceTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        for (AdverbPhraseGrammarToken adverbPhraseGrammarToken : AdverbPhraseFactory.getInstance().getAdverbPhrases()) {
            AdverbPhraseSentenceToken adverbPhraseToken = new AdverbPhraseSentenceToken(adverbPhraseGrammarToken, attributes);
            sentenceTokens.put(adverbPhraseToken.getText(), adverbPhraseToken);
        }
        return sentenceTokens;
    }
}
