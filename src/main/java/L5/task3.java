package L5;

/*
Задание 3. Разработайте интерфейс Printable с методом void print().
Создайте класс Document, реализующий этот интерфейс.
Добавьте в класс поле String content и выведите его содержимое в методе print()
 */

public class task3 {

    interface Printable {
        void print();
    }

    static class Document implements Printable {
        private String content;

        public Document(String content) {
            this.content = content;
        }

        @Override
        public void print() {
            IO.println("Печатаем документ с текстом " + content);
        }
    }

    public static void main(String[] args) {
        Document doc = new Document("Это текст моего нового документа");
        doc.print();
    }
}