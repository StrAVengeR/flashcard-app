package app;

import model.FlashCard;
import organizer.*;
import service.FlashCardService;
import util.FileLoader;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0 || args[0].equals("--help")) {
            showHelp();
            return;
        }

        String file = args[0];
        String order = "random";
        int repetitions = 1;

        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "--order":
                    order = args[++i];
                    break;
                case "--repetitions":
                    repetitions = Integer.parseInt(args[++i]);
                    break;
                case "--help":
                    showHelp();
                    return;
                default:
                    System.out.println("Unknown option: " + args[i]);
                    return;
            }
        }

        try {
            List<FlashCard> cards = FileLoader.load(file);

            CardOrganizer organizer;

            switch (order) {
                case "recent-mistakes-first":
                    organizer = new RecentMistakesFirstSorter();
                    break;
                default:
                    organizer = new RandomSorter();
            }

            FlashCardService service = new FlashCardService(cards, organizer, repetitions);
            service.start();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showHelp() {
        System.out.println("Usage:");
        System.out.println("flashcard <file> [options]");
        System.out.println("--order random | recent-mistakes-first");
        System.out.println("--repetitions <num>");
    }
}