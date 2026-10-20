package com.pluralsight;
import java.util.Scanner;
public class parser {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // 1. Read the whole name and trim outer spaces
            System.out.print("Please enter your name: ");
            String name = scanner.nextLine().trim();

            // 2. Split into pieces on spaces
            String[] parts = name.split(" ");

            // 3. Declare variables before the if so they're usable after it
            String first = parts[0];   // first name is always the first piece
            String middle;
            String last;

            // 4. Decide based on how many pieces there are
            if (parts.length == 3) {
                middle = parts[1];
                last = parts[2];
            } else {
                middle = "(none)";
                last = parts[1];
            }

            // 5. Display the results
            System.out.println("First name: " + first);
            System.out.println("Middle name: " + middle);
            System.out.println("Last name: " + last);
        }
    }


}
