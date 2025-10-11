package java_core_hw_2;

import java.util.Scanner;

public class IfElseConstruction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int personAge = scanner.nextInt();

        if(personAge < 18) {
            System.out.println("You are small!");
        } else if (personAge > 18) {
            System.out.println("You are an adult!");
        } else {
            System.out.println("You are 18 years old!");
        }


    }
}
