package Prac4;

import java.util.Objects;
import java.util.Scanner;

public class prac4_3 {
    // Программа реализует объектно-ориентированную иерархию физических объектов с расчетом кинетической энергии (на основе задачи из prac3_5), демонстрируя инкапсуляцию, наследование, переопределение методов и полиморфизм.

    public static abstract class MovingObject {
        private String name;
        private double mass;
        private double velocity;

        public MovingObject(String name, double mass, double velocity) {
            if (mass < 0 || velocity < 0) {
                throw new IllegalArgumentException("Mass and velocity must be non-negative.");
            }
            this.name = name;
            this.mass = mass;
            this.velocity = velocity;
        }

        public String getName() { return name; }
        public double getMass() { return mass; }
        public double getVelocity() { return velocity; }

        public abstract double calculateKineticEnergy();

        public void printInfo() {
            System.out.println("Object: " + name + ", Mass: " + mass + " kg, Velocity: " + velocity + " m/s, Energy: " + calculateKineticEnergy() + " J");
        }

        @Override
        public String toString() {
            return "MovingObject{name='" + name + "', mass=" + mass + ", velocity=" + velocity + "}";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MovingObject that = (MovingObject) o;
            return Double.compare(that.mass, mass) == 0 && Double.compare(that.velocity, velocity) == 0 && Objects.equals(name, that.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, mass, velocity);
        }
    }

    public static class Vehicle extends MovingObject {
        private int wheelsCount;

        public Vehicle(String name, double mass, double velocity, int wheelsCount) {
            super(name, mass, velocity);
            this.wheelsCount = wheelsCount;
        }

        @Override
        public double calculateKineticEnergy() {
            return getMass() * getVelocity() * getVelocity() / 2.0;
        }

        @Override
        public void printInfo() {
            System.out.println("Vehicle [Wheels: " + wheelsCount + "] " + getName() + " Energy: " + calculateKineticEnergy() + " J");
        }
    }

    public static class Projectile extends MovingObject {
        private String caliber;

        public Projectile(String name, double mass, double velocity, String caliber) {
            super(name, mass, velocity);
            this.caliber = caliber;
        }

        @Override
        public double calculateKineticEnergy() {
            return getMass() * getVelocity() * getVelocity() / 2.0;
        }

        @Override
        public void printInfo() {
            System.out.println("Projectile [Caliber: " + caliber + "] " + getName() + " Energy: " + calculateKineticEnergy() + " J");
        }
    }

    public static void main(String[] args) {
        MovingObject[] objects = {
            new Vehicle("Car", 1200.0, 25.0, 4),
            new Projectile("Bullet", 0.015, 800.0, "9mm")
        };

        for (MovingObject obj : objects) {
            obj.printInfo();
            System.out.println(obj);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Menu Demonstration ---");
        System.out.println("1 - Quick test calculation");
        System.out.println("2 - Exit");
        System.out.print("Choice: ");
        if (scanner.hasNextLine()) {
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                Vehicle testCar = new Vehicle("TestCar", 1000.0, 20.0, 4);
                testCar.printInfo();
            }
        }
    }
}
