package pr2;

public class task1_3_last_first {
    public static String firstLast(String s) {
        if (s == null || s.isEmpty()) return "Строка пустая";
        return "Первый: " + s.charAt(0) + ", последний: " + s.charAt(s.length() - 1);
    }
    public static void main(String[] args) {
        System.out.println(firstLast("Java"));
        System.out.println(firstLast(""));
    }
}

//Метод принимает строку и возвращает её первый и последний символы
// через charAt(0) и charAt(length()-1). Отдельно обрабатывает случай
// пустой строки, чтобы избежать StringIndexOutOfBoundsException