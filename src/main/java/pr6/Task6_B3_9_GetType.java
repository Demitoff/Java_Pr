package pr6;

/*
 * Блок 3, Задание 9.
 * <T> Class<T> getType(T object) + объяснение, почему нельзя
 * Class<T> getGenericType() без параметров.
 *
 * getClass() возвращает Class<?>, приводим к Class<T>.
 * Внутри T уже стёрт, но мы «договорились» с компилятором.
 */
public class Task6_B3_9_GetType {

    @SuppressWarnings("unchecked")
    public static <T> Class<T> getType(T object) {
        if (object == null) throw new NullPointerException("object == null");
        return (Class<T>) object.getClass();
    }

    public static void main(String[] args) {
        Class<String> strType = getType("Привет");
        IO.println("Тип строки: " + strType.getName());

        Class<Integer> intType = getType(42);
        IO.println("Тип числа: " + intType.getName());

        // Class<Number> numType = getType(42); // ClassCastException в рантайме? Нет,
        // компилятор выведет T = Integer; но при явном указании T=Number — ClassCastException.
        try {
            @SuppressWarnings("unused")
            Class<Number> numType = Task6_B3_9_GetType.<Number>getType(42);
        } catch (ClassCastException ex) {
            IO.println("Поймано: " + ex.getMessage());
        }
    }
}

/*
«Скажи, что ты за зверь?» — «Я кот» (getClass()).
А «какого ты рода-племени?» — без бирки (Class<T>)
не ответить: в рантайме род стёрт.

Возможный вопрос на защите

— Почему getGenericType() невозможен?
Из-за стирания типов. В рантайме T уже нет.
Нужно передавать Class<T> явно или использовать
рефлексию (ParameterizedType).
— Как безопасно получить Class<T>?
Передавать параметром: static <T> void f(Class<T> clazz). Это единственный надёжный способ
 */