package pr6;

import java.util.ArrayList;
import java.util.List;

/*
 * Блок 3, Задание 3.
 * addIntegers(List<? super Integer>): добавляет 1, 2, 3.
 * Тест: List<Integer>, List<Number>, List<Object>.
 *
 * ? super Integer — «любой надтип Integer». Писать Integer можно:
 * Integer влезает в любой надтип.
 */
public class Task6_B3_3_AddIntegers {

    public static void addIntegers(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
        // Integer x = list.get(0); // ОШИБКА: читается только как Object
    }

    public static void main(String[] args) {
        List<Integer> ints = new ArrayList<>();
        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();

        addIntegers(ints);
        addIntegers(numbers);
        addIntegers(objects);

        IO.println("ints:    " + ints);
        IO.println("numbers: " + numbers);
        IO.println("objects: " + objects);
    }
}

/*
? super Integer = «любой надтип Integer». Integer, Number, Object — все подходят.
Писать можно Integer — он гарантированно влезает в любой надтип.
Читать можно только как Object — компилятор не знает точный тип.
Аналогия

«Широкая коробка». Кладём маленькую вещь (Integer) — влезает в любую
широкую коробку (Number, Object). А достать — не знаем,
что там ещё лежит (Object)
 */