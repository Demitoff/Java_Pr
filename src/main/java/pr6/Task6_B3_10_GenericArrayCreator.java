package pr6;

import java.lang.reflect.Array;
import java.util.Arrays;

/*
 * Блок 3, Задание 10.
 * GenericArrayCreator<T> с T[] createArray(int) через рефлексию.
 * Тест: String[] и Integer[]. Риски.
 *
 * Array.newInstance(Class<T>, size) — единственный способ создать
 * массив «настоящего» типа T в рантайме.
 */
public class Task6_B3_10_GenericArrayCreator {

    static class GenericArrayCreator<T> {
        private final Class<T> clazz;

        public GenericArrayCreator(Class<T> clazz) {
            if (clazz == null) throw new IllegalArgumentException("Class<T> не должен быть null");
            this.clazz = clazz;
        }

        @SuppressWarnings("unchecked")
        public T[] createArray(int size) {
            if (size < 0) throw new IllegalArgumentException("size < 0");
            return (T[]) Array.newInstance(clazz, size);
        }
    }

    public static void main(String[] args) {
        GenericArrayCreator<String> strings = new GenericArrayCreator<>(String.class);
        String[] strArr = strings.createArray(3);
        strArr[0] = "Анна"; strArr[1] = "Борис"; strArr[2] = "Вера";
        IO.println("String[]: " + Arrays.toString(strArr));

        GenericArrayCreator<Integer> ints = new GenericArrayCreator<>(Integer.class);
        Integer[] intArr = ints.createArray(3);
        for (int i = 0; i < intArr.length; i++) intArr[i] = (i + 1) * 10;
        IO.println("Integer[]: " + Arrays.toString(intArr));

        // Демонстрация: массив знает свой настоящий тип.
        Object[] asObject = strArr;         // массив ковариантен
        try {
            asObject[0] = 42;               // ArrayStoreException в рантайме
        } catch (ArrayStoreException ex) {
            IO.println("Поймано: " + ex.getClass().getSimpleName());
        }
        IO.println("strArr всё ещё: " + Arrays.toString(strArr));
    }
}

/*
Создаёт массив настоящего типа T через Array.newInstance(clazz, size).

Что важно понять

new T[size] не компилируется — из-за стирания типов JVM
не знает, какой массив создавать.
Array.newInstance(clazz, size) — рефлексия, создаёт
массив реального типа, потому что clazz несёт информацию.
Риски:

Нужен Class<T> везде.
(T[]) — unchecked-приведение, компилятор не проверяет.
Если clazz «не тот» — ArrayStoreException при записи.
ArrayStoreException vs ClassCastException: массив String[]
знает свой тип. Запись Integer в него → ArrayStoreException
(частный случай проверки типа массива), а не ClassCastException.
Аналогия

Заказать «массив именно строк» можно только если сказать фабрике:
«мне нужен массив строк» (String.class). Без этого фабрика не знает, что производить
 */