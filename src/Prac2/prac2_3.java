package Prac2;

import java.util.Scanner;

public class prac2_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите целое число N (N > 0): ");
        long n;
        try {
            n = Long.parseLong(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: N должен быть целым числом.");
            return;
        }

        if (n <= 0) {
            System.out.println("Ошибка: N должно быть больше нуля.");
            return;
        }

        boolean hasOddDigit = false;
        long value = n;
        while (value > 0) {
            long digit = value % 10;
            if (digit % 2 != 0) {
                hasOddDigit = true;
                break;
            }
            value /= 10;
        }

        System.out.println(hasOddDigit);
    }
}
