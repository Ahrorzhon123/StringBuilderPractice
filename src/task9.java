import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Hello");

        while (true) {
            printMenu();
            int choice = readInt(sc, "Choose option: ");

            switch (choice) {
                case 1:
                    appendText(sc, sb);
                    break;
                case 2:
                    insertText(sc, sb);
                    break;
                case 3:
                    deleteChar(sc, sb);
                    break;
                case 4:
                    sb.reverse();
                    System.out.println("Text reversed.");
                    break;
                case 5:
                    System.out.println("Current text: " + sb);
                    break;
                case 6:
                    System.out.println("Exiting editor.");
                    return;
                default:
                    System.out.println("Invalid option. Choose 1-6.");
                    break;
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== TEXT EDITOR =====");
        System.out.println("1. Append text");
        System.out.println("2. Insert text");
        System.out.println("3. Delete character");
        System.out.println("4. Reverse text");
        System.out.println("5. Show text");
        System.out.println("6. Exit");
    }

    private static void appendText(Scanner sc, StringBuilder sb) {
        System.out.print("Enter text to append: ");
        sb.append(sc.nextLine());
        System.out.println("Updated text: " + sb);
    }

    private static void insertText(Scanner sc, StringBuilder sb) {
        int index = readInt(sc, "Enter position (0.." + sb.length() + "): ");
        if (index < 0 || index > sb.length()) {
            System.out.println("Invalid position. Must be between 0 and " + sb.length() + ".");
            return;
        }
        System.out.print("Enter text to insert: ");
        String text = sc.nextLine();
        sb.insert(index, text);
        System.out.println("Updated text: " + sb);
    }

    private static void deleteChar(Scanner sc, StringBuilder sb) {
        if (sb.length() == 0) {
            System.out.println("Text is empty. Nothing to delete.");
            return;
        }
        int maxIndex = sb.length() - 1;
        int index = readInt(sc, "Enter index (0.." + maxIndex + "): ");
        if (index < 0 || index > maxIndex) {
            System.out.println("Invalid index. Must be between 0 and " + maxIndex + ".");
            return;
        }
        sb.deleteCharAt(index);
        System.out.println("Updated text: " + sb);
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }
            System.out.println("Please enter a valid integer.");
            sc.nextLine();
        }
    }
}