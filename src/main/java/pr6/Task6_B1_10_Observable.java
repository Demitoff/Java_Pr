package pr6;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/*
 * Блок 1, Задание 10.
 * Observable<T>: подписка + рассылка.
 * subscribe(Consumer<T>), notifyAll(T).
 * Тест: Observable<String>.
 *
 * ВНИМАНИЕ: имя notifyAll совпадает с Object.notifyAll(), но у нас
 * другой параметр — это перегрузка, а не переопределение. Компилируется,
 * но лучше называть notifyObservers — во избежание путаницы.
 */
public class Task6_B1_10_Observable {

    /*
        Consumer<T> — стандартный функциональный интерфейс: void accept(T t).
        «Потребитель» — получает значение, ничего не возвращает.
            Внутри — List<Consumer<T>>. При notifyAll(value) проходим по списку и вызываем каждого.
            Внимание: имя notifyAll(T) совпадает с Object.notifyAll() (без параметров). Это перегрузка, а не переопределение — компилятор различает по параметрам. Но лучше называть notifyObservers, чтобы не путать.
            Аналогия
        Рассылка в мессенджере.
        Вы подписались на канал (subscribe).
        Автор пишет пост (notifyAll) — вы получаете уведомление.
        Каждый подписчик получает своё (email / SMS / push)
     */

    static class Observable<T> {
        private final List<Consumer<T>> observers = new ArrayList<>();

        public void subscribe(Consumer<T> observer) {
            observers.add(observer);
        }

        public void notifyAll(T value) {
            for (Consumer<T> observer : observers) {
                observer.accept(value);
            }
        }

        public int observerCount() { return observers.size(); }
    }

    public static void main(String[] args) {
        Observable<String> news = new Observable<>();

        news.subscribe(msg -> IO.println("[Email] " + msg));
        news.subscribe(msg -> IO.println("[SMS] " + msg));
        news.subscribe(msg -> IO.println("[Push] " + msg.toUpperCase()));

        IO.println("Подписчиков: " + news.observerCount());
        news.notifyAll("Привет, подписчики!");
        news.notifyAll("Второе сообщение");
    }
}