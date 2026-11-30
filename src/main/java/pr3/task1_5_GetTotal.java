package pr3;

public class task1_5_GetTotal {
    String name;
    static int totalDeposits = 0;

    public task1_5_GetTotal(String name) {
        this.name = name;
        totalDeposits++;
    }

    public static int getTotalDeposits() {
        return totalDeposits;
    }

    public static void main(String[] args) {
        new task1_5_GetTotal("A");
        new task1_5_GetTotal("B");
        System.out.println("Всего месторождений: " + task1_5_GetTotal.getTotalDeposits());
    }
}
// Статический метод getTotalDeposits() возвращает значение счётчика.
// Его можно вызывать через имя класса, не создавая объект.
// Это удобный способ получить общую статистику по классу,
// когда конкретный экземпляр для этого не нужен.
