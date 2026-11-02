package Prac2;

public class prac2_1 {
    public static void main(String[] args) {
        System.out.println("Таблица косинусов");
        System.out.println("Угол (град.) | cos(x)");
        System.out.println("-------------------------");
        for (int degree = 0; degree <= 90; degree += 5) {
            double value = Math.cos(Math.toRadians(degree));
            System.out.printf("%11d° | %.4f%n", degree, value);
        }
    }
}
