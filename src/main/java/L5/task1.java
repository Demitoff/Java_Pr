package L5;

/*
Задание 1 .Создайте интерфейс Drawable с методом void draw().
Реализуйте этот интерфейс в классах Circle и Rectangle,
предоставив собственную реализацию метода draw() для каждой фигуры.
 */

public class task1 {

    // Интерфейс это просто правило. Все кто его реализует обязаны уметь рисовать себя
    interface Drawable {
        void draw();
    }

    static class Circle implements Drawable {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public void draw() {
            IO.println("Рисуем круг с радиусом " + radius);
        }
    }

    static class Rectangle implements Drawable {
        private double width;
        private double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public void draw() {
            IO.println("Рисуем прямоугольник размером " + width + " на " + height);
        }
    }

    public static void main(String[] args) {
        Drawable circle = new Circle(5.0);
        Drawable rectangle = new Rectangle(10.0, 4.0);

        circle.draw();
        rectangle.draw();
    }
}