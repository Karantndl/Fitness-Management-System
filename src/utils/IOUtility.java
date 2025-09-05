package utils;

import java.util.Scanner;

public class IOUtility {
    public static void printMenu() {
        System.out.println("Please choose between 1-4 for your desired output: ");
        System.out.println("1. Display session timetable");
        System.out.println("2. Book a session");
        System.out.println("3. Cancel a booking");
        System.out.println("4. Exit");
    }

    public static int getIntInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print(prompt);
        }
        return scanner.nextInt();
    }

    public static String getStringInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        scanner.nextLine();
        return scanner.nextLine().trim();
    }
}
