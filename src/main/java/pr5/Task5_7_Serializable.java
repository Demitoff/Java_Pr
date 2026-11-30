package pr5;

/*
Мы создали свой интерфейс-маркер Serializable.
У него нет методов. В методе saveToFile мы
используем проверку instanceof. Если объект
реализует этот интерфейс, мы разрешаем его
сохранение.
Если нет, выводим отказ. Это страхует
программу от попыток сохранить то, что сохранять
нельзя. В реальности здесь был бы код записи в файл,
но для демонстрации логики достаточно вывода сообщений
 */

import java.io.*;

public class Task5_7_Serializable {
    // Создаем свой маркерный интерфейс
    interface Serializable {}

    static class Employee implements Serializable {
        String name;
        public Employee(String name) { this.name = name; }
    }

    static class Car {
        String model;
        public Car(String model) { this.model = model; }
    }

    // Утилитный метод для сохранения
    public static void saveToFile(Object obj, String filename) {
        if (obj instanceof Serializable) {
            IO.println("Объект " + obj.getClass().getSimpleName() + " сохранен в файл " + filename);
        } else {
            IO.println("Ошибка объект " + obj.getClass().getSimpleName() + " не реализует Serializable");
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Иван");
        Car car = new Car("Тойота");

        saveToFile(emp, "emp.dat"); // сработает
        saveToFile(car, "car.dat"); // выдаст ошибку
    }
}