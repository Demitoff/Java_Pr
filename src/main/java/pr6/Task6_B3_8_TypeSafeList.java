package pr6;

import java.util.ArrayList;
import java.util.List;

/*
 * Блок 3, Задание 8.
 * TypeSafeList<T> с внутренним List<Object> и Class<T>.
 * add(T) с проверкой типа через Class; get(int) с приведением.
 *
 * Идея: мы «знаем» T только по объекту Class<T>, который передали.
 * Это обход стирания типов — единственный способ проверить тип в рантайме.
 */
public class Task6_B3_8_TypeSafeList {

    static class TypeSafeList<T> {
        private final List<Object> data = new ArrayList<>();
        private final Class<T> clazz;

        public TypeSafeList(Class<T> clazz) {
            if (clazz == null) throw new IllegalArgumentException("Class<T> не должен быть null");
            this.clazz = clazz;
        }

        public void add(T item) {
            if (item == null) throw new IllegalArgumentException("null не поддерживается");
            if (!clazz.isInstance(item)) {
                throw new IllegalArgumentException(
                        "Ожидался " + clazz.getSimpleName() + ", получен " + item.getClass().getSimpleName());
            }
            data.add(item);
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {
            if (index < 0 || index >= data.size()) {
                throw new IndexOutOfBoundsException("index=" + index);
            }
            return (T) data.get(index);
        }

        public int size() { return data.size(); }
    }

    public static void main(String[] args) {
        TypeSafeList<String> strings = new TypeSafeList<>(String.class);
        strings.add("Анна");
        strings.add("Борис");
        IO.println("size: " + strings.size());
        IO.println("get(0): " + strings.get(0));
        IO.println("get(1): " + strings.get(1));

        TypeSafeList<Integer> ints = new TypeSafeList<>(Integer.class);
        ints.add(42);
        ints.add(7);
        IO.println("ints: " + ints.get(0) + ", " + ints.get(1));

        // Через «сырой» тип можно обойти компилятор:
        @SuppressWarnings({"unchecked", "rawtypes"})
        TypeSafeList raw = strings;
        try {
            raw.add(123); // теперь ловит рантайм-проверка
        } catch (IllegalArgumentException ex) {
            IO.println("Поймано: " + ex.getMessage());
        }

        // strings.add(123); // ОШИБКА КОМПИЛЯЦИИ — обычный путь
    }
}

/*
Список с проверкой типа в рантайме через Class<T>. add(T) проверяет clazz.isInstance(item).

Что важно понять

После стирания типов в рантайме T неизвестен. Единственный способ «знать T» — передать Class<T> в конструктор.
clazz.isInstance(item) — проверка «является ли item экземпляром clazz (или подтипа)».
Обычный код защищён компилятором. Но через raw-тип (TypeSafeList raw = strings; raw.add(123))
можно обойти — вот тут и ловит isInstance

 Охранник на входе: «пропускаю только по пропуску».
 Пропуск — Class<T>. Без пропуска (обычный код) компилятор
 и так не пустит. Но если кто-то пробрался через чёрный
 ход (raw-тип) — охранник поймает
 */