package pr6;

import java.util.ArrayList;
import java.util.List;

/*
 * Блок 1, Задание 3.
 * Stack<T> поверх ArrayList<T>: push / pop / isEmpty.
 * Тест: String и Integer.
 *
 * ArrayList<T> внутри — это уже готовый обобщённый контейнер,
 * поэтому массив создавать не нужно (нет проблемы new T[]).
 */
public class Task6_B1_3_Stack {
/*
Стек: кладём сверху (push), достаём сверху (pop),
проверяем пустоту (isEmpty).

LIFO = Last In, First Out:
    последним положили — первым достали.
    Аналогия: стопка тарелок.
Внутри используется ArrayList<T>
— это уже готовая обобщённая коллекция из JDK.
Нам не нужно вручную писать массив.
pop() на пустом стеке бросает исключение
IllegalStateException, а не возвращает null

Почему: null можно случайно использовать,
а исключение сразу сигнализирует об ошибке
 */

    static class Stack<T> {
        private final List<T> items = new ArrayList<>();

        public void push(T item) { items.add(item); }

        public T pop() {
            if (isEmpty()) throw new IllegalStateException("Стек пуст");
            return items.remove(items.size() - 1);
        }

        public boolean isEmpty() { return items.isEmpty(); }

        @Override
        public String toString() { return "Stack" + items; }
    }

    public static void main(String[] args) {
        Stack<String> s = new Stack<>();
        s.push("Анна");
        s.push("Борис");
        s.push("Вера");
        IO.println("Стек: " + s);
        IO.println("pop: " + s.pop());
        IO.println("pop: " + s.pop());
        IO.println("isEmpty: " + s.isEmpty());
        IO.println("pop: " + s.pop());
        IO.println("isEmpty: " + s.isEmpty());

        Stack<Integer> nums = new Stack<>();
        nums.push(1); nums.push(2); nums.push(3);
        IO.println("Числа: " + nums.pop() + ", " + nums.pop() + ", " + nums.pop());

        // s.push(42); // ОШИБКА КОМПИЛЯЦИИ: Stack<String> хранит только String
    }
}