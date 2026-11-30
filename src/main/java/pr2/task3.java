package pr2;// =============================================
// Регулярки, Locale, NumberFormat,
// DateFormat, printf, Text Blocks.
// =============================================

import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class task3 {
    public static void main(String[] args) {

        // 3.1 Проверка телефона через matches()
        String phone1 = "+7-999-123-4567"; // Корректный номер телефона
        String phone2 = "+7-99-123-4567"; // Некорректный номер
        System.out.println(isPhone(phone1)); // true — формат соблюдён
        System.out.println(isPhone(phone2)); // false — мало цифр в коде


        // 3.2 split() по нескольким разделителям сразу
        //разбивает строку на массив подстрок
        String mixed = "one, two.three   four,five"; // Строка с разными разделителями.
        String[] parts = mixed.split("[\\s,.]+"); // Пробелы, запятые и точки.

        for (String p : parts) {
            System.out.println(p); // Печатаем каждое слово.
        }


        // 3.3 Замена всех цифр на символ X
        String withDigits = "Тел: 89001234567"; // Строка с цифрами внутри
        String masked = withDigits
                .replaceAll("\\d", "X"); // Каждая цифра → X
        System.out.println(masked); // Печать: Тел: XXXXXXXXXXX

        // 3.4 Валидация email через matches().
        System.out.println(isEmail("user@mail.ru")); // true — корректный адрес
        System.out.println(isEmail("bad@.com")); // false — пустой домен
        System.out.println(isEmail("no-at-sign.com")); // false — нет символа @


        // 3.5 Извлечение всех чисел через Pattern + Matcher
        String prices = "Цены: 100, 250 и 999 руб."; // Строка с числами внутри
        Matcher m = Pattern.compile("\\d+")
                .matcher(prices); // Шаблон: одна и более цифр
        while (m.find()) {
            System.out.println(m.group()); // Печать каждого найденного.
        }

        // 3.6 Нормализация дефисов и пробелов через replaceAll.
        String date = "date - 2023 - 12 - 01"; // Пробелы вокруг дефисов.
        String fixed = date
                .replaceAll("\\s*-\\s*", "-"); // Убираем пробелы возле -.
        System.out.println(fixed); // date-2023-12-01.

        //  3.7 Парсинг CSV с полями в кавычках
        String csv = "John,Doe,25,"
                + "\"Engineer, Senior\",New York"; // Поле с запятой в кавычках

        Matcher csvMatcher = Pattern
                .compile("\"([^\"]*)\"|([^,]+)")
                .matcher(csv); // Две альтернативы: кавычки или обычное поле без запятой

        while (csvMatcher.find()) {
            String field = csvMatcher.group(1) != null
                    ? csvMatcher.group(1)
                    : csvMatcher.group(2); // Берём то, что совпало
            System.out.println(field); // Печать каждого поля
        }


        // 3.8 Дата и время в локалях US и RU
        Date now = new Date(); // Текущая дата и время
        Locale us = Locale.US; // Локаль США
        Locale ru = new Locale("ru", "RU"); // Локаль России

        DateFormat dfUs = DateFormat
                .getDateTimeInstance(
                        DateFormat.LONG,
                        DateFormat.SHORT,
                        us); // Формат для США

        DateFormat dfRu = DateFormat
                .getDateTimeInstance(
                        DateFormat.LONG,
                        DateFormat.SHORT,
                        ru); // Формат для России

        System.out.println("US: " + dfUs.format(now)); // Пример: October 16, 2026...
        System.out.println("RU: " + dfRu.format(now)); // Пример: 16 октября 2026 г


        // 3.9 Число с разделителем и 2 знаками после запятой

        double value = 1234567.891; // Число для форматирования
        Locale fr = Locale.FRANCE; // Локаль Франции
        Locale de = Locale.GERMANY; // Локаль Германии

        printNumber(value, us); // US: 1,234,567.89
        printNumber(value, fr); // FR: 1 234 567,89
        printNumber(value, de); // DE: 1.234.567,89


        //  3.10 Таблица с выравниванием через printf()

        System.out.printf(
                "%-15s %5s %12s%n",
                "Имя", "Возраст", "Зарплата"); // Шапка таблицы

        System.out.printf(
                "%-15s %5d %12.2f%n",
                "Иван", 30, 55000.50); // Обычная строка с числом.

        System.out.printf(
                "%-15s %5d %012.2f%n",
                "Мария", 27, 72000.00); // Зарплата с ведущими нулями.

        System.out.printf(
                "%-15s %5d %12.2f%n",
                "Пётр", 41, 120000.75); // Ещё одна строка таблицы.


        //  3.11 Маскировка email через replaceAll

        String text = "Пишите на admin@company.com "
                + "или на support@mail.ru"; // Текст с двумя email.

        String hidden = text.replaceAll(
                "[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}",
                "[EMAIL]"); // Заменяем каждый email.
        System.out.println(hidden); // [EMAIL] вместо адресов.


        //  3.12 Нумерация задач с ведущими нулями

        for (int i = 1; i <= 5; i++) {
            System.out.printf("Task %03d%n", i);
            // %03d — минимум 3 цифры.
        }


        //  3.13 Валидация пароля с опережающими проверками

        System.out.println(
                isStrongPassword("qwerty123")); // true — есть буквы и цифра.

        System.out.println(
                isStrongPassword("qwerty")); // false — нет цифры.

        System.out.println(
                isStrongPassword("12345678")); // false — нет буквы.


        //  3.14 Цена с валютой для разных локалей.
        double price = 12345.67; // Стоимость товара.
        printCurrency(price, us); // US: $12,345.67.
        printCurrency(price, fr); // FR: 12 345,67 €.
        printCurrency(price, ru); // RU: 12 345,67 ₽.

        // 3.15 JSON через Text Blocks

        String json = """
                {
                  "name": "Дмитрий",
                  "age": 21,
                  "skills": ["Java", "Git"],
                  "active": true
                }
                """; // Многострочная строка без \\n.

        System.out.println(json); // Печать готового JSON.
    }


    //  3.1 Проверка телефона:  +X-XXX-XXX-XXXX
    static boolean isPhone(String s) {
        return s.matches(
                "\\+\\d-\\d{3}-\\d{3}-\\d{4}");
        // matches() проверяет всю строку.
    }


    //  3.4 Простая проверка email
    static boolean isEmail(String s) {
        return s.matches(
                "^[\\w.-]+@[\\w-]+\\.[a-zA-Z]{2,}$"); // Логин, @, домен, точка, зона
    }


    //  3.9 Число с 2 знаками после запятой
    static void printNumber(double v, Locale loc) {
        NumberFormat nf = NumberFormat
                .getNumberInstance(loc); // Формат чисел для локали
        nf.setMinimumFractionDigits(2); // Минимум 2 знака после точки
        nf.setMaximumFractionDigits(2); // Максимум 2 знака после точки
        System.out.println(loc + ": " + nf.format(v)); // Печать с локалью
    }

    //  3.13 Пароль: 8+ символов, есть буква и цифра
    static boolean isStrongPassword(String s) {
        return s.matches(
                "^(?=.*\\d)(?=.*[A-Za-zА-Яа-я]).{8,}$"); // (?=...) — опережающая проверка
    }


    //  3.14 Цена с символом валюты
    static void printCurrency(double p, Locale loc) {
        NumberFormat cf = NumberFormat
                .getCurrencyInstance(loc); // Валютный формат локали
        System.out.println(loc + ": " + cf.format(p)); // Печать цены с валютой
    }
}
