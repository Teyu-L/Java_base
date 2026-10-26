import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        // Блок 1: приглашение для пользователя, что данная программа выполняет
        System.out.println("=== Задание 4: Расчет кинетической энергии тела ===");
        System.out.println("Данная программа вычисляет кинетическую энергию движущегося объекта по формуле:");
        System.out.println("E = (m * v^2) / 2, где");
        System.out.println("m — масса объекта (кг), v — скорость объекта (м/с).");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        // Блок 2: приглашение для пользователя ввести необходимые для расчета данные
        System.out.print("Введите массу объекта (кг, m >= 0): ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Ошибка: масса должна быть числом.");
            return;
        }
        double mass = scanner.nextDouble();

        System.out.print("Введите скорость объекта (м/с, v >= 0): ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Ошибка: скорость должна быть числом.");
            return;
        }
        double velocity = scanner.nextDouble();

        // Блок 3: валидация введенных данных
        if (mass < 0) {
            System.out.println("Ошибка валидации: масса не может быть отрицательной!");
            return;
        }
        if (velocity < 0) {
            System.out.println("Ошибка валидации: скорость не может быть отрицательной!");
            return;
        }

        // Блок 4: выполнение расчета по заданной формуле
        double energy = (mass * velocity * velocity) / 2.0;

        // Блок 5: вывод на консоль для пользователя результатов расчетов
        System.out.println();
        System.out.println("=== Результаты расчета ===");
        System.out.println("Масса: " + mass + " кг");
        System.out.println("Скорость: " + velocity + " м/с");
        System.out.println("Кинетическая энергия (E): " + energy + " Дж");
    }
}
