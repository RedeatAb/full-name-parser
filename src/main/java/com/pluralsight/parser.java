package com.pluralsight;
import java.util.Scanner;
    public class parser {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Please enter your name: ");
            String name = scanner.nextLine().trim(); // triming the input

            String[] parts = name.split(" "); // spiliting in the space

            String first = parts[0];   // first name is always the first piece
            String middle;
            String last;

            if (parts.length == 3) {
                middle = parts[1];
                last = parts[2];
            }
            else {
                middle = "(none)"; // put the middle at none
                last = parts[1];
            }

            //display the results
            System.out.println("First name: " + first);
            System.out.println("Middle name: " + middle);
            System.out.println("Last name: " + last);
        }




    }
