package pr5;

/*
Интерфейс Playable знает только про метод play.
У классов есть свой дополнительный метод tune настройка.
Когда переменная имеет тип Playable, компилятор видит
только методы интерфейса. Если мы попытаемся вызвать tune
напрямую, будет ошибка. Чтобы вызвать метод конкретного
класса, мы используем приведение типов через instanceof
и скобки. Мы как бы говорим программе запомни, что этот
объект на самом деле гитара, и вызови ее метод настройки
 */

public class Task5_2_Playable {
    interface Playable {
        void play();
    }

    static class Guitar implements Playable {
        @Override
        public void play() {
            IO.println("Играем перебором на гитаре");
        }

        public void tune() {
            IO.println("Настраиваем струны гитары");
        }
    }
//Оператор instanceof в Java используется для проверки того,
// является ли объект экземпляром определенного класса,
// подкласса или реализует ли он определенный интерфейс

    static class Piano implements Playable {
        @Override
        public void play() {
            IO.println("Играем на пианино двумя руками");
        }

        public void tune() {
            IO.println("Настраиваем клавиши пианино");
        }
    }

    public static void main(String[] args) {
        Playable[] instruments = { new Guitar(), new Piano() };

        for (Playable instrument : instruments) {
            instrument.play(); // работает, метод есть в интерфейсе

            // instrument.tune(); // Ошибка компиляции, метода tune нет в интерфейсе

            // Чтобы вызвать tune, нужно привести тип к конкретному классу
            if (instrument instanceof Guitar) {
                ((Guitar) instrument).tune();
            } else if (instrument instanceof Piano) {
                ((Piano) instrument).tune();
            }
        }
    }
}
