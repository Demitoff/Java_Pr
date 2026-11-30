package pr2;

//Задание 1: Класс String и его особенности
public class task1_1 {
    public static void main(String[] args) {
        String s1 = "Hello";              // литерал → String Pool
        String s2 = "Hello";              // тот же объект из пула
        String s3 = new String("Hello");  // новый объект в Heap

        System.out.println("s1 == s2      : " + (s1 == s2));      // true  (один объект в пуле)
        System.out.println("s1 == s3      : " + (s1 == s3));      // false (разные объекты)
        System.out.println("s1.equals(s3) : " + s1.equals(s3));   // true  (одинаковое содержимое)
        System.out.println("s1 == s3.intern() : " + (s1 == s3.intern())); // true (вернули в пул)
    }
}

//Демонстрирует разницу между == (сравнение ссылок) и equals()
// (сравнение содержимого) на примере строк из String Pool и из кучи (Heap).
// Показывает, что new String() всегда создаёт новый объект, а intern()
// возвращает строку в пул.