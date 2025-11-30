package com.thetylos.grammar.definitions;

import com.thetylos.grammar.enums.Person;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.factories.*;
import com.thetylos.grammar.tree.GrammarTreeBuilder;
import com.thetylos.grammar.tree.MetaGrammarTreeNodeBuilder;
import com.thetylos.grammar.tree.nodes.*;
import com.thetylos.grammar.enums.*;

public class PresentSimpleActive {
    public static final String grammarInfo =
        "The Present Simple Active tense is used to talk about habits, general truths, and routines.\n"
        + "It describes actions that happen regularly or facts that are always true.\n"
        + "The structure is <subject + verb in base or third person singular form>.\n"
        + "Examples: 'I study English every day.', 'She works in an office.'\n"
        + "This tense often includes time expressions such as 'always', 'usually', 'often', 'sometimes', and 'every day'.\n";

    public static void build(GrammarTreeNode root) {
        // Subject -> Action (Intransitive)
        // The student sleeps.
        // The
        GrammarTreeNode subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        GrammarTreeNode subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // sleeps
        GrammarTreeNode verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION,
                VerbForm.THIRD_PERSON_SINGULAR, Transitivity.INTRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // .
        GrammarTreeNode punctuation = GrammarTreeBuilder.addPunctuation(verb, SentenceType.STATEMENT,
                SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "The student sleeps.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(verb).toDefault(VerbFactory.getInstance().get("sleep"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He sleeps.
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // sleeps
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.INTRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(verb, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He sleeps.")
                .link(verb).asActionBy(subject)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(verb).toDefault(VerbFactory.getInstance().get("sleep"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // Paris sleeps.
        // Paris
        subject = GrammarTreeBuilder.addProperNoun(root, SentenceRole.SUBJECT, Number.SINGULAR,
                Capitalization.CAPITALIZED);
        // sleeps
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.INTRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(verb, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "Paris sleeps.")
                .link(verb).asActionBy(subject)
                .link(subject).toDefault(ProperNounFactory.getInstance().get("Paris"))
                .link(verb).toDefault(VerbFactory.getInstance().get("sleep"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // Subject -> Action (Transitive) -> Object
        // The student reads a book.
        // The
        subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // reads
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // a
        GrammarTreeNode objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // book
        GrammarTreeNode object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.OBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "The student reads a book.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(object).asActedUponBy(subject)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(verb).toDefault(VerbFactory.getInstance().get("read"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("a"))
                .link(object).toDefault(NounFactory.getInstance().get("book"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He reads a book.
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // reads
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // a
        objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // book
        object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.OBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He reads a book.")
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(object).asActedUponBy(subject)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(verb).toDefault(VerbFactory.getInstance().get("read"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("a"))
                .link(object).toDefault(NounFactory.getInstance().get("book"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // The student reads the books.
        // The
        subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // reads
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // the
        objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER, Number.PLURAL,
                Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // books
        object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.OBJECT,
                Number.PLURAL, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "The student reads the books.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(object).asActedUponBy(subject)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(verb).toDefault(VerbFactory.getInstance().get("read"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(object).toDefault(NounFactory.getInstance().get("book"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He reads the books.
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // reads
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // the
        objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER, Number.PLURAL,
                Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // books
        object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.OBJECT,
                Number.PLURAL, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He reads the books.")
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(object).asActedUponBy(subject)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(verb).toDefault(VerbFactory.getInstance().get("read"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(object).toDefault(NounFactory.getInstance().get("book"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // The student reads books.
        // The
        subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // reads
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // books
        object = GrammarTreeBuilder.addNoun(verb, SentenceRole.OBJECT, Number.PLURAL, Countability.COUNTABLE,
                Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "The student reads books.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(verb).asActionUpon(object)
                .link(object).asActedUponBy(subject)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(verb).toDefault(VerbFactory.getInstance().get("read"))
                .link(object).toDefault(NounFactory.getInstance().get("book"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He reads books.
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // reads
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // books
        object = GrammarTreeBuilder.addNoun(verb, SentenceRole.OBJECT, Number.PLURAL, Countability.COUNTABLE,
                Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He reads books.")
                .link(verb).asActionBy(subject)
                .link(verb).asActionUpon(object)
                .link(object).asActedUponBy(subject)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(verb).toDefault(VerbFactory.getInstance().get("read"))
                .link(object).toDefault(NounFactory.getInstance().get("book"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // Subject -> Verb (Transitive) -> Verb + ing (Intransitive)
        // The student enjoys reading.
        // The
        subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // enjoys
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // reading
        object = GrammarTreeBuilder.addVerb(verb, SentenceRole.OBJECT, VerbForm.PRESENT_PARTICIPLE,
                Transitivity.INTRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation,"The student enjoys reading.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(verb).asActionUpon(object)
                .link(object).asActionBy(subject)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(verb).toDefault(VerbFactory.getInstance().get("enjoy"))
                .link(object).toDefault(VerbFactory.getInstance().get("read"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He enjoys reading.
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // enjoys
        verb = GrammarTreeBuilder.addVerb(subject, SentenceRole.ACTION, VerbForm.THIRD_PERSON_SINGULAR,
                Transitivity.TRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // reading
        object = GrammarTreeBuilder.addVerb(verb, SentenceRole.OBJECT, VerbForm.PRESENT_PARTICIPLE,
                Transitivity.INTRANSITIVE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He enjoys reading.")
                .link(verb).asActionBy(subject)
                .link(verb).asActionUpon(object)
                .link(object).asActionBy(subject)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(verb).toDefault(VerbFactory.getInstance().get("enjoy"))
                .link(object).toDefault(VerbFactory.getInstance().get("read"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // Subject -> To Be -> Adjective
        // The student is happy.
        // The
        subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // is
        verb = GrammarTreeBuilder.addToBe(subject, SentenceRole.ACTION, Person.THIRD, Number.SINGULAR,
                TenseTime.PRESENT, Capitalization.NOT_CAPITALIZED);
        // happy
        GrammarTreeNode adjective = GrammarTreeBuilder.addAdjective(verb, SentenceRole.DESCRIPTION,
                Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(adjective, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "The student is happy.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(adjective).asDescriptionOf(subject)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(adjective).toDefault(AdjectiveFactory.getInstance().get("happy"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He is happy.
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // is
        verb = GrammarTreeBuilder.addToBe(subject, SentenceRole.ACTION, Person.THIRD, Number.SINGULAR,
                TenseTime.PRESENT, Capitalization.NOT_CAPITALIZED);
        // happy
        adjective = GrammarTreeBuilder.addAdjective(verb, SentenceRole.DESCRIPTION, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(adjective, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He is happy.")
                .link(verb).asActionBy(subject)
                .link(adjective).asDescriptionOf(subject)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(adjective).toDefault(AdjectiveFactory.getInstance().get("happy"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // Subject -> To be -> Object
        // The student is a person ('student' is subclass of 'person' superclass).
        // The
        subjectDeterminer = GrammarTreeBuilder.addDeterminer(root, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.CAPITALIZED);
        // student
        subject = GrammarTreeBuilder.addNoun(subjectDeterminer, SentenceRole.SUBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // is
        verb = GrammarTreeBuilder.addToBe(subject, SentenceRole.ACTION, Person.THIRD, Number.SINGULAR,
                TenseTime.PRESENT, Capitalization.NOT_CAPITALIZED);
        // a
        objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // person
        object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.OBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "The student is a person.")
                .link(subjectDeterminer).asDeterminerOf(subject)
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(subject).asSubclassOf(object)
                .link(subjectDeterminer).toDefault(ArticleFactory.getInstance().get("the"))
                .link(subject).toDefault(NounFactory.getInstance().get("student"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("a"))
                .link(object).toDefault(NounFactory.getInstance().get("person"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He is a person ('he' is subclass of 'person' superclass).
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // is
        verb = GrammarTreeBuilder.addToBe(subject, SentenceRole.ACTION, Person.THIRD, Number.SINGULAR,
                TenseTime.PRESENT, Capitalization.NOT_CAPITALIZED);
        // a
        objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // student
        object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.OBJECT,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He is a person.")
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(subject).asSubclassOf(object)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("a"))
                .link(object).toDefault(NounFactory.getInstance().get("person"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        // He is a student. ('he' is instance of 'student').
        // He
        subject = GrammarTreeBuilder.addPronoun(root, SentenceRole.SUBJECT, PronounCase.SUBJECTIVE,
                Number.SINGULAR, Person.THIRD, Capitalization.CAPITALIZED);
        // is
        verb = GrammarTreeBuilder.addToBe(subject, SentenceRole.ACTION, Person.THIRD, Number.SINGULAR,
                TenseTime.PRESENT, Capitalization.NOT_CAPITALIZED);
        // a
        objectDeterminer = GrammarTreeBuilder.addDeterminer(verb, SentenceRole.DETERMINER, Number.SINGULAR,
                Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // student
        object = GrammarTreeBuilder.addNoun(objectDeterminer, SentenceRole.CLASS,
                Number.SINGULAR, Countability.COUNTABLE, Capitalization.NOT_CAPITALIZED);
        // .
        punctuation = GrammarTreeBuilder.addPunctuation(object, SentenceType.STATEMENT, SentenceRole.END);

        MetaGrammarTreeNodeBuilder.builder(punctuation, "He is a student.")
                .link(verb).asActionBy(subject)
                .link(objectDeterminer).asDeterminerOf(object)
                .link(verb).asActionUpon(object)
                .link(subject).asInstanceOf(object)
                .link(subject).toDefault(PronounFactory.getInstance().get("he"))
                .link(objectDeterminer).toDefault(ArticleFactory.getInstance().get("a"))
                .link(object).toDefault(NounFactory.getInstance().get("student"))
                .link(punctuation).toDefault(PunctuationFactory.getInstance().get("."))
                .build();

        /*
        // Subject -> Action -> Indirect Object -> Direct Object (Ditransitive)
        // She gives me a book.

        // Subject -> Action -> Prepositional Phrase
        // She talks about the book.
        */
    }
}
