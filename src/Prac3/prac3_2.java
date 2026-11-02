package Prac3;

import java.util.Scanner;

public class prac3_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива N (N > 0): ");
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

        int maxCount = 0;
        int bestValue = a[0];
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                bestValue = a[i];
            }
        }

        System.out.println("Максимальное количество одинаковых элементов: " + maxCount);
        System.out.println("Значение элемента: " + bestValue);
    }
}
