package pr2;

public class task2 {
    public static void main(String[] args) {

        // 2.1
        // Конкатенация 1000 чисел
        // через + и StringBuilder

        long t1 = System.nanoTime();
        // Засекаем время до цикла
        // для варианта со String

        String s = "";
        // Пустая строка-накопитель

        for (int i = 0; i < 1000; i++) {
            s += i;
            // На каждом шаге создаётся
            // новый объект String
        }
        long t2 = System.nanoTime();
        // Время после String-цикла

        long t3 = System.nanoTime();
        // Старт замера для
        // StringBuilder

        StringBuilder sb = new StringBuilder();
        // Изменяемый буфер символов.

        for (int i = 0; i < 1000; i++) {
            sb.append(i);
            // Дописываем число в конец
            // без создания новых строк
        }
        long t4 = System.nanoTime(); // Время после SB-цикла.
        System.out.printf("String +  : %,d ns%n", t2 - t1); // Печать времени для String
        System.out.printf("StringBuilder: %,d ns%n", t4 - t3); // Печать времени для SB

        // 2.2 insert() в начало, середину и конец

        StringBuilder sb2 = new StringBuilder("HelloWorld"); // Исходный изменяемый буфер
        sb2.insert(0, ">>> "); // Вставка в самое начало
        sb2.insert(sb2.length() / 2, " | "); // Вставка в середину строки
        sb2.insert(sb2.length(), " <<<"); // Вставка в самый конец
        System.out.println(sb2); // Печать результата вставок

        // 2.3 delete() в начале, середине и конце.

        StringBuilder sb3 = new StringBuilder("0123456789"); // Строка из десяти цифр.
        sb3.delete(0, 2); // Удаляем первые два символа.
        System.out.println(sb3); // Печать после удаления начала.
        sb3.delete(3, 5); // Удаляем два символа в середине.

        System.out.println(sb3); // Печать после середины.
        sb3.delete(sb3.length() - 2, sb3.length()); // Удаляем два последних символа.
        System.out.println(sb3); // Печать после удаления конца.


        // 2.4 reverse() и проверка строки на палиндром.
        String word = "А роза упала на лапу Азора"; // Строка для проверки.
        String cleaned = word
                .replaceAll("\\s+", "")
                .toLowerCase();
        // Убираем пробелы и регистр.

        String reversed = new StringBuilder(cleaned)
                .reverse()
                .toString();
        // Переворачиваем строку

        boolean isPal = cleaned.equals(reversed);
        // Сравниваем с оригиналом.

        System.out.println("Палиндром? " + isPal);
        // Печать результата проверки.


        // ---------- 2.5 ----------
        // equals() у StringBuilder
        // и toString().equals().

        StringBuilder a = new StringBuilder("Hello");
        // Первый буфер со словом.

        StringBuilder b = new StringBuilder("Hello");
        // Второй буфер с тем же.

        System.out.println(a.equals(b));
        // false: сравнение ссылок.

        System.out.println(
                a.toString().equals(b.toString()));
        // true: сравнение содержимого.


        // ---------- 2.6 ----------
        // append() в цикле:
        // собираем строку из чисел.

        StringBuilder sb6 = new StringBuilder();
        // Пустой буфер для сборки.

        for (int i = 1; i <= 10; i++) {
            sb6.append(i).append(" ");
            // Число и пробел после него.
        }

        System.out.println(sb6.toString().trim());
        // Печать без крайнего пробела.


        // ---------- 2.7 ----------
        // insert() числа и
        // delete() его обратно.

        StringBuilder sb7 = new StringBuilder("Result: ");
        // Буфер с подписью.

        sb7.insert(sb7.length(), 42);
        // Вставляем число 42 в конец.

        System.out.println(sb7);
        // Печать с числом.

        int pos = sb7.indexOf("42");
        // Находим позицию числа 42.

        sb7.delete(pos, pos + 2);
        // Удаляем два символа числа.

        System.out.println(sb7);
        // Печать без числа.


        // ---------- 2.8 ----------
        // Строка из повторяющихся
        // символов через append().

        StringBuilder sb8 = new StringBuilder();
        // Буфер для повторений.

        for (int i = 0; i < 5; i++) {
            sb8.append('a');
            // Каждый раз добавляем 'a'.
        }

        System.out.println(sb8);
        // Печать: aaaaa.


        // ---------- 2.9 ----------
        // Эмуляция replace()
        // через delete() + insert().

        StringBuilder sb9 = new StringBuilder("one two one two");
        // Исходная строка с "one".

        String target = "one";
        // Что ищем и заменяем.

        String repl = "1";
        // На что заменяем.

        int idx;
        // Позиция найденной подстроки.

        while ((idx = sb9.indexOf(target)) != -1) {
            // Пока "one" находится...

            sb9.delete(idx, idx + target.length());
            // Удаляем найденный фрагмент.

            sb9.insert(idx, repl);
            // Вставляем замену на его место.
        }

        System.out.println(sb9);
        // Печать: 1 two 1 two.


        // ---------- 2.10 ----------
        // Разбить строку и собрать
        // слова через запятую.

        String sentence = "яблоко банан вишня";
        // Исходная строка со словами.

        String[] words = sentence.split("\\s+");
        // Разбиваем по пробелам.

        StringBuilder sb10 = new StringBuilder();
        // Буфер для сборки.

        for (int i = 0; i < words.length; i++) {
            // Проходим по всем словам.

            sb10.append(words[i]);
            // Добавляем очередное слово.

            if (i < words.length - 1) {
                sb10.append(", ");
                // И запятую, кроме последнего.
            }
        }

        System.out.println(sb10);
        // Печать: яблоко, банан, вишня.


        // ---------- 2.11 ----------
        // append() разных типов:
        // int, boolean, String.

        StringBuilder sb11 = new StringBuilder();
        // Пустой буфер.

        sb11.append("Строка: ").append("Hello")
                .append(", число: ").append(42)
                .append(", флаг: ").append(true)
                .append(", дробное: ").append(3.14);
        // Цепочка append разных типов.

        System.out.println(sb11);
        // Печать итоговой строки.


        // ---------- 2.12 ----------
        // Удаление всех пробелов
        // через delete() в цикле.

        StringBuilder sb12 = new StringBuilder(
                "J a v a   i s   g r e a t");
        // Строка с лишними пробелами.

        for (int i = 0; i < sb12.length(); ) {
            // Идём по буферу вручную.

            if (sb12.charAt(i) == ' ') {
                sb12.deleteCharAt(i);
                // Удаляем пробел на месте i.
            } else {
                i++;
                // Иначе просто идём дальше.
            }
        }

        System.out.println(sb12);
        // Печать: Javaisgreat.


        // ---------- 2.13 ----------
        // Чередующиеся символы
        // через append() и reverse().

        StringBuilder sb13 = new StringBuilder();
        // Буфер для ababab.

        for (int i = 0; i < 3; i++) {
            sb13.append("ab");
            // Каждая итерация даёт "ab".
        }

        System.out.println(sb13);
        // Печать: ababab.

        StringBuilder rev13 = new StringBuilder(sb13)
                .reverse();
        // Копия, перевёрнутая.

        System.out.println(rev13);
        // Печать: bababa.


        // ---------- 2.14 ----------
        // Дублирование строки
        // через append().

        String base = "abc";
        // Исходная строка для дубля.

        StringBuilder sb14 = new StringBuilder(
                base.length() * 2);
        // Буфер сразу нужной длины.

        sb14.append(base).append(base);
        // Приклеили строку дважды.

        System.out.println(sb14);
        // Печать: abcabc.


        // ---------- 2.15 ----------
        // Потокобезопасность
        // StringBuffer.

        StringBuffer buffer = new StringBuffer();
        // Общий буфер для потоков.

        Runnable task = () -> {
            // Задача для каждого потока.

            for (int i = 0; i < 1000; i++) {
                buffer.append("A");
                // Синхронизированное добавление.
            }
        };

        Thread tA = new Thread(task);
        // Первый поток.

        Thread tB = new Thread(task);
        // Второй поток.

        tA.start();
        tB.start();
        // Запускаем оба потока.

        try {
            tA.join();
            tB.join();
            // Ждём завершения обоих.
        } catch (InterruptedException e) {
            e.printStackTrace();
            // Обработка прерывания.
        }

        System.out.println(
                "Итоговая длина: " + buffer.length());
        // Ожидаем ровно 2000.
    }
}
