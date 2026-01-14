import java.io.*;
import java.util.Scanner;

class FileManagement {
  private String fileName = "MyFile.txt";

  public void read() throws IOException {
    File file = new File(fileName);

    if (!file.exists()) {
      System.out.println("(file not found)");
      return;
    }

    Scanner reader = new Scanner(file);

    if (!reader.hasNextLine()) {
      System.out.println("(file is empty)");
      reader.close();
      return;
    }

    System.out.println("\n--- File Content ---");
    while (reader.hasNextLine()) {
      System.out.println(reader.nextLine());
    }
    reader.close();
  }

  public void append(String text) throws IOException {
    File file = new File(fileName);

    if (!file.exists()) {
      System.out.println("(file not found)");
      return;
    }

    FileWriter writer = new FileWriter(fileName, true); // append mode
    writer.write(text + "\n");
    writer.close();
    System.out.println("Text added successfully!");
  }

  public void search(String word) throws IOException {
    File file = new File(fileName);

    if (!file.exists()) {
      System.out.println("(file not found)");
      return;
    }

    Scanner reader = new Scanner(file);
    boolean found = false;

    while (reader.hasNextLine()) {
      String line = reader.nextLine();
      if (line.contains(word)) {
        found = true;
        break;
      }
    }
    reader.close();

    if (found)
      System.out.println("Word found in file!");
    else
      System.out.println("Word not found.");
  }
}

public class Main {
  public static void main(String[] args) throws IOException {
    Scanner sc = new Scanner(System.in);
    FileManagement fm = new FileManagement();
    int choice;

    // Ensure MyFile.txt exists
    File f = new File("MyFile.txt");
    if (!f.exists())
      f.createNewFile();

    do {
      System.out.println("\n1. Read File");
      System.out.println("2. Search Text");
      System.out.println("3. Add Text");
      System.out.println("4. Exit");
      System.out.print("Enter choice: ");
      choice = sc.nextInt();
      sc.nextLine();

      if (choice == 1)
        fm.read();
      else if (choice == 2) {
        System.out.print("Enter word to search: ");
        fm.search(sc.nextLine());
      } else if (choice == 3) {
        System.out.print("Enter text to add: ");
        fm.append(sc.nextLine());
      } else if (choice == 4)
        System.out.println("Exiting...");
      else
        System.out.println("Invalid choice!");
    } while (choice != 4);

    sc.close();
  }
}
