package pr6;

import java.util.LinkedList;

/*
Queue - очередь
 * Блок 1, Задание 6.
 * Queue<T> поверх LinkedList<T>: enqueue / dequeue / size.
 * Тест: очередь из Person.
 *
 * FIFO: первый вошёл — первый вышел. LinkedList.addLast / removeFirst.
 */
public class Task6_B1_6_Queue {
    /*
    FIFO = First In, First Out:
        первым пришёл — первым ушёл.
        Аналогия: очередь в магазине.
    Внутри LinkedList<T> — потому что удаление из начала у него быстрое (O(1)),
           а у ArrayList — медленное (O(n) со сдвигом всех элементов)
    */
    static class Person {
        private final String name;
        private final int age;

        public Person(String name, int age) { this.name = name; this.age = age; }

        @Override
        public String toString() { return name + " (" + age + ")"; }
    }

    static class Queue<T> {
        private final LinkedList<T> items = new LinkedList<>();

        public void enqueue(T item) { items.addLast(item); }

        public T dequeue() {
            if (items.isEmpty()) throw new IllegalStateException("Очередь пуста");
            return items.removeFirst();
        }

        public int size() { return items.size(); }

        @Override
        public String toString() { return "Queue" + items; }
    }

    public static void main(String[] args) {
        Queue<Person> q = new Queue<>();
        q.enqueue(new Person("Анна", 20));
        q.enqueue(new Person("Борис", 25));
        q.enqueue(new Person("Вера", 22));

        IO.println("Очередь: " + q);
        IO.println("size: " + q.size());
        IO.println("dequeue: " + q.dequeue());
        IO.println("dequeue: " + q.dequeue());
        IO.println("size: " + q.size());
        IO.println("dequeue: " + q.dequeue());

        // q.enqueue("строка"); // ОШИБКА КОМПИЛЯЦИИ: Queue<Person>
    }
}