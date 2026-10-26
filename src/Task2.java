import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Задание 2: Подсчет положительных и отрицательных чисел ===");
        System.out.println("Введите три целых числа:");

        if (scanner.hasNextInt()) {
            int a = scanner.nextInt();
            if (scanner.hasNextInt()) {
                int b = scanner.nextInt();
                if (scanner.hasNextInt()) {
                    int c = scanner.nextInt();

                    int positiveCount = 0;
                    int negativeCount = 0;

                    if (a > 0) {
                        positiveCount++;
                    } else if (a < 0) {
                        negativeCount++;
                    }

                    if (b > 0) {
                        positiveCount++;
                    } else if (b < 0) {
                        negativeCount++;
                    }

                    if (c > 0) {
                        positiveCount++;
                    } else if (c < 0) {
                        negativeCount++;
                    }

                    System.out.println("Количество положительных чисел: " + positiveCount);
                    System.out.println("Количество отрицательных чисел: " + negativeCount);
                } else {
                    System.out.println("Ошибка: третье значение не является целым числом.");
                }
            } else {
                System.out.println("Ошибка: второе значение не является целым числом.");
            }
        } else {
            System.out.println("Ошибка: первое значение не является целым числом.");
        }
    }
}
