package pr2;

public class task1_14_stringPool {
    public static void main(String[] args) {
        String literal = "Java";                 // из пула
        String heap    = new String("Java");     // в куче

        System.out.println(literal == heap);              // false
        System.out.println(literal == heap.intern());     // true — вернули в пул
    }
}
//Сравнивает строку-литерал и строку,
// созданную через new String()
// Показывает, что intern() возвращает
// ссылку на объект из String Pool
// после чего == даёт true