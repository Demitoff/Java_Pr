package pr2;

public class task1_6_index {
    public static void main(String[] args) {
        String text = "Java — это Java, и ещё раз Java!";
        String sub = "Java";
        System.out.println("Первое вхождение: " + text.indexOf(sub));      // 0
        System.out.println("Последнее: "         + text.lastIndexOf(sub)); // 23
        System.out.println("Отсутствует: "       + text.indexOf("Python"));// -1
    }
}

//Ищет первое и последнее вхождение подстроки в строке
// Если подстрока не найдена — выводит -1
// Показывает разницу между поиском с начала и с конца строки