package pr2;

//вместо trim().isEmpty() можно писать s.isBlank()
public class task1_5_isEmpty_trim {
    public static boolean isBlankString(String s) {
        return s == null || s.trim().isEmpty();
    }
    public static void main(String[] args) {
        System.out.println(isBlankString(""));       // true
        System.out.println(isBlankString("   "));    // true
        System.out.println(isBlankString(" Java ")); // false
    }
}

//Проверяет, является ли строка пустой двумя способами:
// через isEmpty() (только "") и через trim().isEmpty()
// (учитывает строки из одних пробелов)