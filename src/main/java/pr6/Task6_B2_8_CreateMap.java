package pr6;

import java.util.LinkedHashMap;
import java.util.Map;

/*
 * Блок 2, Задание 8.
 * <K, V> Map<K, V> createMap(K[] keys, V[] values).
 * Тест: массивы строк и чисел.
 *
 * Два независимых параметра метода. LinkedHashMap — чтобы сохранить порядок.
 */
public class Task6_B2_8_CreateMap {

    public static <K, V> Map<K, V> createMap(K[] keys, V[] values) {
        if (keys == null || values == null)
            throw new IllegalArgumentException("Массивы не должны быть null");
        if (keys.length != values.length)
            throw new IllegalArgumentException("Длины массивов не совпадают: "
                    + keys.length + " vs " + values.length);

        Map<K, V> map = new LinkedHashMap<>();
        for (int i = 0; i < keys.length; i++) map.put(keys[i], values[i]);
        return map;
    }

    public static void main(String[] args) {
        String[] keys = {"anna", "boris", "vera"};
        Integer[] ages = {20, 25, 22};
        Map<String, Integer> agesByName = createMap(keys, ages);
        IO.println("Возрасты: " + agesByName);

        Integer[] ids = {1, 2, 3};
        String[] names = {"Ноутбук", "Мышь", "Клавиатура"};
        Map<Integer, String> namesById = createMap(ids, names);
        IO.println("Товары: " + namesById);

        // createMap(new String[]{"a"}, new Integer[]{1, 2}); // IllegalArgumentException
        // createMap(new String[]{"a"}, new int[]{1});        // ОШИБКА: int[] не Integer[]
    }
}

/*
Строит Map из двух массивов: ключи и значения.

Что важно понять

Два параметра метода: K и V. Выводятся из массивов.
Проверяем длины: если разные — IllegalArgumentException, чтобы не «обрезать» молча.
LinkedHashMap сохраняет порядок вставки (удобно для демонстрации).
Аналогия

Два списка: «номера» и «имена». Сшиваем в таблицу: номер → имя.

Возможный вопрос на защите

— Почему int[] не подходит?
Дженерики не работают с примитивами. Нужен Integer[].
— Что если ключи повторяются?
Позже вставленный перезапишет предыдущий. Это стандартное поведение Map
 */