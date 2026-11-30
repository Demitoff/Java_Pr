package pr4;

public class Task4_2_Encapsulation {

    static class MineralDepositAccount {
        // Все поля приватные, снаружи к ним не подобраться
        private String depositName;
        private double totalReserves;
        private double extractedAmount;
        private boolean isActive;

        public MineralDepositAccount(String depositName, double totalReserves) {
            this.depositName = depositName;
            this.totalReserves = totalReserves;
            this.extractedAmount = 0; // сначала ничего не добыто
            this.isActive = true;     // по умолчанию активно
        }

        // Геттеры нужны, чтобы можно было просто прочитать данные
        public String getDepositName() { return depositName; }
        public double getTotalReserves() { return totalReserves; }
        public double getExtractedAmount() { return extractedAmount; }
        public boolean isActive() { return isActive; }

        // Метод с проверками. Он не даст сломать логику
        public void extract(double amount) {
            if (!isActive) {
                IO.println("Ошибка добычи. Месторождение неактивно");
            } else if (amount <= 0) {
                IO.println("Ошибка добычи. Сумма должна быть больше нуля");
            } else if (extractedAmount + amount > totalReserves) {
                IO.println("Ошибка добычи. Превышение общих запасов");
            } else {
                extractedAmount += amount;
                IO.println("Добыто " + amount + " млн т. Всего добыто " + extractedAmount + " млн т");
            }
        }

        public void deactivate() {
            this.isActive = false;
            IO.println("Месторождение " + depositName + " остановлено");
        }
    }

    public static void main(String[] args) {
        MineralDepositAccount account = new MineralDepositAccount("Самотлор", 100.0);

        // Пробуем разные сценарии
        account.extract(30.0); // нормально
        account.extract(80.0); // ошибка, слишком много
        account.deactivate();  // останавливаем
        account.extract(10.0); // ошибка, уже неактивно
    }
}