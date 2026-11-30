package pr6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 Что делает файл

    Обобщённый интерфейс хранилища: save, findById, findAll.
    Реализация для Product с ID Long.
    Что важно понять

Интерфейс с двумя параметрами: T — тип сущности, ID — тип идентификатора.
Реализующий класс фиксирует оба типа: class ProductRepository implements Repository<Product, Long>.
Один и тот же интерфейс можно реализовать для User/String, Order/Long — код переиспользуется.
Аналогия

Библиотечная картотека:
«найди книгу по номеру».
Интерфейс — «умею сохранять и искать»,
реализация — «конкретно книги по числовым номерам»
 */
public class Task6_B2_1_Repository {

    static class Product {
        private final Long id;
        private final String name;

        public Product(Long id, String name) { this.id = id; this.name = name; }

        public Long getId() { return id; }

        @Override
        public String toString() { return "Product{" + id + ", " + name + "}"; }
    }

    interface Repository<T, ID> {
        void save(T entity);
        T findById(ID id);
        List<T> findAll();
    }

    static class ProductRepository implements Repository<Product, Long> {
        private final Map<Long, Product> storage = new HashMap<>();

        @Override
        public void save(Product entity) { storage.put(entity.getId(), entity); }

        @Override
        public Product findById(Long id) { return storage.get(id); }

        @Override
        public List<Product> findAll() { return new ArrayList<>(storage.values()); }
    }

    public static void main(String[] args) {
        Repository<Product, Long> repo = new ProductRepository();

        repo.save(new Product(1L, "Ноутбук"));
        repo.save(new Product(2L, "Мышь"));
        repo.save(new Product(3L, "Клавиатура"));

        IO.println("findById(2): " + repo.findById(2L));
        IO.println("findById(99): " + repo.findById(99L));
        IO.println("findAll: " + repo.findAll());

        // repo.save(new Product(1L, "...")); // ок — перезапишет по id
        // repo.findById("1");                // ОШИБКА: ID = Long
    }
}