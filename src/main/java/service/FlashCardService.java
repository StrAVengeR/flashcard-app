package service;

import model.FlashCard;
import organizer.CardOrganizer;

import java.util.*;

public class FlashCardService {

    private List<FlashCard> cards;
    private CardOrganizer organizer;
    private int repetitions;

    public FlashCardService(List<FlashCard> cards, CardOrganizer organizer, int repetitions) {
        this.cards = cards;
        this.organizer = organizer;
        this.repetitions = repetitions;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        List<FlashCard> ordered = organizer.organize(cards);

        boolean allCorrect = true;

        for (FlashCard card : ordered) {
            for (int i = 0; i < repetitions; i++) {

                System.out.println(card.getQuestion());
                String input = sc.nextLine();

                if (input.equalsIgnoreCase(card.getAnswer())) {
                    System.out.println("Correct!");
                    card.correct();
                } else {
                    System.out.println("Wrong! Answer: " + card.getAnswer());
                    card.wrong();
                    allCorrect = false;
                }
            }

            // ACHIEVEMENTS
            if (card.getCorrectCount() >= 3) {
                System.out.println("🏆 CONFIDENT");
            }
            if (card.getCorrectCount() > 5) {
                System.out.println("🏆 REPEAT");
            }
        }

        if (allCorrect) {
            System.out.println("🏆 CORRECT (all correct)");
        }
    }
}