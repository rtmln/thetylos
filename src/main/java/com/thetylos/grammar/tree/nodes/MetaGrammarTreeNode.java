package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Relationship;
import com.thetylos.grammar.sentence.tokens.MetaSentenceToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.tokens.GrammarToken;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MetaGrammarTreeNode extends GrammarTreeNode {
    private final Relationships relationships;
    private final Map<GrammarTreeNode, GrammarToken> defaultTokens;
    private String grammarInfo;

    public MetaGrammarTreeNode(GrammarTreeNode parent, String grammarInfo, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        this.relationships = new Relationships();
        this.defaultTokens = new HashMap<>();
        this.grammarInfo = grammarInfo;
        this.tokens = compileTokens(grammarInfo);
    }

    private static Map<String, SentenceToken> compileTokens(String grammarInfo) {
        Map<String, SentenceToken> sentenceTokens = new HashMap<>();
        MetaSentenceToken token = new MetaSentenceToken(grammarInfo);
        sentenceTokens.put(grammarInfo, token);
        return sentenceTokens;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MetaGrammarTreeNode other = (MetaGrammarTreeNode) obj;
        return Objects.equals(this.grammarInfo, other.grammarInfo)
                && Objects.equals(this.relationships, other.relationships)
                && Objects.equals(this.defaultTokens, other.defaultTokens);
    }

    public void add(GrammarTreeNode grammarTreeNode1, GrammarTreeNode grammarTreeNode2, Relationship relationship) {
        this.relationships.add(grammarTreeNode1, relationship, grammarTreeNode2);
    }

    public void add(GrammarTreeNode grammarTreeNode, GrammarToken defaultToken) {
        this.defaultTokens.put(grammarTreeNode, defaultToken);
    }

    public Relationships getRelationships() {
        return this.relationships;
    }

    public GrammarToken getDefaultGrammarToken(GrammarTreeNode grammarTreeNode) {
        return this.defaultTokens.get(grammarTreeNode);
    }
}
