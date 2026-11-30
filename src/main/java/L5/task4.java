package L5;

/*
Задание 4. Создайте функциональный интерфейс MathOperation
с методом int operate(int a, int b). Используя лямбда выражения,
реализуйте операции сложения, вычитания, умножения и деления.
Протестируйте каждую операцию.
 */

public class task4 {

    // Функциональный интерфейс это интерфейс с одним единственным методом
    @FunctionalInterface
    interface MathOperation {
        int operate(int a, int b);
    }

    public static void main(String[] args) {
        // Лямбда выражения это короткий способ написать реализацию
        MathOperation addition = (a, b) -> a + b;
        MathOperation subtraction = (a, b) -> a - b;
        MathOperation multiplication = (a, b) -> a * b;
        MathOperation division = (a, b) -> a / b;

        int x = 10;
        int y = 5;

        IO.println("Сложение " + addition.operate(x, y));
        IO.println("Вычитание " + subtraction.operate(x, y));
        IO.println("Умножение " + multiplication.operate(x, y));
        IO.println("Деление " + division.operate(x, y));
    }
}
