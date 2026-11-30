package pr5;

/*
Мы создали интерфейс Flyable с методом fly.
Птица и самолет реализуют этот метод каждый по-своему.
В методе main мы создаем массив типа Flyable и кладем
туда разные объекты. Цикл for вызывает метод fly.
Программа не задумывается о том, что перед ней, птица или самолет.
Она просто знает, что объект умеет летать.
Это наглядный пример полиморфизма через интерфейс
 */

public class Task5_1_Flyable {
    interface Flyable {
        void fly();
    }

    static class Bird implements Flyable {
        // implementsИнтерфейс задает список методов без их реализации
        // (что нужно сделать), а класс с помощью implements пишет
        // код этих методов (как это сделать)

        private int wingspan;

        public Bird(int wingspan) {
            this.wingspan = wingspan;
        }

        @Override
        public void fly() {
            IO.println("Птица машет крыльями размах " + wingspan + " см");
        }
    }

    static class Airplane implements Flyable {
        private String model;

        public Airplane(String model) {
            this.model = model;
        }

        @Override
        public void fly() {
            IO.println("Самолет " + model + " набирает высоту");
        }
    }

    public static void main(String[] args) {
        Flyable[] flyingObjects = {
                new Bird(120),
                new Airplane("Боинг 737")
        };

        for (Flyable obj : flyingObjects) {
            obj.fly();
        }
    }
}