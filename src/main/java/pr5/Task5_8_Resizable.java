package pr5;
/*
Интерфейс Resizable требует метод изменения
размера и метод получения текущего размера.
Для картинки размер это площадь, для окна это
ширина на высоту. В методе main мы кладем их
в один массив и увеличиваем в два раза.
Благодаря полиморфизму, метод resize сам понимает,
как именно нужно пересчитать размер для картинки и для окна
 */

public class Task5_8_Resizable {
    interface Resizable {
        void resize(double factor);
        double getSize(); // в задании опечатка, должно быть просто double
    }

    static class Image implements Resizable {
        private double area;

        public Image(double area) { this.area = area; }

        @Override
        public void resize(double factor) {
            area = area * factor * factor; // площадь зависит от квадрата коэффициента
        }

        @Override
        public double getSize() { return area; }
    }

    static class Window implements Resizable {
        private double width;
        private double height;

        public Window(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public void resize(double factor) {
            width *= factor;
            height *= factor;
        }

        @Override
        public double getSize() { return width * height; }
    }

    public static void main(String[] args) {
        Resizable[] items = { new Image(100), new Window(10, 20) };

        for (Resizable item : items) {
            item.resize(2); // увеличиваем в 2 раза
            IO.println("Новый размер " + item.getSize());
        }
    }
}
