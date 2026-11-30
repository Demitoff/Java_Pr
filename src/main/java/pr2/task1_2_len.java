package pr2;

public class task1_2_len {
    public static void main(String[] args) {
        String[] tests = {"Hello", "", "   ", "Привет, мир!"};
        for (String s : tests) {
            System.out.printf("'%s' → length = %d%n", s, s.length());
        }
    }
}

//Выводит длину строк для разных случаев:
// обычная строка, пустая строка "",
// строка из пробелов " " и строка с кириллицей.
// Показывает, что пробелы тоже считаются символами,
// а Unicode-символы учитываются корректно