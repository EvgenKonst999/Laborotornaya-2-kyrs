import java.util.Scanner;

// Базовый абстрактный класс
abstract class HouseholdAppliance {
    private String brand;
    private String model;
    private int power;
    private static int count = 0;

    public HouseholdAppliance() {
        this("Не указан", "Не указана", 0);
    }

    public HouseholdAppliance(String brand, String model, int power) {
        this.brand = brand;
        this.model = model;
        this.power = power;
        count++;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getPower() { return power; }
    public void setPower(int power) { this.power = power; }

    public static int getCount() { return count; }

    public abstract void work();
    public abstract void stop();

    public void printInfo() {
        System.out.println("Марка: " + getBrand());
        System.out.println("Модель: " + getModel());
        System.out.println("Мощность: " + getPower() + " Вт");
    }
}

// Первый уровень наследования
abstract class ElectricAppliance extends HouseholdAppliance {
    private int voltage;
    private double cordLength;
    private boolean switchedOn;

    public ElectricAppliance() {
        super();
        voltage = 220;
        cordLength = 1.5;
        switchedOn = false;
    }

    public ElectricAppliance(String brand, String model, int power,
                             int voltage, double cordLength) {
        super(brand, model, power);
        this.voltage = voltage;
        this.cordLength = cordLength;
        this.switchedOn = false;
    }

    public int getVoltage() { return voltage; }
    public void setVoltage(int voltage) {
        this.voltage = voltage;
    }

    public double getCordLength() { return cordLength; }
    public void setCordLength(double cordLength) {
        this.cordLength = cordLength;
    }

    public boolean isSwitchedOn() { return switchedOn; }
    public void setSwitchedOn(boolean switchedOn) {
        this.switchedOn = switchedOn;
    }

    public void turnOn() {
        setSwitchedOn(true);
        System.out.println("Прибор включен.");
    }

    @Override
    public void stop() {
        setSwitchedOn(false);
        System.out.println("Прибор выключен.");
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Напряжение: " + getVoltage() + " В");
        System.out.println("Длина кабеля: " + getCordLength() + " м");
        System.out.println("Состояние: " +
                (isSwitchedOn() ? "включен" : "выключен"));
    }
}

// Второй уровень наследования: холодильник
class Refrigerator extends ElectricAppliance {
    private int temperature;
    private int volume;
    private boolean freezer;

    public Refrigerator() {
        this("Atlant", "R100", 150, 220, 1.5, 4, 300, true);
    }

    public Refrigerator(String brand, String model, int power,
                        int voltage, double cordLength,
                        int temperature, int volume, boolean freezer) {
        super(brand, model, power, voltage, cordLength);
        this.temperature = temperature;
        this.volume = volume;
        this.freezer = freezer;
    }

    public int getTemperature() { return temperature; }
    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public int getVolume() { return volume; }
    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean hasFreezer() { return freezer; }
    public void setFreezer(boolean freezer) {
        this.freezer = freezer;
    }

    @Override
    public void work() {
        turnOn();
        System.out.println("Холодильник охлаждает продукты до " +
                getTemperature() + " °C.");
    }

    public void defrost() {
        System.out.println(hasFreezer() ?
                "Размораживание морозильной камеры." :
                "Морозильная камера отсутствует.");
    }

    @Override
    public void printInfo() {
        System.out.println("\nХолодильник");
        super.printInfo();
        System.out.println("Температура: " + getTemperature() + " °C");
        System.out.println("Объем: " + getVolume() + " л");
        System.out.println("Морозильная камера: " +
                (hasFreezer() ? "есть" : "нет"));
    }
}

// Второй уровень наследования: посудомоечная машина
class Dishwasher extends ElectricAppliance {
    private int capacity;
    private String program;
    private double waterConsumption;

    public Dishwasher() {
        this("Bosch", "D200", 1800, 220, 1.8, 12, "Эко", 9.5);
    }

    public Dishwasher(String brand, String model, int power,
                      int voltage, double cordLength, int capacity,
                      String program, double waterConsumption) {
        super(brand, model, power, voltage, cordLength);
        this.capacity = capacity;
        this.program = program;
        this.waterConsumption = waterConsumption;
    }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getProgram() { return program; }
    public void setProgram(String program) {
        this.program = program;
    }

    public double getWaterConsumption() { return waterConsumption; }
    public void setWaterConsumption(double waterConsumption) {
        this.waterConsumption = waterConsumption;
    }

    @Override
    public void work() {
        turnOn();
        System.out.println("Посудомоечная машина моет посуду. Режим: " +
                getProgram() + ".");
    }

    public void dryDishes() {
        System.out.println("Выполняется сушка посуды.");
    }

    @Override
    public void printInfo() {
        System.out.println("\nПосудомоечная машина");
        super.printInfo();
        System.out.println("Вместимость: " + getCapacity() + " комплектов");
        System.out.println("Режим: " + getProgram());
        System.out.println("Расход воды: " + getWaterConsumption() + " л");
    }
}

// Второй уровень наследования: пылесос
class VacuumCleaner extends ElectricAppliance {
    private double dustCapacity;
    private int suctionPower;
    private boolean bagless;

    public VacuumCleaner() {
        this("Samsung", "V300", 1600, 220, 5.0, 2.5, 350, true);
    }

    public VacuumCleaner(String brand, String model, int power,
                         int voltage, double cordLength,
                         double dustCapacity, int suctionPower,
                         boolean bagless) {
        super(brand, model, power, voltage, cordLength);
        this.dustCapacity = dustCapacity;
        this.suctionPower = suctionPower;
        this.bagless = bagless;
    }

    public double getDustCapacity() { return dustCapacity; }
    public void setDustCapacity(double dustCapacity) {
        this.dustCapacity = dustCapacity;
    }

    public int getSuctionPower() { return suctionPower; }
    public void setSuctionPower(int suctionPower) {
        this.suctionPower = suctionPower;
    }

    public boolean isBagless() { return bagless; }
    public void setBagless(boolean bagless) {
        this.bagless = bagless;
    }

    @Override
    public void work() {
        turnOn();
        System.out.println("Пылесос убирает пыль.");
    }

    public void emptyDustContainer() {
        System.out.println("Пылесборник очищен.");
    }

    @Override
    public void printInfo() {
        System.out.println("\nПылесос");
        super.printInfo();
        System.out.println("Объем пылесборника: " + getDustCapacity() + " л");
        System.out.println("Мощность всасывания: " + getSuctionPower() + " Вт");
        System.out.println("Без мешка: " + (isBagless() ? "да" : "нет"));
    }
}

// Главный класс программы
public class Lab2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Конструктор по умолчанию
        Refrigerator refrigerator = new Refrigerator();

        // Конструкторы с параметрами
        Dishwasher dishwasher = new Dishwasher(
                "Bosch", "D200", 1800, 220, 1.8, 12, "Эко", 9.5);

        VacuumCleaner vacuumCleaner = new VacuumCleaner(
                "Samsung", "V300", 1600, 220, 5.0, 2.5, 350, true);

        // Ввод информации и использование сеттеров
        System.out.println("Введите марку холодильника:");
        refrigerator.setBrand(scanner.nextLine());

        System.out.println("Введите марку посудомоечной машины:");
        dishwasher.setBrand(scanner.nextLine());

        System.out.println("Введите марку пылесоса:");
        vacuumCleaner.setBrand(scanner.nextLine());

        // Демонстрация полиморфизма
        HouseholdAppliance[] appliances = {
                refrigerator, dishwasher, vacuumCleaner
        };

        // Вывод информации и демонстрация работы объектов
        for (HouseholdAppliance appliance : appliances) {
            appliance.printInfo();
            appliance.work();

            if (appliance instanceof Refrigerator) {
                ((Refrigerator) appliance).defrost();
            } else if (appliance instanceof Dishwasher) {
                ((Dishwasher) appliance).dryDishes();
            } else if (appliance instanceof VacuumCleaner) {
                ((VacuumCleaner) appliance).emptyDustContainer();
            }

            appliance.stop();
        }

        // Демонстрация статического счетчика
        System.out.println("\nВсего создано объектов: " +
                HouseholdAppliance.getCount());

        scanner.close();
    }
}
