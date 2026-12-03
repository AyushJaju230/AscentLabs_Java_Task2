
import java.util.Scanner;

public class TextToolkit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TEXT TOOLKIT =====");

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        int choice;

        do {
            System.out.println("\n1. Count Characters");
            System.out.println("2. Count Words");
            System.out.println("3. Reverse Text");
            System.out.println("4. Convert to Uppercase");
            System.out.println("5. Check Palindrome");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Total Characters: " + text.length());
                    break;

                case 2:
                    String trimmed = text.trim();
                    int words = trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;
                    System.out.println("Total Words: " + words);
                    break;

                case 3:
                    String reversed = new StringBuilder(text).reverse().toString();
                    System.out.println("Reversed Text: " + reversed);
                    break;

                case 4:
                    System.out.println("Uppercase: " + text.toUpperCase());
                    break;

                case 5:
                    String clean = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
                    String reverse = new StringBuilder(clean).reverse().toString();

                    if (clean.equals(reverse)) {
                        System.out.println("It is a Palindrome.");
                    } else {
                        System.out.println("It is not a Palindrome.");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Text Toolkit!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}