package pr6;

import java.util.HashMap;
import java.util.Map;

/*
 * Блок 1, Задание 9.
 * Cache<K, V>: put / get / remove + размер.
 * Тест: ключи String, значения User.
 *
 * Два независимых параметра: K — ключ, V — значение.
 */
public class Task6_B1_9_Cache {
    /*
        K — тип ключа, V — тип значения. Независимы.
            Внутри HashMap<K, V> — стандартная реализация.
            get(отсутствующий_ключ) возвращает null — это нормально для Map.
            Если нужна строгая проверка — используйте contains(key) заранее.
        Аналогия
                 Шкафчики в раздевалке:
                 на каждом номерок (K), внутри одежда (V)
                 По номерку находите вещи.
                 Нет такого номерка — вернули «пусто» (null)
     */
    static class User {
        private final String name;
        private final int age;

        public User(String name, int age) { this.name = name; this.age = age; }

        @Override
        public String toString() { return "User{" + name + ", " + age + "}"; }
    }

    static class Cache<K, V> {
        private final Map<K, V> storage = new HashMap<>();

        public void put(K key, V value) { storage.put(key, value); }

        public V get(K key) { return storage.get(key); }

        public V remove(K key) { return storage.remove(key); }

        public int size() { return storage.size(); }

        public boolean contains(K key) { return storage.containsKey(key); }
    }

    public static void main(String[] args) {
        Cache<String, User> cache = new Cache<>();

        cache.put("anna", new User("Анна", 20));
        cache.put("boris", new User("Борис", 25));

        IO.println("size: " + cache.size());
        IO.println("anna: " + cache.get("anna"));
        IO.println("boris: " + cache.get("boris"));
        IO.println("unknown: " + cache.get("unknown"));

        User removed = cache.remove("anna");
        IO.println("remove(anna): " + removed);
        IO.println("contains(anna): " + cache.contains("anna"));
        IO.println("size: " + cache.size());

        // cache.put(42, new User("...", 1));  // ОШИБКА: ключ должен быть String
        // User u = cache.get(1);              // ОШИБКА: ключ должен быть String
    }
}