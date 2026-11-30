package pr2;

public class task1_7_with {
    public static boolean startsAndEnds(String s, String prefix, String suffix) {
        return s.startsWith(prefix) && s.endsWith(suffix);
    }
    public static void main(String[] args) {
        System.out.println(startsAndEnds("report_2026.pdf", "report", ".pdf")); // true
        System.out.println(startsAndEnds("report_2026.pdf", "doc",    ".pdf")); // false
    }
}

//Проверяет, начинается ли строка с заданного префикса и
// заканчивается ли заданным суффиксом.
// Удобно для проверки имён файлов, расширений, URL