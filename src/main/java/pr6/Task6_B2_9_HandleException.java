package pr6;

import java.io.IOException;

/*
 * Блок 2, Задание 9.
 * <T extends Throwable> void handleException(T).
 * Тест: IOException и NullPointerException.
 *
 * Throwable — общий родитель всех исключений.
 * Ограничение разрешает getMessage() и printStackTrace().
 */
public class Task6_B2_9_HandleException {

    public static <T extends Throwable> void handleException(T exception) {
        IO.println("Тип: " + exception.getClass().getSimpleName());
        IO.println("Сообщение: " + exception.getMessage());
        IO.println("Стек:");
        exception.printStackTrace(System.out);   // ← было без аргумента
        IO.println("---");
    };
    public static void main(String[] args) {
        handleException(new IOException("Файл не найден"));
        handleException(new NullPointerException("Объект равен null"));

        try {
            int x = 10 / 0;
        } catch (ArithmeticException ex) {
            handleException(ex);
        }

        // handleException(new Object());  // ОШИБКА: Object не Throwable
    }
}

/*
Throwable — общий родитель всех исключений (Exception, Error). Ограничение разрешает getMessage(), printStackTrace().
Если нужны только «обычные» исключения (без Error) — используйте T extends Exception.
printStackTrace() по умолчанию пишет в System.err, а IO.println — в System.out. Это разные потоки, порядок в консоли не гарантирован. Чтобы порядок был предсказуем — printStackTrace(System.out).
Аналогия

Приёмный покой: «прими пациента, запиши диагноз, покажи историю болезни». Не важно, что за болезнь — главное, что это пациент (Throwable).

Возможный вопрос на защите

— Почему extends Throwable, а не extends Exception?
Throwable включает Error (например, OutOfMemoryError). Если хотим обрабатывать и их — Throwable. Если только Exception — сузьте bound.
— Почему стек «убежал» вперёд в консоли?
printStackTrace() пишет в System.err, остальное — в System.out. Разные потоки, порядок не детерминирован. Решение — printStackTrace(System.out).
 */