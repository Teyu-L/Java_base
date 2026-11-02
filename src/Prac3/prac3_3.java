package Prac3;

import java.util.Scanner;

public class prac3_3 {
    public static double[] buildAverages(int[] a) {
        int n = a.length;
        double[] b = new double[n];
        double suffixSum = 0;
        int count = 0;

        for (int k = n - 1; k >= 0; k--) {
            suffixSum += a[k];
            count++;
            b[k] = suffixSum / count;
        }

        return b;
    }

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

        double[] b = buildAverages(a);

        System.out.println("Массив A: " + java.util.Arrays.toString(a));
        System.out.print("Массив B: ");
        for (int k = 0; k < n; k++) {
            System.out.printf("%.2f", b[k]);
            if (k < n - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
