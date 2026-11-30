package pr6;

/*
 * Блок 2, Задание 2.
 * Mapper<F, T>: T map(F from).
 * Две реализации: StringToIntegerMapper и UserToDtoMapper.
 *
 * F — from (источник), T — to (результат).
 * Направление преобразования зашито в порядке параметров.
 */
public class Task6_B2_2_Mapper {

    /*
Что важно понять

F — from (источник), T — to (результат).
Порядок читается «из F в T».

Реализация фиксирует конкретные типы:
implements Mapper<String, Integer>.
Один класс не может реализовать Mapper<A,B> и Mapper<B,A>
одновременно — из-за стирания типов методы совпадут по сигнатуре.
Аналогия

Переводчик: «переведи с русского на английский»
(Mapper<Русский, Английский>).
Другой переводчик: «с английского на немецкий».

Возможный вопрос на защите

— Чем Mapper лучше стандартного Function<T,R>?
Семантически понятнее. Плюс можно добавить default-методы
(andThen, compose). По сути дублирует Function,
но с «говорящим» именем
 */

    interface Mapper<F, T> {
        T map(F from);
    }

    static class StringToIntegerMapper implements Mapper<String, Integer> {
        @Override
        public Integer map(String from) { return Integer.parseInt(from); }
    }

    static class User {
        private final String name;
        private final int age;

        public User(String name, int age) { this.name = name; this.age = age; }

        public String getName() { return name; }
        public int getAge() { return age; }
    }

    static class UserDto {
        private final String name;
        private final int age;

        public UserDto(String name, int age) { this.name = name; this.age = age; }

        @Override
        public String toString() { return "UserDto{" + name + ", " + age + "}"; }
    }

    static class UserToDtoMapper implements Mapper<User, UserDto> {
        @Override
        public UserDto map(User from) { return new UserDto(from.getName(), from.getAge()); }
    }

    public static void main(String[] args) {
        Mapper<String, Integer> strMapper = new StringToIntegerMapper();
        IO.println("42 → " + strMapper.map("42"));

        Mapper<User, UserDto> userMapper = new UserToDtoMapper();
        User user = new User("Анна", 20);
        UserDto dto = userMapper.map(user);
        IO.println(user.getName() + " → " + dto);

        // strMapper.map(42);     // ОШИБКА: F = String
        // userMapper.map("x");   // ОШИБКА: F = User
    }
}