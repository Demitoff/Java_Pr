package pr6;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/*
 * Блок 3, Задание 2.
 * double sumNumbers(List<? extends Number>).
 * Тест: List<Integer>, List<Double>, List<BigDecimal>.
 *
 * ? extends Number — «любой подтип Number». Читать можно как Number,
 * вызывать doubleValue() разрешено.
 */
public class Task6_B3_2_SumNumbers {

    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0.0;
        for (Number n : numbers) sum += n.doubleValue();
        return sum;
    }

    public static void main(String[] args) {
        List<Integer> ints = Arrays.asList(1, 2, 3, 4);
        List<Double> doubles = Arrays.asList(1.5, 2.5, 3.0);
        List<BigDecimal> bigs = Arrays.asList(
                new BigDecimal("0.1"),
                new BigDecimal("0.2"),
                new BigDecimal("0.3")
        );

        IO.println("sum ints      = " + sumNumbers(ints));
        IO.println("sum doubles   = " + sumNumbers(doubles));
        IO.println("sum BigDecimal= " + sumNumbers(bigs));

        // numbers.add(1); // если бы numbers был параметром: ОШИБКА (write запрещён)
    }
}

/*
Суммирует любой список чисел: Integer, Double, BigDecimal.

Что важно понять

? extends Number = «любой подтип Number». List<Integer>, List<Double>, List<BigDecimal> — все подходят.
Читать можно как Number (и вызывать doubleValue()).
Писать нельзя — компилятор не знает, какой именно подтип внутри.
Аналогия

«Корзина с фруктами». Можно достать любой фрукт и посмотреть (Number), но нельзя доложить свой — вдруг там только яблоки, а вы кладёте грушу
 */