package pr6;

/*
 * Блок 1, Задание 2.
 * Triple<A, B, C>: три значения разных типов + геттеры.
 * Тест: String, Integer, Boolean.
 *
 * A, B, C — независимые параметры типа. Компилятор проверяет позиции.
 */
public class Task6_B1_2_Triple {
// Хранит три значения, каждое своего типа.
// Классика для «вернуть несколько значений из метода»
    //Несколько параметров типа объявляются через запятую
    static class Triple<A, B, C> {
        private final A first;
        private final B second;
        private final C third;

        public Triple(A first, B second, C third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public A getFirst() { return first; }
        public B getSecond() { return second; }
        public C getThird() { return third; }

        @Override
        public String toString() { return "Triple{" + first + ", " + second + ", " + third + "}"; }
    }

    public static void main(String[] args) {
        Triple<String, Integer, Boolean> triple = new Triple<>("Анна", 25, true);

        IO.println(triple);
        IO.println("Первый: " + triple.getFirst());
        IO.println("Второй: " + triple.getSecond());
        IO.println("Третий: " + triple.getThird());

        String name = triple.getFirst();               // приведение не нужно
        IO.println("Имя без приведения: " + name);

        // Integer wrong = triple.getFirst();          // ОШИБКА КОМПИЛЯЦИИ
    }
}