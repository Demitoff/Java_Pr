package pr6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/*
 * Блок 2, Задание 6.
 * <T, U> List<U> mapList(List<T>, Function<T, U>).
 * Тест: список строк → список их длин.
 *
 * Два параметра метода: T (вход) и U (выход). С классом не связаны.
 */
public class Task6_B2_6_MapList {

    public static <T, U> List<U> mapList(List<T> source, Function<T, U> mapper) {
        List<U> result = new ArrayList<>(source.size());
        for (T item : source) result.add(mapper.apply(item));
        return result;
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java", "Generics", "List", "Map");

        List<Integer> lengths = mapList(words, String::length);
        IO.println("Длины: " + lengths);

        List<String> upper = mapList(words, String::toUpperCase);
        IO.println("Верхний регистр: " + upper);

        List<String> decorated = mapList(lengths, n -> "[" + n + "]");
        IO.println("Украшено: " + decorated);
    }
}

/*
Преобразует список одного типа в список другого: List<String> → List<Integer> (длины).

Что важно понять

Два параметра у метода: T (вход) и U (выход). Оба объявлены в <T, U>.
Function<T, U> — «функция из T в U». Пример: String::length → T=String, U=Integer.
Возвращаем новый список, исходный не трогаем.
Аналогия

Заводской конвейер: на входе — детали типа T, на выходе — детали типа U. Один станок — один тип преобразования
 */