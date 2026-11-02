package Prac3;

import java.util.Scanner;

public class prac3_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива N (N > 0, N — чётное): ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: N должен быть целым числом.");
            return;
        }

        if (n <= 0 || n % 2 != 0) {
            System.out.println("Ошибка: N должно быть положительным чётным числом.");
            return;
        }

        System.out.print("Введите " + n + " элементов массива через пробел: ");
        String[] parts = scanner.nextLine().trim().split("\\s+");
        if (parts.length != n) {
            System.out.println("Ошибка: ожидалось " + n + " элементов, получено " + parts.length + ".");
            return;
        }

        int[] a = new int[n];
        try {
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(parts[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: все элементы должны быть целыми числами.");
            return;
        }

        System.out.print("A2, A4, ..., AN: ");
        for (int i = 1; i < n; i += 2) {
            System.out.print(a[i]);
            if (i + 2 < n) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
