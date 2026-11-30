package pr6;

/*
 * Блок 1, Задание 8.
 * Result<T, E>: успех с T или ошибка с E.
 * Методы isSuccess(), getValue(), getError().
 *
 * Идея: вместо исключений возвращаем объект-результат.
 * Тип успеха и тип ошибки — независимые параметры.
 */
public class Task6_B1_8_Result {

    static class Result<T, E> {
        private final T value; //тип успех
        private final E error; //тип ошибка
        private final boolean success;

        private Result(T value, E error, boolean success) {
            this.value = value;
            this.error = error;
            this.success = success;
        }

        public static <T, E> Result<T, E> ok(T value)  { return new Result<>(value, null, true); }
        public static <T, E> Result<T, E> err(E error) { return new Result<>(null, error, false); }

        public boolean isSuccess() { return success; }

        public T getValue() {
            if (!success) throw new IllegalStateException("Результат — ошибка, значения нет");
            return value;
        }

        public E getError() {
            if (success) throw new IllegalStateException("Результат — успех, ошибки нет");
            return error;
        }

        @Override
        public String toString() {
            return success ? "Ok(" + value + ")" : "Err(" + error + ")";
        }
    }

    // Пример использования: парсим строку в число.
    static Result<Integer, String> parseInt(String s) {
        try {
            return Result.ok(Integer.parseInt(s));
        } catch (NumberFormatException ex) {
            return Result.err("Не число: " + s);
        }
    }

    public static void main(String[] args) {
        Result<Integer, String> good = parseInt("42");
        IO.println(good + ", isSuccess=" + good.isSuccess() + ", value=" + good.getValue());

        Result<Integer, String> bad = parseInt("abc");
        IO.println(bad + ", isSuccess=" + bad.isSuccess() + ", error=" + bad.getError());

        // good.getError();  // IllegalStateException: успех
        // bad.getValue();   // IllegalStateException: ошибка
    }
}