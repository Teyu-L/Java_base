package Prac2;

import java.util.Scanner;

public class prac2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите вещественное число X: ");
        double x;
        try {
            x = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: X должен быть числом.");
            return;
        }

        System.out.print("Введите целое число N (N > 0): ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: N должен быть целым числом.");
            return;
        }

        if (n <= 0) {
            System.out.println("Ошибка: N должно быть больше нуля.");
            return;
        }

        double sum = 1.0;
        double term = 1.0;
        for (int k = 1; k <= n; k++) {
            term *= -x * x / ((2 * k - 1) * (2 * k));
            sum += term;
        }

        System.out.printf("Приближенное значение cos(X) = %.6f%n", sum);
        System.out.printf("Точное значение Math.cos(X)  = %.6f%n", Math.cos(x));
    }
}
