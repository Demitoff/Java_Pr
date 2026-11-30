package pr2;

public class task1_8_sub {
    public static void main(String[] args) {
        String s = "Programming";
        System.out.println(s.substring(3));     // gramming (с 3-го до конца)
        System.out.println(s.substring(3, 7));  // gram    (с 3-го по 6-й включительно)
    }
}
//Извлекает подстроку двумя способами:
// substring(begin) — от указанного индекса до конца,
// и substring(begin, end) — от begin включительно
// до end не включая. Показывает,
// что второй индекс — эксклюзивный