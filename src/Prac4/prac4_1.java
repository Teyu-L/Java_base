package Prac4;

public class prac4_1 {
    // Данный класс реализует двумерный вектор с приватными полями координат начала и конца, а также методы сложения векторов, скалярного произведения, умножения на число, вычисления длины и демонстрацию их работы.

    private static class Vector2D {
        private double x1, y1, x2, y2;

        public Vector2D(double x1, double y1, double x2, double y2) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
        }

        public double getDx() {
            return x2 - x1;
        }

        public double getDy() {
            return y2 - y1;
        }

        public Vector2D add(Vector2D other) {
            double newDx = this.getDx() + other.getDx();
            double newDy = this.getDy() + other.getDy();
            return new Vector2D(this.x1, this.y1, this.x1 + newDx, this.y1 + newDy);
        }

        public double dotProduct(Vector2D other) {
            return this.getDx() * other.getDx() + this.getDy() * other.getDy();
        }

        public Vector2D multiply(double scalar) {
            double newDx = this.getDx() * scalar;
            double newDy = this.getDy() * scalar;
            return new Vector2D(this.x1, this.y1, this.x1 + newDx, this.y1 + newDy);
        }

        public double length() {
            double dx = getDx();
            double dy = getDy();
            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public String toString() {
            return "Vector from (" + x1 + ", " + y1 + ") to (" + x2 + ", " + y2 + ") [dx=" + getDx() + ", dy=" + getDy() + "]";
        }
    }

    public static void main(String[] args) {
        Vector2D v1 = new Vector2D(1, 2, 4, 6);
        Vector2D v2 = new Vector2D(5, 1, 7, 4);

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);

        Vector2D sum = v1.add(v2);
        System.out.println("Sum (v1 + v2): " + sum);

        System.out.println("Length of v1: " + v1.length());
        System.out.println("Dot product (v1 . v2): " + v1.dotProduct(v2));

        Vector2D scaled = v1.multiply(2.0);
        System.out.println("v1 * 2: " + scaled);
    }
}
