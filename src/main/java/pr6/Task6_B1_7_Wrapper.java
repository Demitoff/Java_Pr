package pr6;

import java.util.function.Function;

/*
 * Блок 1, Задание 7.
 * Wrapper<T> с методом map(Function<T,R>), возвращающим Wrapper<R>.
 * Тест: Wrapper<String> → Wrapper<Integer> по длине строки.
 *
 * Метод сам обобщённый: <R> — новый параметр, не связанный с T класса.
 */

//Обертка

/*
<R> объявлен у метода, а не у класса.
    Почему: результат преобразования может быть любого
    типа — класс не должен фиксировать R заранее.
Function<T, R> — стандартный интерфейс JDK:
    «принимает T, возвращает R».
    Пример: String::length — принимает String,
    возвращает Integer.
map можно цеплять: text.map(String::length).map(n -> n + " символов").
Каждый шаг возвращает новый Wrapper с новым типом
 */

public class Task6_B1_7_Wrapper {

    static class Wrapper<T> {
        private final T value;

        public Wrapper(T value) { this.value = value; }

        public T get() { return value; }

        // <R> объявлен у метода; T берётся из класса.
        public <R> Wrapper<R> map(Function<T, R> function) {
            return new Wrapper<>(function.apply(value));
        }

        @Override
        public String toString() { return "Wrapper{" + value + "}"; }
    }

    public static void main(String[] args) {
        Wrapper<String> text = new Wrapper<>("Привет");

        Wrapper<Integer> length = text.map(String::length);
        IO.println("Длина: " + length);

        Wrapper<String> upper = text.map(String::toUpperCase);
        IO.println("Верхний регистр: " + upper);

        // Цепочка: "Привет" → длина 6 → "6 символов"
        Wrapper<String> chain = text
                .map(String::length)
                .map(n -> n + " символов");
        IO.println("Цепочка: " + chain);
    }
}