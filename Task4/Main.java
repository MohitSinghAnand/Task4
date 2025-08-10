import java.util.Scanner;

public class Main {

    public static void printMenu() {
        System.out.println(" Simple Notes App");
        System.out.println("1. Add note");
        System.out.println("2. View notes");
        System.out.println("3. Delete note");
        System.out.println("4. Exit");
        System.out.print("Select: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NotesManager manager = new NotesManager();

        while (true) {
            printMenu();
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter text: ");
                    String text = scanner.nextLine();
                    manager.addNote(title, text);
                    System.out.println("Note added.");
                    break;
                case 2:
                    manager.viewNotes();
                    break;
                case 3:
                    System.out.print("Enter note number to delete: ");
                    try {
                        int noteNumber = Integer.parseInt(scanner.nextLine());
                        manager.deleteNote(noteNumber);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                    }
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }
}
