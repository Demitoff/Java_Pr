package pr6;

import java.util.Arrays;
import java.util.List;

/*
 * Блок 2, Задание 5.
 * <T extends Number> double average(List<T>).
 * Тест: List<Integer> и List<Double>.
 *
 * Ограничение Number разрешает вызывать doubleValue().
 */
public class Task6_B2_5_Average {

    public static <T extends Number> double average(List<T> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        double sum = 0.0;
        for (T n : numbers) sum += n.doubleValue();  // разрешено благодаря bound
        return sum / numbers.size();
    }

    public static void main(String[] args) {
        List<Integer> ints = Arrays.asList(120, 85, 210);
        List<Double> doubles = Arrays.asList(62.5, 58.3, 60.1);
        List<Long> longs = Arrays.asList(1000L, 2000L, 3000L);

        IO.println("average ints = " + average(ints));
        IO.println("average doubles = " + average(doubles));
        IO.println("average longs = " + average(longs));

        // average(Arrays.asList("a", "b")); // ОШИБКА: String не extends Number
    }
}

/*
Среднее арифметическое списка чисел любого числового типа.

Что важно понять

extends Number разрешает вызывать doubleValue() — метод есть у всех чисел.
Запрещает String, Boolean и всё, что не число.
Возвращаем double, а не T: среднее Integer-ов может быть дробным.
Аналогия

Калькулятор: «посчитай среднее». На вход — только числа. Строку «привет» калькулятор не примет
 */