package Prac2;

import java.util.Scanner;

public class prac2_5 {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            if (!SCANNER.hasNextLine()) {
                return;
            }
            String choice = SCANNER.nextLine().trim();

            switch (choice) {
                case "1" -> performCalculation();
                case "2" -> printProgramInfo();
                case "3" -> printDeveloperInfo();
                case "4" -> {
                    System.out.println("Выход из программы. До свидания!");
                    return;
                }
                default -> System.out.println("Ошибка: выберите пункт меню от 1 до 4.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== Главное меню ===");
        System.out.println("1 - выполнить расчет");
        System.out.println("2 - информация о программе");
        System.out.println("3 - информация о разработчике");
        System.out.println("4 - выход");
        System.out.print("Ваш выбор: ");
    }

    private static void printProgramInfo() {
        System.out.println();
        System.out.println("=== Информация о программе ===");
        System.out.println("Программа вычисляет кинетическую энергию движущегося объекта.");
        System.out.println("Формула: E = (m * v^2) / 2, где");
        System.out.println("m - масса объекта в килограммах (m >= 0),");
        System.out.println("v - скорость объекта в метрах в секунду (v >= 0).");
    }

    private static void printDeveloperInfo() {
        System.out.println();
        System.out.println("=== Информация о разработчике ===");
        System.out.println("Разработчик: я");
        System.out.println("Лабораторная работа 2, задание 5");
    }

    private static void performCalculation() {
        System.out.println();
        System.out.println("=== Расчет кинетической энергии ===");

        Double mass = readNonNegativeDouble("Введите массу объекта (кг, m >= 0): ");
        if (mass == null) {
            System.out.println("Расчет отменен.");
            return;
        }

        Double velocity = readNonNegativeDouble("Введите скорость объекта (м/с, v >= 0): ");
        if (velocity == null) {
            System.out.println("Расчет отменен.");
            return;
        }

        double energy = calculateEnergy(mass, velocity);
        printResult(mass, velocity, energy);
    }

    private static Double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!SCANNER.hasNextLine()) {
                return null;
            }

            String input = SCANNER.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) {
                return null;
            }

            try {
                double value = Double.parseDouble(input);
                if (value < 0) {
                    System.out.println("Ошибка: значение не может быть отрицательным. Повторите ввод или введите exit для выхода.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число. Повторите ввод или введите exit для выхода.");
            }
        }
    }

    private static double calculateEnergy(double mass, double velocity) {
        return mass * velocity * velocity / 2.0;
    }

    private static void printResult(double mass, double velocity, double energy) {
        System.out.println();
        System.out.println("=== Результаты расчета ===");
        System.out.println("Масса: " + mass + " кг");
        System.out.println("Скорость: " + velocity + " м/с");
        System.out.printf("Кинетическая энергия: %.2f Дж%n", energy);
    }
}
