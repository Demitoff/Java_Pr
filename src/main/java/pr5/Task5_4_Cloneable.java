package pr5;

/*
Интерфейс Cloneable не содержит никаких методов.
Он работает как флаг. Когда класс его реализует,
это разрешает Java использовать метод super.clone()
из класса Object. Без этого интерфейса вызов
клонирования выдаст ошибку.
В методе cloneUser перехватывает возможное исключение
и возвращаем копию.
В методе main видно, что изменение имени у копии никак
не затронуло оригинал. Это защищает исходные данные
 */

public class Task5_4_Cloneable {
    // Cloneable это маркерный интерфейс, в нем нет методов
    static class User implements Cloneable {
        private String name;
        private int age;

        public User(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public User cloneUser() {
            try {
                // Метод super.clone() создает поверхностную копию
                return (User) super.clone();
            } catch (CloneNotSupportedException e) {
                IO.println("Клонирование не поддерживается");
                return null;
            }
        }

        /*
        Когда вы переопределяете метод clone() в своем классе,
        соглашение Java рекомендует вызывать super.clone(),
        чтобы по цепочке вверх дойти до Object.clone() и
        выделить память под новый объект нужного типа.
         */

        public void setName(String name) { this.name = name; }

        @Override
        public String toString() { return name + ", " + age; }
    }

    public static void main(String[] args) {
        User original = new User("Иван", 25);
        User copy = original.cloneUser();

        copy.setName("Петр"); // Меняем имя только у копии

        IO.println("Оригинал " + original);
        IO.println("Копия " + copy);
    }
}
