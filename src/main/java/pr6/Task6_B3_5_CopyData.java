package pr6;

import java.util.ArrayList;
import java.util.List;

/*
 * Блок 3, Задание 5.
 * <T> copyData(List<? extends T> source, List<? super T> destination).
 * Тест: List<String> → List<Object>; List<Integer> → List<Number>.
 *
 * Классический PECS: source — Producer (extends), destination — Consumer (super).
 */
public class Task6_B3_5_CopyData {

    public static <T> void copyData(List<? extends T> source, List<? super T> destination) {
        for (T item : source) {
            destination.add(item);   // item имеет тип T, влезает в ? super T
        }
    }

    public static void main(String[] args) {
        List<String> strings = List.of("Анна", "Борис", "Вера");
        List<Object> objects = new ArrayList<>();
        copyData(strings, objects);
        IO.println("String → Object: " + objects);

        List<Integer> ints = List.of(1, 2, 3);
        List<Number> numbers = new ArrayList<>();
        copyData(ints, numbers);
        IO.println("Integer → Number: " + numbers);

        // Копирование между одинаковыми типами тоже работает:
        List<String> copy = new ArrayList<>();
        copyData(strings, copy);
        IO.println("String → String: " + copy);

        // List<Integer> → List<String> не скомпилируется: типы несовместимы.
    }
}

/*
Копирует элементы из одного списка в другой. Классический PECS.

Что важно понять

source — ? extends T (Producer, читаем): из него читаем T.
destination — ? super T (Consumer, пишем): в него пишем T.
PECS = Producer Extends, Consumer Super. Мнемоника:

Если структура отдаёт данные (producer) → extends.
Если принимает данные (consumer) → super.
Аналогия

Переливаем воду из бутылки в бак. Бутылка — источник (producer, extends),
бак — приёмник (consumer, super). Из бутылки читаем, в бак пишем
 */