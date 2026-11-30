package pr3;

public class task2_13_Maintenance {
    int equipmentId;
    String type;
    int purchaseYear;
    double maintenanceCost;
    boolean retired;

    public task2_13_Maintenance(int equipmentId, String type, int purchaseYear, double maintenanceCost) {
        this.equipmentId = equipmentId;
        this.type = type;
        this.purchaseYear = purchaseYear;
        this.maintenanceCost = maintenanceCost;
        this.retired = false;
    }

    public void performMaintenance() {
        maintenanceCost *= 0.9;
    }

    public void retireEquipment() {
        retired = true;
    }

    public static void main(String[] args) {
        task2_13_Maintenance e = new task2_13_Maintenance(1, "Экскаватор", 2015, 100000);
        e.performMaintenance();
        System.out.println("После обслуживания: " + e.maintenanceCost);
        e.retireEquipment();
        System.out.println("Списано: " + e.retired);
    }
}
// performMaintenance() уменьшает стоимость обслуживания на 10%.
// retireEquipment() помечает оборудование как списанное.
// Оба метода меняют состояние объекта — после вызова оно уже другое.
// Это пример поведения, привязанного к конкретной единице техники.
