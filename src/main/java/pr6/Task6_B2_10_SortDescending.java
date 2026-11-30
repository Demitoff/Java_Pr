package pr6;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Блок 2, Задание 10.
 * <T extends Comparable<T>> List<T> sortDescending(List<T>).
 * Тест: числа и даты (LocalDate).
 *
 * ВАЖНО: сигнатура из задания с LocalDate НЕ компилируется!
 * LocalDate implements Comparable<ChronoLocalDate>, а не Comparable<LocalDate>.
 * Ниже — два метода:
 *  1) sortDescendingLiteral  — точно как в задании (<T extends Comparable<T>>),
 *     работает для Integer, String, но НЕ для LocalDate;
 *  2) sortDescending         — исправленный (<T extends Comparable<? super T>>),
 *     работает и для LocalDate.
 */
public class Task6_B2_10_SortDescending {

    // Точная сигнатура задания.
    public static <T extends Comparable<T>> List<T> sortDescendingLiteral(List<T> list) {
        List<T> copy = new ArrayList<>(list);
        // Ручная сортировка «пузырьком»: используем только T.compareTo(T).
        for (int i = 0; i < copy.size(); i++) {
            for (int j = i + 1; j < copy.size(); j++) {
                if (copy.get(i).compareTo(copy.get(j)) < 0) {
                    T tmp = copy.get(i);
                    copy.set(i, copy.get(j));
                    copy.set(j, tmp);
                }
            }
        }
        return copy;
    }

    // Исправленная сигнатура: ? super T допускает Comparable<ChronoLocalDate>.
    public static <T extends Comparable<? super T>> List<T> sortDescending(List<T> list) {
        List<T> copy = new ArrayList<>(list);
        for (int i = 0; i < copy.size(); i++) {
            for (int j = i + 1; j < copy.size(); j++) {
                if (copy.get(i).compareTo(copy.get(j)) < 0) {
                    T tmp = copy.get(i);
                    copy.set(i, copy.get(j));
                    copy.set(j, tmp);
                }
            }
        }
        return copy;
    }

    public static void main(String[] args) {
        IO.println("Числа (literal):  " + sortDescendingLiteral(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6)));
        IO.println("Строки (literal):  " + sortDescendingLiteral(Arrays.asList("banana", "apple", "cherry")));

        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, Month.MARCH, 8),
                LocalDate.of(2023, Month.JANUARY, 1),
                LocalDate.of(2025, Month.DECEMBER, 31)
        );
        IO.println("Даты (corrected):  " + sortDescending(dates));

        // sortDescendingLiteral(dates); // ОШИБКА КОМПИЛЯЦИИ: LocalDate не Comparable<LocalDate>
    }
}

/*
Тонкость с LocalDate: он реализует Comparable<ChronoLocalDate>, а не Comparable<LocalDate>. Поэтому <T extends Comparable<T>> для LocalDate не компилируется.
Исправление: <T extends Comparable<? super T>> — «T сравнивается с любым надтипом T». ChronoLocalDate — надтип LocalDate, поэтому подходит.
Это важный вопрос на защите — почему «в лоб» не работает.
Аналогия

Сортируем «по росту».
Обычный метод: «сравнивай себя с таким же, как ты».
Для LocalDate это не работает: он умеет сравнивать себя
с «более общим» типом (ChronoLocalDate), а не
строго с LocalDate. ? super T говорит:
«сравнивай с любым, кто является твоим родителем или тобой»
 */