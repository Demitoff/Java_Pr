package pr6;

/*
 * Блок 1, Задание 1.
 * Box<T>: приватное поле content типа T, конструктор, геттер, сеттер.
 * Тест: String и Double.
 *
 * <T> — параметр типа. Конкретный тип подставляется при создании объекта.
 */


/*
public Box() { }  // пустая коробка, content = null
public Box(T content) { this.content = content; }  // коробка сразу с содержимым
    Пустой конструктор ничего не делает:
        поле content остаётся null
        (значение по умолчанию для ссылочных типов).
        Заполнить коробку можно позже:

Box<String> box = new Box<>();   // пустая
box.setContent("Привет");        // положили позже

Конструктор с параметром сразу кладёт значение:
    Box<String> box = new Box<>("Привет");   // сразу с содержимым
 */

public class Task6_B1_1_Box {

    static class Box<T> {
        private T content; //поле типа T-Type "что-то"

        public Box() { }
            //пустая коробка content = null
        public Box(T content) { this.content = content; }
            //коробка сразу с содержимым
        public T getContent() { return content; } //вернуть "что-то"
        public void setContent(T content) { this.content = content; }
        //положить "что-то"
        @Override
        public String toString() { return "Box{" + content + "}"; }
    }

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>("Привет");
        // положиди позже в пустую коробку
        // <> - diamond operator
            /* это синтаксическая конструкция в Java
            (появилась в версии Java 7), которая позволяет
            не дублировать параметры типа при создании
            обобщенного (generic) объекта
            */
        Box<Double> doubleBox = new Box<>(3.14);

        IO.println("Строка: " + stringBox.getContent());
        IO.println("Double: " + doubleBox.getContent());

        stringBox.setContent("Java");
        doubleBox.setContent(2.71);

        IO.println("После setContent: " + stringBox);
        IO.println("После setContent: " + doubleBox);

        // stringBox.setContent(42);          // ОШИБКА КОМПИЛЯЦИИ: Box<String> ≠ Integer
        // Box<int> p = new Box<>(1);         // ОШИБКА: параметр типа — только ссылочный
    }
}