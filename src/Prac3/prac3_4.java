package Prac3;

import java.util.Scanner;

public class prac3_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите порядок матрицы N (нечётное, N > 0): ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: N должен быть целым числом.");
            return;
        }

        if (n <= 0 || n % 2 == 0) {
            System.out.println("Ошибка: N должно быть положительным нечётным числом.");
            return;
        }

        int[][] a = new int[n][n];
        System.out.println("Введите строки матрицы (по " + n + " чисел в строке):");
        for (int i = 0; i < n; i++) {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            if (parts.length != n) {
                System.out.println("Ошибка: в строке " + (i + 1) + " ожидалось " + n + " чисел.");
                return;
            }
            try {
                for (int j = 0; j < n; j++) {
                    a[i][j] = Integer.parseInt(parts[j]);
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: все элементы должны быть целыми числами.");
                return;
            }
        }

        StringBuilder result = new StringBuilder();
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        while (top <= bottom && left <= right) {
            for (int i = top; i <= bottom; i++) {
                result.append(a[i][left]).append(' ');
            }
            left++;

            for (int j = left; j <= right; j++) {
                result.append(a[bottom][j]).append(' ');
            }
            bottom--;

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.append(a[i][right]).append(' ');
                }
                right--;
            }

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result.append(a[top][j]).append(' ');
                }
                top++;
            }
        }

        System.out.println("Обход по спирали: " + result.toString().trim());
    }
}
