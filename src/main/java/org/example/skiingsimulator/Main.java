package org.example.skiingsimulator;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("==================================");
                System.out.println("          SKIING SIMULATOR");
                System.out.println("==================================");
                System.out.println("1. Start Game");
                System.out.println("2. Exit");
                System.out.println("==================================");

                int choice = readChoice(scanner, "Select an option: ", 1, 2);
                switch (choice) {
                    case 1:
                        selectDificulty(scanner);
                        break;
                    case 2:
                    case -1:
                        running = false;
                        System.out.println("\nGoodbye!");
                        break;
                }
            }
        }
    }

    public static void selectDificulty(Scanner scanner) throws InterruptedException {
        System.out.println();
        System.out.println("==================================");
        System.out.println("        SELECT DIFFICULTY");
        System.out.println("==================================");

        System.out.println("1. Easy   (20 km/h)");
        System.out.println("2. Medium (40 km/h)");
        System.out.println("3. Hard   (60 km/h)");
        System.out.println("4. Back");

        System.out.println("==================================");

        int choice = readChoice(scanner, "Select difficulty: ", 1, 4);
        Difficulty difficulty;

        switch (choice) {
            case 1:
                difficulty = Difficulty.EASY;
                break;
            case 2:
                difficulty = Difficulty.MEDIUM;
                break;
            case 3:
                difficulty = Difficulty.HARD;
                break;
            case 4:
            case -1:
                return;
            default:
                return;
        }
        try {
            Game game = new Game(difficulty);
            game.start();
        } catch (IOException ex) {
            System.out.println("Error while starting the game: " + ex.getMessage());
        }
    }

    private static int readChoice(Scanner scanner, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (!scanner.hasNextLine()) {
                return -1;
            }

            String imput = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(imput);
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Please choose a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
