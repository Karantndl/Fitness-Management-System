import impl.PilatesSession;
import impl.YogaSession;
import impl.ZumbaSession;
import interfaces.Session;

import java.util.Scanner;

import static utils.IOUtility.getIntInput;
import static utils.IOUtility.getStringInput;
import static utils.IOUtility.printMenu;

/**
 * - Fitness Center Management System
 */
public class FitAll {
    public static Session[] sessions;
    public static void main(String[] args) {
        initializeSessions();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Welcome to our Fitness Center Management System");
            printMenu();
            int choice = getIntInput(scanner, "Enter your choice: ");
            switch (choice) {
                case 1:
                    showSessions();
                    break;
                case 2:
                    bookSession(scanner);
                    break;
                case 3:
                    cancelSession(scanner);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void initializeSessions() {
        sessions = new Session[]{
                new YogaSession("Yoga", "Low", "Monday", "10:00 AM", 60, 10, "Hatha", 10),
                new PilatesSession("Pilates", "Medium", "Wednesday", "2:00 PM", 45, 1, "Mat", "Beginner"),
                new ZumbaSession("Zumba", "High", "Friday", "6:00 PM", 50, 15, "Salsa", 300)
        };
    }


    private static void showSessions() {
        System.out.println("\nSession Timetable:");
        System.out.println("SessionID | SessionName | Fitness Level | Day       | Start Time | Duration | Available Spaces | Additional Info                   ");
        for (Session session : sessions) {
            if (session instanceof PilatesSession pilatesSession) {
                pilatesSession.showDetails();
            } else if (session instanceof YogaSession yogaSession) {
                yogaSession.showDetails();
            } else if (session instanceof ZumbaSession zumbaSession) {
                zumbaSession.showDetails();
            }
        }
    }

    private static void bookSession(Scanner scanner) {
        String name = getStringInput(scanner, "Enter Participant Name: ");
        int sessionId = getIntInput(scanner, "Enter Session ID: ");
        try {
            Session session = findSessionById(sessionId);
            if (session == null) {
                System.out.println("Error: Invalid Session ID!");
                return;
            }
            session.book(sessionId, name);
            System.out.printf("Registration successful! %s has been added to %s (Session ID: %d).%nRemaining spaces: %d%n",
                    name, session.getSessionName(), session.getSessionId(), session.getSpacesLeft());
        } catch (IllegalStateException e) {
            System.out.printf("Error: %s%n", e.getMessage());
        }
    }

    private static void cancelSession(Scanner scanner) {
        String name = getStringInput(scanner, "Enter Participant Name: ");
        int sessionId = getIntInput(scanner, "Enter Session ID: ");
        try {
            Session session = findSessionById(sessionId);
            if (session == null) {
                System.out.println("Error: Invalid Session ID!");
                return;
            }
            session.cancel( sessionId, name);
            System.out.printf("Cancellation successful! %s has been removed from %s (Session ID: %d).%nRemaining spaces: %d%n",
                    name, session.getSessionName(), session.getSessionId(), session.getSpacesLeft());
        } catch (IllegalStateException e) {
            System.out.printf("Error: %s%n", e.getMessage());
        }
    }

    private static Session findSessionById(int sessionId) {
        for (Session session : sessions) {
            if (session.getSessionId() == sessionId) {
                return session;
            }
        }
        return null;
    }
}