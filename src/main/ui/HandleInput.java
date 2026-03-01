package ui;

import java.time.LocalDate;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// This class is responsible for handling inputs from the user and returning them to the program per prompt.
@ExcludeFromJacocoGeneratedReport
public class HandleInput {
    private Scanner input;

    public HandleInput() {
        input = new Scanner(System.in);
    }

    // EFFECTS: Reads a line of text
    public String readString(String prompt) {
        System.out.println(prompt);
        return input.next();
    }

    // EFFECTS: Asks for a long until a valid number is given
    public long readLong(String prompt) {
        while (true) {
            System.out.println(prompt);
            if (input.hasNextLong()) {
                long value = input.nextLong();
                input.nextLine();
                return value;
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                input.next(); 
            }
        }
    }

    // EFFECTS: Repeatedly asks for date components until a valid LocalDate is formed
    public LocalDate readDate() {
        while (true) {
            try {
                System.out.println("\nEnter transaction date details:");
                int year = (int) readLong(" - Year (YYYY):");
                int month = (int) readLong(" - Month (1-12):");
                int day = (int) readLong(" - Day (1-31):");

                return LocalDate.of(year, month, day);

            } catch (java.time.DateTimeException e) {
                System.out.println("Invalid date: " + e.getMessage() + ". Please try again.");
            }
        }
    }

    // EFFECTS: Ask user for Buy or Sell
    public String askTradeType() {        
        String selection = "";  // force entry into loop

        while (!(selection.equals("b") || selection.equals("s"))) {
            System.out.println("\nWhat kind of transaction was this? Select from:");
            System.out.println("\tB -> Purchase/Buy");
            System.out.println("\tS -> Sale");
            selection = input.next();
            selection = selection.toLowerCase();
        }

        if (selection.equals("b")) {
            return "BUY";
        } else {
            return "SELL";
        }
    }

    // EFFECTS: Holds the user at current prompt, wherever called
    public void holdScreen() {
        System.out.println("\nEnter 'q' to go back to the menu.");
        String selection = input.next();
        while (!selection.equals("q")) {
            selection = input.nextLine();
        }
    }
}
