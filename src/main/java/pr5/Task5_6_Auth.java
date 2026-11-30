package pr5;

/*Разные типы пользователей (Админ и Гость)
реализуют проверку пароля по-разному.
Метод checkAccess принимает массив интерфейсов.
Он не знает, кто именно перед ним, но он уверен,
что у каждого объекта можно вызвать метод authenticate.
Это позволяет использовать один и тот же код проверки
для всех типов пользователей сразу
*/

public class Task5_6_Auth {
    interface Authenticatable {
        boolean authenticate(String password);
    }

    static class Admin implements Authenticatable {
        @Override
        public boolean authenticate(String password) {
            return password.equals("admin123"); // у админа сложный пароль
        }
    }

    static class Guest implements Authenticatable {
        @Override
        public boolean authenticate(String password) {
            return password.equals("guest"); // у гостя простой
        }
    }

    public static void main(String[] args) {
        Authenticatable[] users = { new Admin(), new Guest() };

        checkAccess(users, "admin123");
        checkAccess(users, "guest");
        checkAccess(users, "wrongpass");
    }

    // Универсальный метод проверки для любых пользователей
    public static void checkAccess(Authenticatable[] users, String password) {
        IO.println("Проверка пароля " + password);
        for (Authenticatable user : users) {
            boolean isAuth = user.authenticate(password);
            IO.println("Результат " + isAuth);
        }
    }
}
