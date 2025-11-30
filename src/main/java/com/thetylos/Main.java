package com.thetylos;

import com.thetylos.grammar.GrammarEngine;
import com.thetylos.grammar.sentence.Sentence;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GrammarEngine engine = new GrammarEngine();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Build sentences.");
        System.out.println("Type 'exit' to exit\n");

        while (true) {
            System.out.print("\nEnter input: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            List<Sentence> sentences = engine.getSentences(input);

            System.out.println("\nSuggested sentences:");
            for (Sentence sentence : sentences) {
                System.out.println("\n" + sentence.getTextWithGrammarInfo());
                System.out.println("\n" + sentence.getText());
            }
        }

        scanner.close();
    }
}
