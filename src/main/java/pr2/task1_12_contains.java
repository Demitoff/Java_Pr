package pr2;

public class task1_12_contains {
    public static boolean containsIgnoreCase(String s, String sub) {
        return s.toLowerCase().contains(sub.toLowerCase());
    }
    public static void main(String[] args) {
        String s = "Hello World";
        System.out.println(s.contains("World"));              // true
        System.out.println(s.contains("world"));              // false
        System.out.println(containsIgnoreCase(s, "world"));   // true
    }
}
//.contains(...) проверяет, входит ли одна
// строка в другую. Благодаря предварительному
// приведению к одному регистру, поиск
// становится нечувствительным к регистру
// (case-insensitive)