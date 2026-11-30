package pr5;

/*
Здесь мы показали сразу три вида методов интерфейса.
Статический метод isValidConfig вызывается через имя
самого интерфейса, для этого даже не нужен объект.
Метод loadDefaults написан как default, поэтому класс
AppSettings его получает бесплатно и просто вызывает.
А метод applyConfig абстрактный, поэтому класс обязан
написать его сам. Это отличный пример того, насколько
гибкими могут быть интерфейсы в современной Java
 */

public class Task5_11_Configurable {
    interface Configurable {
        // Статический метод принадлежит самому интерфейсу
        static boolean isValidConfig(String config) {
            return config != null && !config.trim().isEmpty();
        }

        // Метод по умолчанию
        default void loadDefaults() {
            IO.println("Загрузка базовых настроек");
        }

        // Абстрактный метод
        void applyConfig(String config);
    }

    static class AppSettings implements Configurable {
        @Override
        public void applyConfig(String config) {
            IO.println("Применение конфигурации " + config);
        }
    }

    public static void main(String[] args) {
        // Вызываем статический метод прямо через имя интерфейса
        boolean valid = Configurable.isValidConfig("mode=dark");
        IO.println("Конфигурация валидна " + valid);

        AppSettings settings = new AppSettings();
        settings.loadDefaults();           // используем метод по умолчанию
        settings.applyConfig("mode=dark"); // реализованный метод
    }
}
