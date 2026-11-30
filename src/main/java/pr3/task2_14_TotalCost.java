package pr3;

public class task2_14_TotalCost {
    static class Equipment {
        int equipmentId;
        String type;
        double maintenanceCost;
        Equipment(int id, String type, double cost) {
            this.equipmentId = id;
            this.type = type;
            this.maintenanceCost = cost;
        }
    }

    public static double calculateTotalCost(Equipment[] fleet) {
        double total = 0;
        for (Equipment e : fleet) total += e.maintenanceCost;
        return total;
    }

    public static void main(String[] args) {
        Equipment[] fleet = {
                new Equipment(1, "Экскаватор", 100000),
                new Equipment(2, "Буровой станок", 200000),
                new Equipment(3, "Самосвал", 150000)
        };
        System.out.println("Общая стоимость: " + calculateTotalCost(fleet));
    }
}
// Статический метод calculateTotalCost() суммирует стоимость обслуживания всего парка.
// Принимает массив оборудования и возвращает общую сумму.
// Удобно для отчётов по технике,
// когда нужна одна цифра по всему парку.
