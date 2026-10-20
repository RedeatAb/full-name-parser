package com.pluralsight;
import java.util.Scanner;
public class parser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your name: ");
        String name = scanner.nextLine().trim();

        String[] parts = name.split(" ");

        String first = parts[0];   // first name is always the first piece
        String middle;
        String last;


    }

}
