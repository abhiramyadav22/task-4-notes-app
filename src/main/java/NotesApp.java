import java.io.*;
import java.util.Scanner;

public class NotesApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        while (true) {
            System.out.println("\n--- Notes App ---");
            System.out.println("1. Write Note");
            System.out.println("2. Read Notes");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // clear input

            switch (choice) {

                case 1:
                    System.out.print("Enter your note: ");
                    String note = sc.nextLine();

                    try (FileWriter fw = new FileWriter(fileName, true)) {
                        fw.write(note + "\n");
                        System.out.println("Note saved successfully.");
                    } catch (IOException e) {
                        System.out.println("Error writing note.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Saved Notes ---");
                    try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
                        String line;
                        while ((line = br.readLine()) != null) {
                            System.out.println(line);
                        }
                    } catch (IOException e) {
                        System.out.println("No notes found yet.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
