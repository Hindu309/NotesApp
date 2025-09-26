package task4;


	import java.io.*;
	import java.util.Scanner;

	public class NotesApp {
	    private static final String FILE_NAME = "notes.txt";

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\n===== Notes App =====");
	            System.out.println("1. Write a Note");
	            System.out.println("2. View Notes");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
	            choice = scanner.nextInt();
	            scanner.nextLine(); // consume newline

	            switch (choice) {
	                case 1 -> writeNote(scanner);
	                case 2 -> readNotes();
	                case 3 -> System.out.println("Exiting... Goodbye!");
	                default -> System.out.println("❌ Invalid choice, try again.");
	            }
	        } while (choice != 3);

	        scanner.close();
	    }

	    // Method to write a note (append mode)
	    private static void writeNote(Scanner scanner) {
	        System.out.print("Enter your note: ");
	        String note = scanner.nextLine();

	        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
	            writer.write(note + System.lineSeparator());
	            System.out.println("✅ Note saved successfully.");
	        } catch (IOException e) {
	            System.out.println("❌ Error writing note: " + e.getMessage());
	        }
	    }

	    // Method to read all notes
	    private static void readNotes() {
	        System.out.println("\n📖 Your Notes:");
	        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
	            String line;
	            int count = 1;
	            while ((line = reader.readLine()) != null) {
	                System.out.println(count++ + ". " + line);
	            }
	        } catch (FileNotFoundException e) {
	            System.out.println("⚠ No notes found. Start writing your first note!");
	        } catch (IOException e) {
	            System.out.println("❌ Error reading notes: " + e.getMessage());
	        }
	    }
	}

	


