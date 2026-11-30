package L5;

/*
Задание 2. Определите интерфейс Movable с методом void move(int x, int y).
Создайте два класса — Car и Boat — которые реализуют этот интерфейс. В реализации метода move()
выведите на экран сообщение о перемещении объекта с указанием координат.
 */

public class task2 {

    interface Movable {
        void move(int x, int y);
    }

    static class Car implements Movable {
        @Override
        public void move(int x, int y) {
            IO.println("Машина едет в точку с координатами " + x + " " + y);
        }
    }

    static class Boat implements Movable {
        @Override
        public void move(int x, int y) {
            IO.println("Лодка плывет в точку с координатами " + x + " " + y);
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        Boat boat = new Boat();

        car.move(10, 20);
        boat.move(0, 50);
    }
}
