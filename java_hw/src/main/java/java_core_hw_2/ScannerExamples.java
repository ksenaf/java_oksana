package java_core_hw_2;

import java.util.Scanner;

public class ScannerExamples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = scanner.nextInt();

        System.out.println("Enter your name and surname: ");
        scanner.nextLine();
        String nameSurname = scanner.nextLine();

        System.out.println("Your age is: " + age);
        System.out.println("Your name is: " + nameSurname);

    }
}
