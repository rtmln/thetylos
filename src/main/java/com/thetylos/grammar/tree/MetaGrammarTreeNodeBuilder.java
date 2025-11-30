package com.thetylos.grammar.tree;

import com.thetylos.grammar.enums.Relationship;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.grammar.tree.nodes.GrammarTreeNode;
import com.thetylos.grammar.tree.nodes.MetaGrammarTreeNode;

public class MetaGrammarTreeNodeBuilder {
    private final MetaGrammarTreeNode metaGrammarTreeNode;
    private GrammarTreeNode currentNode;

    private MetaGrammarTreeNodeBuilder(GrammarTreeNode parent, String grammarInfo) {
        this.metaGrammarTreeNode = new MetaGrammarTreeNode(parent, grammarInfo, null);
        parent.addChild(metaGrammarTreeNode);
    }

    public static MetaGrammarTreeNodeBuilder builder(GrammarTreeNode parent, String grammarInfo) {
        return new MetaGrammarTreeNodeBuilder(parent, grammarInfo);
    }

    public MetaGrammarTreeNodeBuilder link(GrammarTreeNode grammarTreeNode) {
        this.currentNode = grammarTreeNode;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asDeterminerOf(GrammarTreeNode object) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, object, Relationship.DETERMINER_OBJECT);
            this.metaGrammarTreeNode.add(object, this.currentNode, Relationship.OBJECT_DETERMINER);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asActionBy(GrammarTreeNode actor) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, actor, Relationship.ACTION_ACTOR);
            this.metaGrammarTreeNode.add(actor, this.currentNode, Relationship.ACTOR_ACTION);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asActionUpon(GrammarTreeNode object) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, object, Relationship.ACTION_UPON_OBJECT);
            this.metaGrammarTreeNode.add(object, this.currentNode, Relationship.OBJECT_ACTION_UPON);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asDescriptionOf(GrammarTreeNode object) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, object, Relationship.DESCRIPTION_OBJECT);
            this.metaGrammarTreeNode.add(object, this.currentNode, Relationship.OBJECT_DESCRIPTION);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asSubclassOf(GrammarTreeNode superclass) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, superclass, Relationship.SUBCLASS_SUPERCLASS);
            this.metaGrammarTreeNode.add(superclass, this.currentNode, Relationship.SUPERCLASS_SUBCLASS);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asInstanceOf(GrammarTreeNode clazz) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, clazz, Relationship.INSTANCE_CLASS);
            this.metaGrammarTreeNode.add(clazz, this.currentNode, Relationship.CLASS_INSTANCE);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder asActedUponBy(GrammarTreeNode actor) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, actor, Relationship.OBJECT_ACTOR);
            this.metaGrammarTreeNode.add(actor, this.currentNode, Relationship.ACTOR_OBJECT);
        }
        this.currentNode = null;
        return this;
    }

    public MetaGrammarTreeNodeBuilder toDefault(GrammarToken grammarToken) {
        if (this.currentNode != null) {
            this.metaGrammarTreeNode.add(this.currentNode, grammarToken);
        }
        this.currentNode = null;
        return this;
    }

    public GrammarTreeNode build() {
        return this.metaGrammarTreeNode;
    }
}
