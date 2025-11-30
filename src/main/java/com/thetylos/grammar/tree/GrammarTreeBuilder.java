package com.thetylos.grammar.tree;

import com.thetylos.grammar.enums.Person;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tree.nodes.*;
import com.thetylos.grammar.enums.*;

import java.util.HashMap;
import java.util.Map;


public class GrammarTreeBuilder {
    private GrammarTreeBuilder() {
    }

    public static void clearSentenceTokens(GrammarTreeNode node) {
        if (node == null) {
            return;
        }

        node.setSentenceToken(null, null);
        for (GrammarTreeNode child : node) {
            clearSentenceTokens(child);
        }
    }

    public static GrammarTreeNode addDeterminer(GrammarTreeNode parent, SentenceRole sentenceRole,
                                                Number number, Countability countability,
                                                Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.NUMBER, number);
        attributes.put(Attribute.COUNTABILITY, countability);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new DeterminerGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addNoun(GrammarTreeNode parent, SentenceRole sentenceRole,
                                          Number number, Countability countability, Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.NUMBER, number);
        attributes.put(Attribute.COUNTABILITY, countability);
        attributes.put(Attribute.PERSON, Person.THIRD);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new NounGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addPronoun(GrammarTreeNode parent, SentenceRole sentenceRole,
                                             PronounCase pronounCase, Number number, Person person,
                                             Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.PRONOUN_CASE, pronounCase);
        attributes.put(Attribute.NUMBER, number);
        attributes.put(Attribute.PERSON, person);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new PronounGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addProperNoun(GrammarTreeNode parent, SentenceRole sentenceRole,
                                                Number number, Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.NUMBER, number);
        attributes.put(Attribute.PERSON, Person.THIRD);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new ProperNounGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addVerb(GrammarTreeNode parent, SentenceRole sentenceRole, VerbForm verbForm,
                                          Transitivity transitivity, Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.VERB_FORM, verbForm);
        attributes.put(Attribute.TRANSITIVITY, transitivity);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new VerbGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addPunctuation(GrammarTreeNode parent, SentenceType sentenceType,
                                                 SentenceRole sentenceRole) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.CAPITALIZATION, Capitalization.NOT_CAPITALIZED);
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.SENTENCE_TYPE, sentenceType);
        GrammarTreeNode node = new PunctuationGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addToBe(GrammarTreeNode parent, SentenceRole sentenceRole,
                                          Person person, Number number, TenseTime tenseTime,
                                          Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.PERSON, person);
        attributes.put(Attribute.NUMBER, number);
        attributes.put(Attribute.TENSE_TIME, tenseTime);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new ToBeGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }

    public static GrammarTreeNode addAdjective(GrammarTreeNode parent, SentenceRole sentenceRole,
                                               Capitalization capitalization) {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.SENTENCE_ROLE, sentenceRole);
        attributes.put(Attribute.CAPITALIZATION, capitalization);
        GrammarTreeNode node = new AdjectiveGrammarTreeNode(parent, attributes);
        node = parent.addChild(node);
        return node;
    }
}
