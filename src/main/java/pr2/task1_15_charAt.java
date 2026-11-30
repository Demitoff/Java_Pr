package pr2;

public class task1_15_charAt {
    public static int countChar(String s, char target) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countChar("banana", 'a'));  // 3
        System.out.println(countChar("Hello",  'l'));  // 2
    }
}
//Сравнивает строку-литерал и строку
// созданную через new String()
// Показывает, что intern() возвращает
// ссылку на объект из String Pool
// после чего == даёт true