package pr5;

/*
Это еще один пример маркерного интерфейса Cacheable.
В классе CacheManager есть метод, который проверяет,
можно ли объект кэшировать. Если класс реализует этот
интерфейс, менеджер разрешает добавление. Если нет,
выводит отказ. Это позволяет гибко управлять тем,
какие объекты вообще можно класть в хранилище
 */

public class Task5_10_Cacheable {
    interface Cacheable {}

    static class Product implements Cacheable {
        String name;
        public Product(String name) { this.name = name; }
    }

    static class User {
        String name;
        public User(String name) { this.name = name; }
    }

    static class CacheManager {
        public void add(Object obj) {
            if (obj instanceof Cacheable) {
                IO.println("Объект " + obj.getClass().getSimpleName() + " добавлен в кэш");
            } else {
                IO.println("Объект " + obj.getClass().getSimpleName() + " нельзя кэшировать");
            }
        }
    }

    public static void main(String[] args) {
        CacheManager manager = new CacheManager();
        manager.add(new Product("Ноутбук"));
        manager.add(new User("Иван"));
    }
}
