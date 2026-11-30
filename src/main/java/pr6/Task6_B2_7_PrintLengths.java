package pr6;

import java.util.Arrays;
import java.util.List;

/*
 * Блок 2, Задание 7.
 * <T extends CharSequence> void printLengths(List<T>).
 * Тест: List<String> и List<StringBuilder>.
 *
 * CharSequence — общий родитель String и StringBuilder,
 * у него есть метод length(). Ограничение разрешает его вызвать.
 */
public class Task6_B2_7_PrintLengths {

    public static <T extends CharSequence> void printLengths(List<T> list) {
        for (T item : list) {
            IO.println(item.length() + " : " + item);
        }
    }

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("Java", "Generics", "Wildcard");
        IO.println("=== String ===");
        printLengths(strings);

        List<StringBuilder> builders = Arrays.asList(
                new StringBuilder("Hello"),
                new StringBuilder("World"),
                new StringBuilder("!")
        );
        IO.println("=== StringBuilder ===");
        printLengths(builders);

        // printLengths(Arrays.asList(1, 2, 3)); // ОШИБКА: Integer не CharSequence
    }
}

/*
Печатает длину каждого элемента. Работает для String и StringBuilder.

Что важно понять

CharSequence — общий родитель String, StringBuilder, StringBuffer. У него есть метод length().
Ограничение разрешает length(), но запрещает List<Integer>.
Почему не List<CharSequence>? Потому что List<String> не является List<CharSequence>
(инвариантность — см. Часть 3).
А параметр T с ограничением принимает и List<String>, и List<StringBuilder>.
Аналогия

Принимаем «всё, что можно прочитать посимвольно». Книга (String) — можно.
Строка в блокноте (StringBuilder) — можно. Число — нельзя, его посимвольно не прочитаешь
 */