package pr6;

import java.util.Arrays;
import java.util.List;

/*
 * Блок 3, Задание 1.
 * printAll(List<?>): печать всех элементов.
 * Тест: List<String>, List<Integer>, List<Object>.
 *
 * List<?> — «список неизвестного типа». Внутри элементы читаются как Object.
 */
public class Task6_B3_1_PrintAll {

    public static void printAll(List<?> list) {
        for (Object item : list) {
            IO.println(item);
        }
    }

    public static void main(String[] args) {
        IO.println("=== List<String> ===");
        printAll(Arrays.asList("Анна", "Борис", "Вера"));

        IO.println("=== List<Integer> ===");
        printAll(Arrays.asList(1, 2, 3));

        IO.println("=== List<Object> ===");
        printAll(Arrays.asList("текст", 42, 3.14, true));

        // Внутрь List<?> писать нельзя:
        // List<?> list = new ArrayList<String>();
        // list.add("x"); // ОШИБКА КОМПИЛЯЦИИ
    }
}

/*
Печатает любой список: List<String>, List<Integer>, List<Object>.

Что важно понять

List<?> — «список неизвестного типа». Принимает любой List<X>.
Читать можно как Object. Писать нельзя — компилятор не знает реального типа. Если бы разрешил add("x") в List<Integer> — сломали бы тип.
? фактически означает ? extends Object.
Аналогия

«Посылка с неизвестным содержимым». Можно открыть и посмотреть (Object), но нельзя доложить что-то своё — вдруг там уже другой тип
 */