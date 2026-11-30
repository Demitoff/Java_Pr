package pr2;

public class task1_9_replace {
    public static void main(String[] args) {
        String s = "banana";
        System.out.println(s.replace('a', 'o'));         // bonono
        System.out.println(s.replace("na", "NA"));       // baNANA
        System.out.println("a-b-c".replace('-', ' '));   // a b c
    }
}
//Заменяет все вхождения одного символа или подстроки
// на другой символ/подстроку.
// Возвращает новую строку — исходная не меняется
// (иммутабельность)