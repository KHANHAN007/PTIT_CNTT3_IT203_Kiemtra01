import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.regex.Pattern;

public class main {
    static Scanner sc = new Scanner(System.in);
    static int MAX = 100;
    static String[] students = new String[MAX];
    static int size = 0;
    static Pattern pattern = Pattern.compile("^B\\d{7}$");

    static void main() {
        int choice;
        do {
            displayManu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    displayAll();
                    break;
                case 2:
                    addMSSV();
                    break;
                case 3:
                    updateStudent(sc);
                    break;
                case 4:
                    deleteMSSV();
                    break;
                case 5:
                    searchMSSV();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");

            }
        } while (choice != 6);

    }

    static void displayManu() {
        System.out.println("\n----- MSSV MANAGEMENT -----");
        System.out.println("1. Display All MSSV");
        System.out.println("2. Add MSSV");
        System.out.println("3. Update MSSV");
        System.out.println("4. Delete MSSV");
        System.out.println("5. Search MSSV");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    static void displayAll() {
        if (size == 0) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.println("\nList of MSSV:");
        for (int i = 0; i < size; i++) {
            System.out.printf("%d. %s%n", i + 1, students[i]);
        }
    }

    static boolean checkMSSV(String mssv) {
        for (int i = 0; i < size; i++) {
            if (students[i].equals(mssv)) {
                return false;
            }
        }
        return true;
    }

    private static String readValidMSSV(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
             if (!checkMSSV(input)) {
                System.out.println("MSSV already exists.");
            } else if (pattern.matcher(input).matches()) {
                return input;
            } else {
                System.out.println("Invalid MSSV. Format must be: B followed by exactly 7 digits (e.g., B2101234). Try again.");
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    static void addMSSV() {
        if (size == MAX) {
            System.out.println("Array is full. Cannot add more MSSV.");
            return;
        }
        String mssv = readValidMSSV(sc, "Enter new MSSV: ");
        students[size++] = mssv;
        System.out.println("Added successfully.");
    }

    private static void updateStudent(Scanner scanner) {
        if (size == 0) {
            System.out.println("The list is empty. Nothing to update.");
            return;
        }
        displayAll();
        int pos = readInt(scanner, "Enter position to update (1 to " + size + "): ");
        if (pos < 1 || pos > size) {
            System.out.println("Invalid position.");
            return;
        }
        String newMssv = readValidMSSV(scanner, "Enter new MSSV: ");
        students[pos - 1] = newMssv;
        System.out.println("Updated successfully.");
    }

    static void deleteMSSV() {
        if (size == 0) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        displayAll();
        int pos = readInt(sc, "Enter position to delete (1 to " + size + "): ");
        if (pos < 1 || pos > size) {
            System.out.println("Invalid position.");
        } else {
            for (int i = pos - 1; i < size - 1; ++i) {
                students[i] = students[i + 1];
            }
            students[size - 1] = null;
            --size;
            System.out.println("Deleted successfully.");
        }
    }

    static void searchMSSV() {
        if (size == 0) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.print("Enter search string: ");
        String query = sc.nextLine().toLowerCase();
        boolean found = false;
        System.out.println("Search results:");
        for (int i = 0; i < size; i++) {
            if (students[i].toLowerCase().contains(query)) {
                System.out.printf("%d. %s%n", i + 1, students[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching MSSV found.");
        }
    }
}
