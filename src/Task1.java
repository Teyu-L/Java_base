import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Задание 1: Вычисление математической функции ===");
        System.out.println("Функция: y = 3 * x^6 - 6 * x^2 - 5");
        System.out.print("Введите значение x: ");

        if (scanner.hasNextDouble()) {
            double x = scanner.nextDouble();
            int y = (int)(3 * Math.pow(x, 6) - 6 * Math.pow(x, 2) - 5);
            System.out.println("Результат: y = " + y);
        } else {
            System.out.println("Ошибка: введено некорректное число для x.");
        }
        long x = 8990000098766l;
    }
}
