package com.pluralsight;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Book[] library = new Book[]{
                new Book(1, "978-01", "The Great Gatsby", true, "Jay Gatsby"),
                new Book(2, "978-02", "1984", false, "Winston Smith"),
                new Book(3, "978-03", "Brave New World", true, "Bernard Marx"),
                new Book(4, "978-04", "The Hobbit", false, "Bilbo Baggins"),
                new Book(5, "978-05", "Fahrenheit 451", true, "Guy Montag"),
                new Book(6, "978-06", "Moby Dick", false, "Captain Ahab"),
                new Book(7, "978-07", "War and Peace", false, "Pierre Bezukhov"),
                new Book(8, "978-08", "Hamlet", true, "Ophelia"),
                new Book(9, "978-09", "The Odyssey", false, "Odysseus"),
                new Book(10, "978-10", "Ulysses", true, "Leopold Bloom"),
                new Book(11, "978-11", "The Divine Comedy", false, "Dante Alighieri"),
                new Book(12, "978-12", "Crime and Punishment", true, "Rodion Raskolnikov"),
                new Book(13, "978-13", "Madame Bovary", false, "Emma Bovary"),
                new Book(14, "978-14", "The Iliad", false, "Achilles"),
                new Book(15, "978-15", "Lolita", true, "Humbert Humbert"),
                new Book(16, "978-16", "Catch-22", false, "John Yossarian"),
                new Book(17, "978-17", "The Sound and the Fury", true, "Quentin Compson"),
                new Book(18, "978-18", "Beloved", false, "Sethe"),
                new Book(19, "978-19", "Invisible Man", true, "Jack the Narrator"),
                new Book(20, "978-20", "To the Lighthouse", false, "Lily Briscoe")
        };

        while (true) {
            System.out.println("Menu");
            System.out.println("1) Show Available Books");
            System.out.println("2) Show Checked Out Books");
            System.out.println("3) Exit");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showAvailableBooks(library);
                    break;
                case "2":
                    showCheckedOutBooks(library);
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    public static void showAvailableBooks(Book[] library) {
        System.out.println("\n--- Available Books ---");
        for (Book b : library) {
            if (!b.getCheckout()) {
                System.out.printf("ID: %d | ISBN: %s | Title: %s\n", b.getId(), b.getIsbn(), b.getTitle());
            }
        }

        System.out.print("\nEnter ID to check out or 'exit' to go back: ");
        String input = scanner.nextLine();

        if (!input.equalsIgnoreCase("exit")) {
            try {
                int id = Integer.parseInt(input);
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();

                // Find book by ID and check it out
                for (Book b : library) {
                    if (b.getId() == id && !b.getCheckout()) {
                        b.checkOut(name);
                        System.out.println("Book successfully checked out!");
                        return;
                    }
                }
                System.out.println("Book ID not found or already checked out.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        }
    }

    public static void showCheckedOutBooks(Book[] library) {
        System.out.println("\n--- Checked Out Books ---");
        for (Book b : library) {
            if (b.getCheckout()) {
                System.out.printf("ID: %d | ISBN: %s | Title: %s | Checked out to: %s\n",
                        b.getId(), b.getIsbn(), b.getTitle(), b.getCheckedOutTo());
            }
        }

        System.out.print("\n(C) Check In a book, (X) Go back: ");
        String choice = scanner.nextLine().toUpperCase();

        if (choice.equals("C")) {
            System.out.print("Enter the ID of the book to check in: ");
            try {
                int id = Integer.parseInt(scanner.nextLine());
                for (Book b : library) {
                    if (b.getId() == id && b.getCheckout()) {
                        b.checkIn();
                        System.out.println("Book returned successfully!");
                        return;
                    }
                }
                System.out.println("Book ID not found in checked-out list.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID format.");
            }
        }
    }
}