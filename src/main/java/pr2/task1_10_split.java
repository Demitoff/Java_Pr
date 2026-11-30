package pr2;

import java.util.Arrays;

public class task1_10_split {
    public static void main(String[] args) {
        String s = "яблоко банан вишня арбуз груша";
        String[] words = s.split("\\s+");           // регулярка: 1+ пробелов
        Arrays.sort(words);
        String result = String.join(", ", words);   // собрали обратно
        System.out.println(result);
    }
}

//Разбивает строку на слова по пробелам (регулярка \s+)
// сортирует массив через Arrays.sort()
// затем собирает обратно в строку
// через String.join(", ", ...)
// Демонстрирует комбинацию работы с массивами и строками