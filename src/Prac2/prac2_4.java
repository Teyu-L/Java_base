package Prac2;

import java.util.Scanner;

public class prac2_4 {
    public static double printAndGetFraction(double number) {
        long integerPart = (long) number;
        double fractionPart = number - integerPart;

        System.out.println("Введенное число: " + number);
        System.out.println("Целая часть: " + integerPart);
        System.out.println("Дробная часть: " + fractionPart);

        return fractionPart;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите вещественное число: ");
        double number;
        try {
            number = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не число.");
            return;
        }

        double fraction = printAndGetFraction(number);
        System.out.println("Метод вернул дробную часть: " + fraction);
    }
}
