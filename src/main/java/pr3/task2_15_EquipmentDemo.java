package pr3;

public class task2_15_EquipmentDemo {
    static class Equipment {
        int equipmentId;
        String type;
        double maintenanceCost;
        boolean retired;

        Equipment(int id, String type, double cost) {
            this.equipmentId = id;
            this.type = type;
            this.maintenanceCost = cost;
            this.retired = false;
        }

        void performMaintenance() { maintenanceCost *= 0.9; }
        void retireEquipment() { retired = true; }
    }

    static double calculateTotalCost(Equipment[] fleet) {
        double total = 0;
        for (Equipment e : fleet) total += e.maintenanceCost;
        return total;
    }

    public static void main(String[] args) {
        Equipment e1 = new Equipment(1, "Экскаватор", 100000);
        Equipment e2 = new Equipment(2, "Буровой станок", 200000);
        Equipment e3 = new Equipment(3, "Самосвал", 150000);

        e1.performMaintenance();
        e2.performMaintenance();
        e3.retireEquipment();

        Equipment[] fleet = { e1, e2, e3 };
        System.out.println("Общая стоимость: " + calculateTotalCost(fleet));
    }
}
// Демонстрация: создаются три единицы техники, для двух выполняется обслуживание,
// одна списывается, затем выводится общая стоимость обслуживания.
// Показывает, как методы объекта и статический метод работают вместе:
// объекты меняют своё состояние, а статический метод подводит итог.