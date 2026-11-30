package pr6;

import java.util.List;
import java.util.function.Consumer;

/*
 * Блок 3, Задание 7.
 * processNumbers(List<? extends Number>, Consumer<Number>).
 * Тест: вывод на экран и удвоение.
 *
 * ? extends Number — читаем как Number, передаём в Consumer<Number>.
 */
public class Task6_B3_7_ProcessNumbers {

    public static void processNumbers(List<? extends Number> list, Consumer<Number> processor) {
        for (Number n : list) {
            processor.accept(n);
        }
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(1, 2, 3, 4);
        List<Double> doubles = List.of(1.5, 2.5, 3.5);

        IO.println("=== Печать ===");
        processNumbers(ints, n -> IO.println("int: " + n));
        processNumbers(doubles, n -> IO.println("double: " + n));

        IO.println("=== Удвоение ===");
        Consumer<Number> doubleIt = n -> IO.println("×2 = " + (n.doubleValue() * 2));
        processNumbers(ints, doubleIt);
        processNumbers(doubles, doubleIt);
    }
}

/*
Применяет функцию к каждому числу: печать, удвоение.

Что важно понять

? extends Number — читаем как Number, передаём в Consumer<Number>.
Consumer<Number> принимает Number — подходит и для Integer, и для Double (через doubleValue()).
Если хочется большей гибкости — Consumer<? super Number> (PECS): тогда можно передать Consumer<Object>.
Аналогия

Конвейер: на входе — числа (? extends Number), на выходе — что делает станок (Consumer).
Станок «напечатай» или «удвой» — на выбор
 */