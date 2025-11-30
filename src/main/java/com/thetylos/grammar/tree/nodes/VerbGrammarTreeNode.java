package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.tokens.VerbGrammarToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.sentence.tokens.VerbSentenceToken;
import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.factories.VerbFactory;

import java.util.HashMap;
import java.util.Map;

public class VerbGrammarTreeNode extends GrammarTreeNode {

    public VerbGrammarTreeNode(GrammarTreeNode parentNode, Map<Attribute, Enum<?>> attributes) {
        super(parentNode, attributes);
        this.tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        Transitivity transitivity = (Transitivity) attributes.get(Attribute.TRANSITIVITY);

        for (VerbGrammarToken verbGrammarToken : VerbFactory.getInstance().getVerbs()) {
            if (transitivity != null && !verbGrammarToken.is(transitivity)) {
                continue;
            }
            VerbSentenceToken verbSentenceToken = new VerbSentenceToken(verbGrammarToken, attributes);
            sentenceTokens.put(verbSentenceToken.getText(), verbSentenceToken);
        }

        return sentenceTokens;
    }
}
