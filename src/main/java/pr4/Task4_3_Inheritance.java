package pr4;

public class Task4_3_Inheritance {

    // Базовый класс. Тут лежат общие поля и методы для всех станций
    static class EnergyFacility {
        protected String name;
        protected double capacityMW;

        public EnergyFacility(String name, double capacityMW) {
            this.name = name;
            this.capacityMW = capacityMW;
        }

        public void start() {
            IO.println("Объект " + name + " запущен. Мощность " + capacityMW + " МВт");
        }

        public double getEfficiency() {
            return 0.8;
        }
    }

    // Наследник для ТЭС
    static class ThermalPowerPlant extends EnergyFacility {
        private String fuelType;

        public ThermalPowerPlant(String name, double capacityMW, String fuelType) {
            super(name, capacityMW); // тут передаем данные родителю
            this.fuelType = fuelType;
        }

        @Override
        public void start() {
            IO.println("ТЭС " + name + " запущена на " + fuelType + ". Мощность " + capacityMW + " МВт");
        }

        @Override
        public double getEfficiency() {
            return 0.35;
        }
    }

    // Наследник для СЭС
    static class SolarPowerPlant extends EnergyFacility {
        private int panelCount;

        public SolarPowerPlant(String name, double capacityMW, int panelCount) {
            super(name, capacityMW);
            this.panelCount = panelCount;
        }

        @Override
        public void start() {
            IO.println("СЭС " + name + " запущена. Панелей " + panelCount + " шт. Мощность " + capacityMW + " МВт");
        }

        @Override
        public double getEfficiency() {
            return 0.15;
        }
    }

    public static void main(String[] args) {
        ThermalPowerPlant tpp = new ThermalPowerPlant("ТЭЦ-1", 200.0, "Газ");
        SolarPowerPlant spp = new SolarPowerPlant("СЭС-Юг", 50.0, 500);

        tpp.start();
        IO.println("КПД " + tpp.getEfficiency());

        spp.start();
        IO.println("КПД " + spp.getEfficiency());
    }
}