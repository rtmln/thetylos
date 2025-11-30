package com.thetylos.logic;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.factories.PronounFactory;
import com.thetylos.grammar.enums.Countability;
import com.thetylos.grammar.interfaces.WithCountability;
import com.thetylos.grammar.interfaces.WithNumber;
import com.thetylos.grammar.tokens.ArticleGrammarToken;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.grammar.enums.Gender;
import com.thetylos.grammar.enums.Phoneme;
import com.thetylos.grammar.tokens.NounGrammarToken;
import com.thetylos.grammar.tokens.PronounGrammarToken;
import com.thetylos.logic.factories.DeterminerFactory;
import com.thetylos.logic.interfaces.WithActions;
import com.thetylos.logic.interfaces.WithActionsUpon;
import com.thetylos.logic.interfaces.WithGrammarTokens;
import com.thetylos.logic.interfaces.WithActionUponObjects;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Object implements WithActions, WithActionsUpon, WithGrammarTokens, WithActionUponObjects {
    private final Gender gender;
    private final Countability countability;
    private final Set<GrammarToken> grammarTokens = new HashSet<>();
    private final HashMap<Object, Double> parents = new HashMap<>();
    private final HashMap<Determiner, Double> compatibleDeterminers = new HashMap<>();
    private final HashMap<Action, Double> actions = new HashMap<>();
    private final HashMap<Action, Double> actionsUpon = new HashMap<>();
    private final HashMap<Relation, Double> compatibleRelations = new HashMap<>();
    private final HashMap<Object, Double> actionUponObjects = new HashMap<>();
    private final HashMap<Adjective, Double> compatibleAdjectives = new HashMap<>();

    public Object(Countability countability, Gender gender, GrammarToken grammarToken) {
        this.countability = countability;
        this.gender = gender;
        addGrammarToken(grammarToken);
        initiaizeCompatiblePronouns(countability, gender);
        initializeCompatibleDeterminers();
    }

    private void initiaizeCompatiblePronouns(Countability countability, Gender gender) {
        if (gender == Gender.MASCULINE) {
            addGrammarToken(PronounFactory.getInstance().get("I"));
            addGrammarToken(PronounFactory.getInstance().get("we"));
            addGrammarToken(PronounFactory.getInstance().get("you"));
            addGrammarToken(PronounFactory.getInstance().get("he"));
        } else if (gender == Gender.FEMININE) {
            addGrammarToken(PronounFactory.getInstance().get("I"));
            addGrammarToken(PronounFactory.getInstance().get("we"));
            addGrammarToken(PronounFactory.getInstance().get("you"));
            addGrammarToken(PronounFactory.getInstance().get("she"));
        } else if (gender == Gender.BOTH) {
            addGrammarToken(PronounFactory.getInstance().get("I"));
            addGrammarToken(PronounFactory.getInstance().get("we"));
            addGrammarToken(PronounFactory.getInstance().get("you"));
            addGrammarToken(PronounFactory.getInstance().get("he"));
            addGrammarToken(PronounFactory.getInstance().get("she"));
        } else {
            addGrammarToken(PronounFactory.getInstance().get("it"));
            addGrammarToken(PronounFactory.getInstance().get("this"));
            if (countability == Countability.COUNTABLE) {
                addGrammarToken(PronounFactory.getInstance().get("these"));
            }
        }
        if (countability == Countability.COUNTABLE) {
            addGrammarToken(PronounFactory.getInstance().get("they"));
        }
    }

    private void initializeCompatibleDeterminers() {
        for(Determiner determiner : DeterminerFactory.getInstance().getDeterminers()) {
            GrammarToken determinerGrammarToken = determiner.getGrammarToken();

            if (determinerGrammarToken instanceof PronounGrammarToken) {
                compatibleDeterminers.put(determiner, 0.0);
                continue;
            }

            if (determinerGrammarToken instanceof WithCountability withCountability) {
                if (!withCountability.isCountability(this.countability)) {
                    continue;
                }
            }

            if (determinerGrammarToken instanceof WithNumber withNumber) {
                if (Countability.UNCOUNTABLE == this.countability && withNumber.isNumber(Number.PLURAL)) {
                    continue;
                }
            }

            if (determinerGrammarToken instanceof ArticleGrammarToken articleGrammarToken) {
                if (!compatibleArticle(this.grammarTokens, articleGrammarToken)) {
                    continue;
                }
            }

            compatibleDeterminers.put(determiner, 0.0);
        }
    }

    private Boolean compatibleArticle(Set<GrammarToken> grammarTokens, ArticleGrammarToken articleGrammarToken) {
        String article = articleGrammarToken.getText();

        if (!article.equals("a") && !article.equals("an")) {
            return true;
        }

        for (GrammarToken grammarToken : grammarTokens) {
            if (!(grammarToken instanceof NounGrammarToken nounGrammarToken)) {
                continue;
            }

            Phoneme firstPhoneme = nounGrammarToken.getFirstPhoneme();

            if (article.equals("a") && firstPhoneme == Phoneme.VOWEL) {
                return false;
            }

            if (article.equals("an") && firstPhoneme == Phoneme.CONSONANT) {
                return false;
            }
        }

        return true;
    }

    protected void addGrammarToken(GrammarToken grammarToken) {
        this.grammarTokens.add(grammarToken);
    }

    @Override
    public boolean is(GrammarToken token) {
        return this.grammarTokens.contains(token);
    }

    public void addCompatibleDeterminer(Determiner determiner, Double weight) {
        this.compatibleDeterminers.put(determiner, weight);
    }

    public void addAction(Action action, Double weight) {
        this.actions.put(action, weight);
    }

    public void addActionUpon(Action action, Double weight) {
        this.actionsUpon.put(action, weight);
    }

    public void addRelation(Relation relation, Double weight) {
        this.compatibleRelations.put(relation, weight);
    }

    public void addActionUponObject(Object object, Double weight) {
        this.actionUponObjects.put(object, weight);
    }

    public void addParent(Object object, Double weight) {
        this.parents.put(object, weight);
    }

    public void addCompatibleAdjective(Adjective adjective, Double weight) {
        this.compatibleAdjectives.put(adjective, weight);
    }

    public Set<GrammarToken> getGrammarTokens() {
        return Collections.unmodifiableSet(this.grammarTokens);
    }

    public Map<Determiner, Double> getCompatibleDeterminers() {
        HashMap<Determiner, Double> allDeterminers = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allDeterminers.putAll(parent.getCompatibleDeterminers());
        }
        allDeterminers.putAll(this.compatibleDeterminers);
        return Collections.unmodifiableMap(allDeterminers);
    }

    @Override
    public Map<Action, Double> getActions() {
        HashMap<Action, Double> allActions = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allActions.putAll(parent.getActions());
        }
        allActions.putAll(this.actions);
        return Collections.unmodifiableMap(allActions);
    }

    @Override
    public Map<Action, Double> getActionsUpon() {
        HashMap<Action, Double> allActions = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allActions.putAll(parent.getActionsUpon());
        }
        allActions.putAll(this.actionsUpon);
        return Collections.unmodifiableMap(allActions);
    }

    public Map<Relation, Double> getCompatibleRelations() {
        HashMap<Relation, Double> allRelations = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allRelations.putAll(parent.getCompatibleRelations());
        }
        allRelations.putAll(this.compatibleRelations);
        return Collections.unmodifiableMap(allRelations);
    }

    @Override
    public Map<Object, Double> getActionUponObjects() {
        HashMap<Object, Double> allObjects = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allObjects.putAll(parent.getActionUponObjects());
        }
        allObjects.putAll(this.actionUponObjects);
        return Collections.unmodifiableMap(allObjects);
    }

    public Map<Object, Double> getParents() {
        HashMap<Object, Double> allParents = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allParents.putAll(parent.getParents());
        }
        allParents.putAll(this.parents);
        return Collections.unmodifiableMap(allParents);
    }

    public Map<Adjective, Double> getCompatibleAdjectives() {
        HashMap<Adjective, Double> allAdjectives = new HashMap<>();
        for (Object parent : this.parents.keySet()) {
            allAdjectives.putAll(parent.getCompatibleAdjectives());
        }
        allAdjectives.putAll(this.compatibleAdjectives);
        return Collections.unmodifiableMap(allAdjectives);
    }
}
