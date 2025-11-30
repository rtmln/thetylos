package com.thetylos.grammar;

import com.thetylos.grammar.tree.GrammarTree;
import com.thetylos.grammar.sentence.Sentence;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.tree.*;
import com.thetylos.grammar.tree.nodes.GrammarTreeNode;
import com.thetylos.logic.LogicEngine;

import java.util.ArrayList;
import java.util.List;

public class GrammarEngine {
    private final GrammarTree grammarTree;

    public GrammarEngine(GrammarTree grammarTree) {
        LogicEngine.initialize();
        this.grammarTree = grammarTree;
    }

    public GrammarEngine() {
        LogicEngine.initialize();
        this.grammarTree = new GrammarTree();
    }

    public List<Sentence> getSentences(String string) {
        List<Sentence> sentences = new ArrayList<>();

        if (string == null) {
            return sentences;
        }

        string = string.trim();

        String[] words = string.isEmpty() ? new String[0] : string.split("\\s+");

        GrammarTreeBuilder.clearSentenceTokens(grammarTree.getRoot());

        GrammarTreePath grammarTreePath = new GrammarTreePath(grammarTree.getRoot());

        for (String word : words) {
            GrammarTreeNode matchingChild = null;
            GrammarTreeNode currentNode = grammarTreePath.getCurrentNode();
            for (GrammarTreeNode child : currentNode) {
                SentenceToken matchingSentenceToken = child.findMatchingSentenceToken(word);
                if (matchingSentenceToken != null) {
                    matchingChild = child;
                    matchingChild.setSentenceToken(matchingSentenceToken, true);
                    break;
                }
            }

            if (matchingChild == null) {
                for (GrammarTreeNode child : currentNode) {
                    SentenceToken matchingSentenceToken = child.findPartiallyMatchingSentenceToken(word);
                    if (matchingSentenceToken != null) {
                        matchingChild = child;
                        matchingChild.setSentenceToken(matchingSentenceToken, true);
                        break;
                    }
                }
                if (matchingChild == null) {
                    return sentences;
                }
            }

            grammarTreePath.addNode(matchingChild);
        }

        List<GrammarTreePath> allPaths = new ArrayList<>();
        collectPaths(grammarTreePath, allPaths);

        for (GrammarTreePath path : allPaths) {
            Sentence sentence = SentenceBuilder.build(path);
            if (sentence != null) {
                sentences.add(sentence);
            }
        }

        return sentences;
    }

    private void collectPaths(GrammarTreePath currentPath, List<GrammarTreePath> allPaths) {
        GrammarTreeNode currentNode = currentPath.getCurrentNode();

        if (!currentNode.hasChildren()) {
            allPaths.add(new GrammarTreePath(currentPath));
        } else {
            for (GrammarTreeNode child : currentNode) {
                GrammarTreePath newPath = new GrammarTreePath(currentPath);
                newPath.addNode(child);
                collectPaths(newPath, allPaths);
            }
        }
    }
}
