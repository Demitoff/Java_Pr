package pr6;

/*
 * Блок 1, Задание 4.
 * Pair<K, V>: геттеры + swap(), возвращающий новый Pair<V, K>.
 * Тест: Pair<String, Integer>.
 *
 * swap меняет местами типы: было Pair<K,V> — стало Pair<V,K>.
 */
public class Task6_B1_4_Pair {

    /*Пара «ключ–значение».
     swap() возвращает новую пару
     с переставленными местами типами
     */
    static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) { this.key = key; this.value = value; }

        public K getKey() { return key; }
        public V getValue() { return value; }

        // Возвращает новый объект: типы переставлены местами.
        public Pair<V, K> swap() { return new Pair<>(value, key); }

        @Override
        public String toString() { return "(" + key + ", " + value + ")"; }
    }

    /*
    Создаём новый объект, а не меняем текущий.
    Почему: поля final — менять нельзя.
    Плюс исходная пара сохраняется
     */

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Анна", 25);
        IO.println("Исходная: " + p);

        Pair<Integer, String> swapped = p.swap();
        IO.println("После swap: " + swapped);

        // swapped.getKey() теперь Integer, а не String:
        Integer age = swapped.getKey();
        String name = swapped.getValue();
        IO.println("age=" + age + ", name=" + name);
    }
}