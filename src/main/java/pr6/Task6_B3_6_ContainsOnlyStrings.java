
package pr6;

import java.util.List;

/*
 * Блок 3, Задание 6.
 * containsOnlyStrings(List<?>): все ли элементы — String.
 * Тест: List<String> и List<Integer>.
 *
 * List<?> принимает любой список. Внутри — только Object,
 * поэтому проверяем instanceof.
 */
public class Task6_B3_6_ContainsOnlyStrings {

    public static boolean containsOnlyStrings(List<?> list) {
        if (list == null) return false;
        for (Object item : list) {
            if (!(item instanceof String)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        IO.println("List<String>:    " + containsOnlyStrings(List.of("a", "b", "c")));
        IO.println("List<Integer>:   " + containsOnlyStrings(List.of(1, 2, 3)));
        IO.println("List<Object>:    " + containsOnlyStrings(List.of("a", 1, "b")));
        IO.println("Пустой список:   " + containsOnlyStrings(List.of()));
    }
}

/*
List<?> принимает любой список. Внутри — только Object.
Проверка через instanceof String — работает и для null (вернёт false), и для подтипов.
Пустой список → true (вакуумная истина:
«все элементы — строки» для пустого множества истинно).
Аналогия

«Все ли в комнате — студенты?»
Если комната пуста — формально да, все
(ноль человек) студенты
 */