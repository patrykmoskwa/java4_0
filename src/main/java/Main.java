/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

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
        System.out.println("3 - Usuń studenta");
        System.out.println("4 - Znajdz studenta po imieniu");
        System.out.println("0 - Wyjdź");
        System.out.print("Twój wybór: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
          System.out.print("Podaj imię studenta: ");
          String name = scanner.nextLine();

          System.out.print("Podaj nazwisko studenta: ");
          String surname = scanner.nextLine();

          System.out.print("Podaj wiek studenta: ");
          int age = Integer.parseInt(scanner.nextLine());

          System.out.print("Podaj datę urodzenia (bez spacji, np 01-01-2011): ");
          String birthDate = scanner.nextLine();

          s.addStudent(new Student(name, surname, age, birthDate));
        } else if (choice.equals("2")) {
          var students = s.getStudents();
          for (Student current : students) {
            System.out.println(current.ToString());
          }
        } else if (choice.equals("3")) {
          System.out.print("Podaj imię studenta do usunięcia: ");
          String name = scanner.nextLine();

          System.out.print("Podaj nazwisko studenta do usunięcia: ");
          String surname = scanner.nextLine();

          if (s.removeStudent(name, surname)) {
            System.out.println("Usunięto studenta z bazy.");
          } else {
            System.out.println("Nie znaleziono takiego studenta.");
          }
        } else if (choice.equals("4")) {
          System.out.print("Podaj imię studenta do wyszukania: ");
          String name = scanner.nextLine();

          Student found = s.findStudentByName(name);
          if (found != null) {
            System.out.println("Znaleziono: " + found.ToString());
          } else {
            System.out.println("Nie znaleziono studenta o podanym imieniu.");
          }
        } else if (choice.equals("0")) {
          break;
        } else {
          System.out.println("Nieznana opcja.");
        }
      }

      scanner.close();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}