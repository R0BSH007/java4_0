import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);

      while (true) {
        System.out.println("\nWybierz opcję:");
        System.out.println("1 - Dodaj nowego studenta");
        System.out.println("2 - Wypisz wszystkich studentów");
        System.out.println("3 - Wyszukaj studenta po imieniu");
        System.out.println("4 - Usuń studentaaa");
        System.out.println("0 - Wyjście");
        System.out.print("Twój wybór: ");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {
          System.out.print("Podaj imię studenta: ");
          String name = scanner.nextLine();

          System.out.print("Podaj nazwisko studenta: ");
          String surname = scanner.nextLine();

          System.out.print("Podaj wiek studenta: ");
          int age = Integer.parseInt(scanner.nextLine());

          System.out.print("Podaj datę urodzenia (np. 2003-05-12): ");
          String date = scanner.nextLine();

          s.addStudent(new Student(name, surname, age, date));
          System.out.println("Dodano studenta.");
        } else if (choice.equals("2")) {
          var students = s.getStudents();
          System.out.println("\nLista studentów:");
          for (Student current : students) {
            System.out.println(current.ToString());
          }
        } else if (choice.equals("3")) {
          System.out.print("Podaj imię szukanego studenta: ");
          String searchName = scanner.nextLine();

          Student found = s.findStudentByName(searchName);
          if (found != null) {
            System.out.println("Znaleziono: " + found.ToString());
          } else {
            System.out.println("Nie znaleziono studenta o takim imieniu.");
          }
        } else if (choice.equals("4")) {
          System.out.print("Podaj imię studenta do usunięcia: ");
          String name = scanner.nextLine();

          System.out.print("Podaj nazwisko studenta do usunięcia: ");
          String surname = scanner.nextLine();

          if (s.removeStudent(name, surname)) {
            System.out.println("Usunięto studenta.");
          } else {
            System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
          }
        } else if (choice.equals("0")) {
          break;
        } else {
          System.out.println("Nieznana opcja.");
        }
      }

      scanner.close();
    } catch (IOException e) {
      System.out.println("Błąd operacji na pliku: " + e.getMessage());
    }
  }
}