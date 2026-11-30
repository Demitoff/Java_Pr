package pr6;

/*
 * Блок 2, Задание 4.
 * <T extends Comparable<T>> T max(T a, T b).
 * Тест: числа и строки.
 *
 * Ограничение extends Comparable<T> разрешает вызвать a.compareTo(b).
 * Без ограничения у T был бы только набор методов Object.
 */
public class Task6_B2_4_Max {

    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static void main(String[] args) {
        IO.println("max(10, 25) = " + max(10, 25));
        IO.println("max(3.14, 2.71) = " + max(3.14, 2.71));
        IO.println("max(\"apple\", \"banana\") = " + max("apple", "banana"));
        IO.println("max(\"Яблоко\", \"Арбуз\") = " + max("Яблоко", "Арбуз"));

        // max(10, "двадцать"); // ОШИБКА КОМПИЛЯЦИИ: типы T должны совпадать
    }
}

/*
Что важно понять

extends Comparable<T> — это ограничение (bound).
Оно говорит компилятору:
«T — это что-то, что умеет сравниваться с другим T».

Без ограничения у T был бы только набор методов Object (никакого compareTo).
Ограничение разрешает вызывать compareTo.
Ограничение запрещает чужие типы: max(10, "x") не скомпилируется — T должен быть один.

Аналогия
Конкурс «кто больше»: допускаются только те,
кто умеет сравниваться (числа, строки).
Кирпич не умеет — его не пустят.
Возможный вопрос на защите
— Почему Comparable<T>, а не просто Comparable?
Comparable без параметра (raw) принимает
Object — тогда max(10, "x") скомпилировался бы,
а упал в рантайме. Comparable<T> требует,
чтобы оба аргумента были одного типа.
 */