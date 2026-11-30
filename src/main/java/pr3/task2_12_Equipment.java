package pr3;

public class task2_12_Equipment {
    int equipmentId;
    String type;
    int purchaseYear;
    double maintenanceCost;

    public task2_12_Equipment(int equipmentId, String type, int purchaseYear, double maintenanceCost) {
        this.equipmentId = equipmentId;
        this.type = type;
        this.purchaseYear = purchaseYear;
        this.maintenanceCost = maintenanceCost;
    }

    public static void main(String[] args) {
        task2_12_Equipment e = new task2_12_Equipment(1, "Экскаватор", 2015, 100000);
        System.out.println(e.equipmentId + " / " + e.type + " / " + e.purchaseYear + " / " + e.maintenanceCost);
    }
}
// Класс Equipment описывает единицу техники:
// id, тип, год покупки и стоимость обслуживания.
// Все данные задаются через конструктор.
// Это базовый «кирпичик» для дальнейшей работы с парком оборудования.
