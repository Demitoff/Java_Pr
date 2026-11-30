package L5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
Задание 5. Реализуйте интерфейс Comparable для класса Book.
Класс должен содержать поля title и year.
Сортируйте книги по году издания. Напишите тестовый код,
демонстрирующий сортировку списка книг.
 */

public class task5 {
    // Класс книга реализует встроенный интерфейс Comparable
    // Это значит что книги можно сравнивать между собой
    static class Book implements Comparable<Book> {
        private String title;
        private int year;

        public Book(String title, int year) {
            this.title = title;
            this.year = year;
        }

        @Override
        public int compareTo(Book other) {
            // Сравниваем книги по году издания
            // Если наша книга вышла раньше возвращаем минус
            // Если позже возвращаем плюс
            return Integer.compare(this.year, other.year);
        }

        @Override
        public String toString() {
            return title + " (" + year + ")";
        }
    }

    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Война и мир", 1869));
        books.add(new Book("Преступление и наказание", 1866));
        books.add(new Book("Мастер и Маргарита", 1967));
        books.add(new Book("Евгений Онегин", 1833));

        IO.println("До сортировки " + books);

        // Метод sort сам использует наш compareTo для сортировки
        Collections.sort(books);

        IO.println("После сортировки " + books);
    }
}