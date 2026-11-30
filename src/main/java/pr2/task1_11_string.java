package pr2;

public class task1_11_string {
    public static void main(String[] args) {
        String original = "Java";
        original.toUpperCase();     // результат никуда не сохранили!
        original.replace('a', 'o');
        System.out.println("Исходная строка: " + original);  // Java
        String modified = original.toUpperCase();
        System.out.println("Новая строка: " + modified);     // JAVA
    }
}
//Демонстрация иммутабельности String
//Иммутабельность (неизменяемость) — это
// свойство данных или объектов, при котором
// их состояние нельзя изменить после создания