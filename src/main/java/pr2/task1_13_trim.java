package pr2;

public class task1_13_trim {
    public static void main(String[] args) {
        System.out.println("[" + "  Hello".trim()    + "]"); // [Hello]
        System.out.println("[" + "Hello  ".trim()    + "]"); // [Hello]
        System.out.println("[" + "  Hello  ".trim()  + "]"); // [Hello]
        System.out.println("[" + "  He llo  ".trim() + "]"); // [He llo]
    }
}
//Удаляет пробелы в начале, в конце и
// с обеих сторон строки
// Показывает, что trim() не трогает пробелы
// внутри строки, а только по краям