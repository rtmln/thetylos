package com.thetylos.grammar;

import com.thetylos.grammar.factories.ToBeFactory;
import com.thetylos.grammar.sentence.Sentence;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.grammar.tree.GrammarTreePath;
import com.thetylos.grammar.tree.nodes.GrammarTreeNode;
import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Relationship;
import com.thetylos.grammar.tree.nodes.MetaGrammarTreeNode;
import com.thetylos.grammar.tree.nodes.Relationships;
import com.thetylos.logic.Adjective;
import com.thetylos.logic.LogicEngine;
import com.thetylos.logic.Action;
import com.thetylos.logic.Determiner;
import com.thetylos.logic.Object;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class SentenceBuilder {
    public static Sentence build(GrammarTreePath path) {
        clearSentenceTokens(path);
        MetaGrammarTreeNode metaGrammarTreeNode = getMetaGrammarTreeNode(path);
        for (GrammarTreeNode node : path.getNodes()) {
            build(node, metaGrammarTreeNode);
        }
        return getSentence(path);
    }

    private static void clearSentenceTokens(GrammarTreePath path) {
        for (GrammarTreeNode node : path.getNodes()) {
            Boolean isSetAsInput = node.isSentenceTokenSetAsInput();
            if (isSetAsInput != null && isSetAsInput) {
                continue;
            }
            node.setSentenceToken(null, null);
        }
    }

    private static Sentence getSentence(GrammarTreePath path) {
        Sentence sentence = new Sentence();
        for (GrammarTreeNode node : path.getNodes()) {
            if (node.getSentenceToken() != null) {
                sentence.addToken(node.getSentenceToken());
            }
        }
        return sentence;
    }

    private static MetaGrammarTreeNode getMetaGrammarTreeNode(GrammarTreePath path) {
        for (GrammarTreeNode node : path.getNodes()) {
            if (node instanceof MetaGrammarTreeNode metaGrammarTreeNode) {
                return metaGrammarTreeNode;
            }
        }
        return null;
    }

    private static void build(GrammarTreeNode node, MetaGrammarTreeNode metaGrammarTreeNode) {
        if (node == null) {
            return;
        }

        if (node.getSentenceToken() != null) {
            return;
        }

        Set<SentenceToken> candidateSentenceTokensSet = node.getSentenceTokens();
        if (candidateSentenceTokensSet == null || candidateSentenceTokensSet.isEmpty()) {
            return;
        }

        Relationships relationships = new Relationships();
        GrammarToken defaultGrammarToken = null;
        if (metaGrammarTreeNode != null) {
            relationships = metaGrammarTreeNode.getRelationships();
            defaultGrammarToken = metaGrammarTreeNode.getDefaultGrammarToken(node);
        }

        Map<SentenceToken, Double> candidateSentenceTokens = new HashMap<>();
        for (SentenceToken candidateSentenceToken : candidateSentenceTokensSet) {
            double weight = 0.0;
            if (candidateSentenceToken.getGrammarToken() != null
                    && candidateSentenceToken.getGrammarToken().equals(defaultGrammarToken)) {
                weight = 1.0;
            }
            candidateSentenceTokens.put(candidateSentenceToken, weight);
        }

        candidateSentenceTokens = filterByRelationships(relationships, node, candidateSentenceTokens);

        if (candidateSentenceTokens.isEmpty()) {
            return;
        }

        node.setSentenceToken(selectHighestWeight(candidateSentenceTokens), false);
    }

    private static SentenceToken selectHighestWeight(Map<SentenceToken, Double> candidateSentenceTokens) {
        double maxWeight = Double.NEGATIVE_INFINITY;
        List<SentenceToken> tokensWithMaxWeight = new ArrayList<>();

        for (Map.Entry<SentenceToken, Double> entry : candidateSentenceTokens.entrySet()) {
            double currentWeight = entry.getValue();
            if (currentWeight > maxWeight) {
                maxWeight = currentWeight;
                tokensWithMaxWeight.clear();
                tokensWithMaxWeight.add(entry.getKey());
            } else if (currentWeight == maxWeight) {
                tokensWithMaxWeight.add(entry.getKey());
            }
        }

        if (tokensWithMaxWeight.isEmpty()) {
            return null;
        }
        return tokensWithMaxWeight.get(ThreadLocalRandom.current().nextInt(tokensWithMaxWeight.size()));
    }

    private static Map<SentenceToken, Double> filterByRelationships(Relationships relationships, GrammarTreeNode node,
                                                                     Map<SentenceToken, Double> candidateSentenceTokens) {
        Map<Relationship, GrammarTreeNode> nodeRelationships = relationships.get(node);
        for (Map.Entry<Relationship, GrammarTreeNode> entry : nodeRelationships.entrySet()) {
            Relationship relationship = entry.getKey();
            GrammarTreeNode relatedNode = entry.getValue();

            if (relatedNode == null) {
                continue;
            }

            SentenceToken relatedToken = relatedNode.getSentenceToken();

            switch (relationship) {
                case DETERMINER_OBJECT:
                    candidateSentenceTokens = filterDeterminersByObject(candidateSentenceTokens, relatedToken);
                    break;
                case OBJECT_DETERMINER:
                    candidateSentenceTokens = filterObjectsByDeterminer(candidateSentenceTokens, relatedToken);
                    break;
                case ACTION_ACTOR:
                    candidateSentenceTokens = filterActionsByActor(candidateSentenceTokens, relatedToken);
                    break;
                case ACTOR_ACTION:
                    candidateSentenceTokens = filterActorsByAction(candidateSentenceTokens, relatedToken);
                    break;
                case ACTION_UPON_OBJECT:
                    candidateSentenceTokens = filterActionsUponByObject(candidateSentenceTokens, relatedToken);
                    break;
                case OBJECT_ACTION_UPON:
                    candidateSentenceTokens = filterObjectsByActionUpon(candidateSentenceTokens, relatedToken);
                    break;
                case DESCRIPTION_OBJECT:
                    candidateSentenceTokens = filterDescriptionsByObject(candidateSentenceTokens, relatedToken);
                    break;
                case OBJECT_ACTOR:
                    candidateSentenceTokens = filterObjectsByActor(candidateSentenceTokens, relatedToken);
                    break;
                case ACTOR_OBJECT:
                    candidateSentenceTokens = filterActorsByObject(candidateSentenceTokens, relatedToken);
                    break;
                case OBJECT_DESCRIPTION:
                    candidateSentenceTokens = filterObjectsByDescription(candidateSentenceTokens, relatedToken);
                    break;
                case SUBCLASS_SUPERCLASS:
                    candidateSentenceTokens = filterSubClassesBySuperClass(candidateSentenceTokens, relatedToken);
                    break;
                case SUPERCLASS_SUBCLASS:
                    candidateSentenceTokens = filterSuperClassesBySubClass(candidateSentenceTokens, relatedToken);
                    break;
                case CLASS_INSTANCE:
                    candidateSentenceTokens = filterClassesByInstance(candidateSentenceTokens, relatedToken);
                    break;
                case INSTANCE_CLASS:
                    candidateSentenceTokens = filterInstancesByClass(candidateSentenceTokens, relatedToken);
                    break;
            }
        }
        return candidateSentenceTokens;
    }

    private static Map<SentenceToken, Double> filterClassesByInstance(Map<SentenceToken, Double> classSentenceTokens, SentenceToken instanceSentenceToken) {
        if (instanceSentenceToken == null || classSentenceTokens.isEmpty()) {
            return classSentenceTokens;
        }
        Map<Object, Double> instanceObjects = LogicEngine.get(instanceSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> instanceGrammarTokens = new HashMap<>();
        for (Map.Entry<Object, Double> instanceObjectEntry : instanceObjects.entrySet()) {
            for (GrammarToken instanceObjectGrammarToken : instanceObjectEntry.getKey().getGrammarTokens()) {
                instanceGrammarTokens.put(instanceObjectGrammarToken, instanceObjectEntry.getValue());
            }
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> classSentenceTokenEntry : classSentenceTokens.entrySet()) {
            SentenceToken classSentenceToken = classSentenceTokenEntry.getKey();
            Double classSentenceTokenWeight = classSentenceTokenEntry.getValue();
            if (instanceGrammarTokens.containsKey(classSentenceToken.getGrammarToken())) {
                double instanceWeight = instanceGrammarTokens.get(classSentenceToken.getGrammarToken());
                filteredTokens.put(classSentenceToken, classSentenceTokenWeight + instanceWeight);
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterSuperClassesBySubClass(Map<SentenceToken, Double> superClassSentenceTokens, SentenceToken subClassSentenceToken) {
        if (subClassSentenceToken == null || superClassSentenceTokens.isEmpty()) {
            return superClassSentenceTokens;
        }
        Map<Object, Double> subClassParents = LogicEngine.getParents(subClassSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> subClassGrammarTokens = new HashMap<>();
        for (Map.Entry<Object, Double> subClassParentEntry : subClassParents.entrySet()) {
            for (GrammarToken subClassParentGrammarToken : subClassParentEntry.getKey().getGrammarTokens()) {
                subClassGrammarTokens.put(subClassParentGrammarToken, subClassParentEntry.getValue());
            }
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> superClassSentenceTokenEntry : superClassSentenceTokens.entrySet()) {
            SentenceToken superClassSentenceToken = superClassSentenceTokenEntry.getKey();
            Double superClassSentenceTokenWeight = superClassSentenceTokenEntry.getValue();
            if (subClassGrammarTokens.containsKey(superClassSentenceToken.getGrammarToken())) {
                double subClassWeight = subClassGrammarTokens.get(superClassSentenceToken.getGrammarToken());
                filteredTokens.put(superClassSentenceToken, superClassSentenceTokenWeight + subClassWeight);
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterInstancesByClass(Map<SentenceToken, Double> instanceSentenceTokens, SentenceToken classSentenceToken) {
        if (classSentenceToken == null || instanceSentenceTokens.isEmpty()) {
            return instanceSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> instanceSentenceTokenEntry : instanceSentenceTokens.entrySet()) {
            SentenceToken instanceSentenceToken = instanceSentenceTokenEntry.getKey();
            Double instanceSentenceTokenWeight = instanceSentenceTokenEntry.getValue();
            Map<Object, Double> instanceObjects = LogicEngine.get(instanceSentenceToken.getGrammarToken());
            for (Map.Entry<Object, Double> instanceObjectEntry : instanceObjects.entrySet()) {
                if (instanceObjectEntry.getKey().getGrammarTokens().contains(classSentenceToken.getGrammarToken())) {
                    filteredTokens.put(instanceSentenceToken, instanceSentenceTokenWeight + instanceObjectEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterSubClassesBySuperClass(Map<SentenceToken, Double> subClassSentenceTokens, SentenceToken superClassSentenceToken) {
        if (superClassSentenceToken == null || subClassSentenceTokens.isEmpty()) {
            return subClassSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> subClassSentenceTokenEntry : subClassSentenceTokens.entrySet()) {
            SentenceToken subClassSentenceToken = subClassSentenceTokenEntry.getKey();
            Double subClassSentenceTokenWeight = subClassSentenceTokenEntry.getValue();
            Map<Object, Double> subClassParents = LogicEngine.getParents(subClassSentenceToken.getGrammarToken());
            for (Map.Entry<Object, Double> subClassParentEntry : subClassParents.entrySet()) {
                if (subClassParentEntry.getKey().getGrammarTokens().contains(superClassSentenceToken.getGrammarToken())) {
                    filteredTokens.put(subClassSentenceToken, subClassSentenceTokenWeight + subClassParentEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterObjectsByDescription(Map<SentenceToken, Double> objectSentenceTokens, SentenceToken descriptionSentenceToken) {
        if (descriptionSentenceToken == null || objectSentenceTokens.isEmpty()) {
            return objectSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> objectSentenceTokenEntry : objectSentenceTokens.entrySet()) {
            SentenceToken objectSentenceToken = objectSentenceTokenEntry.getKey();
            Double objectSentenceTokenWeight = objectSentenceTokenEntry.getValue();
            Map<Adjective, Double> objectAdjectives = LogicEngine.getCompatibleAdjectives(objectSentenceToken.getGrammarToken());
            for (Map.Entry<Adjective, Double> objectAdjectiveEntry : objectAdjectives.entrySet()) {
                if (objectAdjectiveEntry.getKey().getGrammarToken().equals(descriptionSentenceToken.getGrammarToken())) {
                    filteredTokens.put(objectSentenceToken, objectSentenceTokenWeight + objectAdjectiveEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterObjectsByDeterminer(Map<SentenceToken, Double> objectSentenceTokens, SentenceToken determinerSentenceToken) {
        if (determinerSentenceToken == null || objectSentenceTokens.isEmpty()) {
            return objectSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> objectSentenceTokenEntry : objectSentenceTokens.entrySet()) {
            SentenceToken objectSentenceToken = objectSentenceTokenEntry.getKey();
            Double objectSentenceWeight = objectSentenceTokenEntry.getValue();
            Map<Determiner, Double> objectDeterminers = LogicEngine.getCompatibleDeterminers(objectSentenceToken.getGrammarToken());
            for (Map.Entry<Determiner, Double> objectDeterminerEntry : objectDeterminers.entrySet()) {
                if (objectDeterminerEntry.getKey().getGrammarToken().equals(determinerSentenceToken.getGrammarToken())) {
                    filteredTokens.put(objectSentenceToken, objectSentenceWeight + objectDeterminerEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterActorsByAction(Map<SentenceToken, Double> actorSentenceTokens, SentenceToken actionSentenceToken) {
        if (actionSentenceToken == null || actorSentenceTokens.isEmpty()) {
            return actorSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> actorSentenceTokenEntry : actorSentenceTokens.entrySet()) {
            SentenceToken actorSentenceToken = actorSentenceTokenEntry.getKey();
            Double actorSentenceWeight = actorSentenceTokenEntry.getValue();
            Map<Action, Double> actorActions = LogicEngine.getActions(actorSentenceToken.getGrammarToken());
            for (Map.Entry<Action, Double> actorActionEntry : actorActions.entrySet()) {
                if (actorActionEntry.getKey().getGrammarToken().equals(actionSentenceToken.getGrammarToken())) {
                    filteredTokens.put(actorSentenceToken, actorSentenceWeight + actorActionEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterActorsByObject(Map<SentenceToken, Double> actorSentenceTokens, SentenceToken objectSentenceToken) {
        if (objectSentenceToken == null || actorSentenceTokens.isEmpty()) {
            return actorSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> actorSentenceTokenEntry : actorSentenceTokens.entrySet()) {
            SentenceToken actorSentenceToken = actorSentenceTokenEntry.getKey();
            Double actorSentenceTokenWeight = actorSentenceTokenEntry.getValue();
            Map<Object, Double> actorActionUponObjects = LogicEngine.getActionUponObjects(actorSentenceToken.getGrammarToken());
            for (Map.Entry<Object, Double> actorActionUponObjectEntry : actorActionUponObjects.entrySet()) {
                if (actorActionUponObjectEntry.getKey().getGrammarTokens().contains(objectSentenceToken.getGrammarToken())) {
                    filteredTokens.put(actorSentenceToken, actorSentenceTokenWeight + actorActionUponObjectEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterActionsByActor(Map<SentenceToken, Double> actionSentenceTokens, SentenceToken actorSentenceToken) {
        if (actorSentenceToken == null || actionSentenceTokens.isEmpty()) {
            return actionSentenceTokens;
        }
        Map<Action, Double> actorActions = LogicEngine.getActions(actorSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> actorGrammarTokens = new HashMap<>();
        for (Map.Entry<Action, Double> actorAction : actorActions.entrySet()) {
            actorGrammarTokens.put(actorAction.getKey().getGrammarToken(), actorAction.getValue());
        }
        actorGrammarTokens.put(ToBeFactory.TO_BE, 0.0);
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> actionSentenceTokenEntry : actionSentenceTokens.entrySet()) {
            SentenceToken actionSentenceToken = actionSentenceTokenEntry.getKey();
            Double actionSentenceTokenWeight = actionSentenceTokenEntry.getValue();
            for (Map.Entry<GrammarToken, Double> actorGrammarTokenEntry : actorGrammarTokens.entrySet()) {
                if (actionSentenceToken.getGrammarToken().equals(actorGrammarTokenEntry.getKey())) {
                    filteredTokens.put(actionSentenceToken, actionSentenceTokenWeight + actorGrammarTokenEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterActionsUponByObject(Map<SentenceToken, Double> actionUponSentenceTokens, SentenceToken objectSentenceToken) {
        if (objectSentenceToken == null || actionUponSentenceTokens.isEmpty()) {
            return actionUponSentenceTokens;
        }
        Map<Action, Double> objectActionsUpon = LogicEngine.getActionsUpon(objectSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> objectActionUponGrammarTokens = new HashMap<>();
        for (Map.Entry<Action, Double> actionEntry : objectActionsUpon.entrySet()) {
            objectActionUponGrammarTokens.put(actionEntry.getKey().getGrammarToken(), actionEntry.getValue());
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> actionUponSentenceTokenEntry : actionUponSentenceTokens.entrySet()) {
            SentenceToken actionUponSentenceToken = actionUponSentenceTokenEntry.getKey();
            Double actionUponSentenceTokenWeight = actionUponSentenceTokenEntry.getValue();
            for (Map.Entry<GrammarToken, Double> objectActionUponGrammarTokenEntry : objectActionUponGrammarTokens.entrySet()) {
                if (actionUponSentenceToken.getGrammarToken().equals(objectActionUponGrammarTokenEntry.getKey())) {
                    filteredTokens.put(actionUponSentenceToken, actionUponSentenceTokenWeight + objectActionUponGrammarTokenEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterObjectsByActionUpon(Map<SentenceToken, Double> objectSentenceTokens, SentenceToken actionUponSentenceToken) {
        if (actionUponSentenceToken == null || objectSentenceTokens.isEmpty()) {
            return objectSentenceTokens;
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> objectSentenceTokenEntry : objectSentenceTokens.entrySet()) {
            SentenceToken objectSentenceToken = objectSentenceTokenEntry.getKey();
            Double objectSentenceTokenWeight = objectSentenceTokenEntry.getValue();
            Map<Action, Double> objectActionsUpon = LogicEngine.getActionsUpon(objectSentenceToken.getGrammarToken());
            Map<GrammarToken, Double> objectActionUponGrammarTokens = new HashMap<>();
            for (Map.Entry<Action, Double> objectActionUponEntry : objectActionsUpon.entrySet()) {
                objectActionUponGrammarTokens.put(objectActionUponEntry.getKey().getGrammarToken(), objectActionUponEntry.getValue());
            }
            objectActionUponGrammarTokens.put(ToBeFactory.TO_BE, 0.0);
            for (Map.Entry<GrammarToken, Double> objectActionUponGrammarTokenEntry : objectActionUponGrammarTokens.entrySet()) {
                if (objectActionUponGrammarTokenEntry.getKey().equals(actionUponSentenceToken.getGrammarToken())) {
                    filteredTokens.put(objectSentenceToken, objectSentenceTokenWeight + objectActionUponGrammarTokenEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterObjectsByActor(Map<SentenceToken, Double> objectSentenceTokens, SentenceToken actorSentenceToken) {
        if (actorSentenceToken == null || objectSentenceTokens.isEmpty()) {
            return objectSentenceTokens;
        }
        Map<Object, Double> actorActionUponObjects = LogicEngine.getActionUponObjects(actorSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> actorActionUponObjectGrammarTokens = new HashMap<>();
        for (Map.Entry<Object, Double> actorActionUponObjectEntry : actorActionUponObjects.entrySet()) {
            for (GrammarToken token : actorActionUponObjectEntry.getKey().getGrammarTokens()) {
                actorActionUponObjectGrammarTokens.put(token, actorActionUponObjectEntry.getValue());
            }
        }

        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> ObjectSentenceTokenEntry : objectSentenceTokens.entrySet()) {
            SentenceToken objectSentenceToken = ObjectSentenceTokenEntry.getKey();
            Double objectSentenceTokenWeight = ObjectSentenceTokenEntry.getValue();
            for (Map.Entry<GrammarToken, Double> actorActionUponObjectGrammarTokenEntry : actorActionUponObjectGrammarTokens.entrySet()) {
                if (objectSentenceToken.getGrammarToken().equals(actorActionUponObjectGrammarTokenEntry.getKey())) {
                    filteredTokens.put(objectSentenceToken, objectSentenceTokenWeight + actorActionUponObjectGrammarTokenEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterDeterminersByObject(Map<SentenceToken, Double> determinersSentenceTokens, SentenceToken objectSentenceToken) {
        if (objectSentenceToken == null || determinersSentenceTokens.isEmpty()) {
            return determinersSentenceTokens;
        }
        Map<Determiner, Double> objectDeterminers = LogicEngine.getCompatibleDeterminers(objectSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> objectDeterminerGrammarTokens = new HashMap<>();
        for (Map.Entry<Determiner, Double> objectDeterminerEntry : objectDeterminers.entrySet()) {
            objectDeterminerGrammarTokens.put(objectDeterminerEntry.getKey().getGrammarToken(), objectDeterminerEntry.getValue());
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> determinerSentenceTokenEntry : determinersSentenceTokens.entrySet()) {
            SentenceToken determinerSentenceToken = determinerSentenceTokenEntry.getKey();
            Double determinerSentenceWeight = determinerSentenceTokenEntry.getValue();
            for (Map.Entry<GrammarToken, Double> objectDeterminerGrammarTokenEntry : objectDeterminerGrammarTokens.entrySet()) {
                if (determinerSentenceToken.getGrammarToken().equals(objectDeterminerGrammarTokenEntry.getKey())) {
                    filteredTokens.put(determinerSentenceToken, determinerSentenceWeight + objectDeterminerGrammarTokenEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }

    private static Map<SentenceToken, Double> filterDescriptionsByObject(Map<SentenceToken, Double> descriptionSentenceTokens, SentenceToken objectSentenceToken) {
        if (objectSentenceToken == null || descriptionSentenceTokens.isEmpty()) {
            return descriptionSentenceTokens;
        }
        Map<Adjective, Double> objectAdjectives = LogicEngine.getCompatibleAdjectives(objectSentenceToken.getGrammarToken());
        Map<GrammarToken, Double> objectAdjectiveGrammarTokens = new HashMap<>();
        for (Map.Entry<Adjective, Double> objectAdjectiveEntry : objectAdjectives.entrySet()) {
            objectAdjectiveGrammarTokens.put(objectAdjectiveEntry.getKey().getGrammarToken(), objectAdjectiveEntry.getValue());
        }
        Map<SentenceToken, Double> filteredTokens = new HashMap<>();
        for (Map.Entry<SentenceToken, Double> descriptionSentenceTokenEntry : descriptionSentenceTokens.entrySet()) {
            SentenceToken descriptionSentenceToken = descriptionSentenceTokenEntry.getKey();
            Double descriptionSentenceTokenWeight = descriptionSentenceTokenEntry.getValue();
            for (Map.Entry<GrammarToken, Double> objectAdjectiveGrammarTokenEntry : objectAdjectiveGrammarTokens.entrySet()) {
                if (descriptionSentenceToken.getGrammarToken().equals(objectAdjectiveGrammarTokenEntry.getKey())) {
                    filteredTokens.put(descriptionSentenceToken, descriptionSentenceTokenWeight + objectAdjectiveGrammarTokenEntry.getValue());
                    break;
                }
            }
        }
        return filteredTokens;
    }
}