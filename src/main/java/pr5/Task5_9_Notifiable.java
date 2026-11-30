package pr5;

/*
Интерфейс Notifiable требует вернуть контакт.
А метод sendNotification написан по умолчанию
прямо в интерфейсе. Ему не важно, email это
или телефон, он просто берет результат метода
getContact и подставляет в текст. Наследникам
нужно написать только одну строчку с контактом,
а весь механизм отправки уже готов
 */

public class Task5_9_Notifiable {
    interface Notifiable {
        String getContact();

        default void sendNotification(String message) {
            IO.println("Отправка на " + getContact() + " текст " + message);
        }
    }

    static class EmailUser implements Notifiable {
        private String email;
        public EmailUser(String email) { this.email = email; }

        @Override
        public String getContact() { return email; }
    }

    static class PhoneUser implements Notifiable {
        private String phone;
        public PhoneUser(String phone) { this.phone = phone; }

        @Override
        public String getContact() { return phone; }
    }

    public static void main(String[] args) {
        Notifiable emailUser = new EmailUser("test@mail.ru");
        Notifiable phoneUser = new PhoneUser("+79991234567");

        emailUser.sendNotification("Привет");
        phoneUser.sendNotification("Срочная новость");
    }
}
