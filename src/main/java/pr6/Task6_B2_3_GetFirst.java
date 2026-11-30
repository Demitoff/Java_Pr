package pr6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Что делает файл
Возвращает первый элемент списка или null, если пуст.

Что важно понять
Параметр типа у метода объявляется перед возвращаемым типом:
public static <T> T getFirst(...)
Такой T живёт только внутри метода. Он не связан с
параметрами класса
(если они есть)
Вызов getFirst(names) выводит
T = String из аргумента
Указывать явно не нужно
 */
public class Task6_B2_3_GetFirst {

    public static <T> T getFirst(List<T> list) {
        if (list == null || list.isEmpty()) return null;
        return list.get(0);
    }

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Анна", "Борис", "Вера");
        List<Integer> numbers = Arrays.asList(10, 20, 30);
        List<Double> empty = new ArrayList<>();

        String first = getFirst(names);
        Integer firstNumber = getFirst(numbers);
        Double firstEmpty = getFirst(empty);

        IO.println("first name: " + first);
        IO.println("first number: " + firstNumber);
        IO.println("first empty: " + firstEmpty);
        IO.println("null list: " + getFirst(null));
    }
}