package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Countability;
import com.thetylos.grammar.tokens.NounGrammarToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.sentence.tokens.NounSentenceToken;
import com.thetylos.grammar.factories.NounFactory;

import java.util.HashMap;
import java.util.Map;

public class NounGrammarTreeNode extends GrammarTreeNode {
    public NounGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        this.tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        Countability countability = (Countability) attributes.get(Attribute.COUNTABILITY);

        for (NounGrammarToken nounGrammarToken : NounFactory.getInstance().getNouns(countability)) {
            NounSentenceToken countableSentenceToken = new NounSentenceToken(nounGrammarToken, attributes);
            sentenceTokens.put(countableSentenceToken.getText(), countableSentenceToken);
        }

        return sentenceTokens;
    }
}
