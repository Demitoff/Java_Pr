package pr5;

/*
Интерфейс Shape требует обязательной реализации методов площади и периметра.
Но мы добавили метод printInfo со словом default.
Это значит, что мы написали готовый код прямо внутри интерфейса.
Классам квадрата и круга больше не нужно писать этот метод самим.
Они просто реализуют площадь и периметр, а метод printInfo достанется
им по наследству и распечатает результаты. Это экономит время
и позволяет не дублировать код вывода
 */

public class Task5_5_Shape {
    interface Shape {
        double getArea();
        double getPerimeter();

        // Метод по умолчанию, не требует реализации в классах
        default void printInfo() {
            IO.println("Площадь " + getArea() + ", периметр " + getPerimeter());
        }
    }

    static class Square implements Shape {
        private double side;

        public Square(double side) { this.side = side; }

        @Override
        public double getArea() { return side * side; }

        @Override
        public double getPerimeter() { return 4 * side; }
    }

    static class Circle implements Shape {
        private double radius;

        public Circle(double radius) { this.radius = radius; }

        @Override
        public double getArea() { return Math.PI * radius * radius; }

        @Override
        public double getPerimeter() { return 2 * Math.PI * radius; }
    }

    public static void main(String[] args) {
        Shape square = new Square(5);
        Shape circle = new Circle(3);

        square.printInfo();
        circle.printInfo();
    }
}
