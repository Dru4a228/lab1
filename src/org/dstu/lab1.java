package org.dstu;

//10) самолёт, вертолёт – базовый класс «Воздушное судно» (модель,
//производитель), производные (дальность/грузоподъёмность);

import java.util.List;

public class lab1 {
    public static void main(String[] args) {
        System.out.println("===Чтение данных из CSV===");

        String filePath = "C:\\Users\\Андрей\\OneDrive\\Рабочий стол\\TZ\\VUZZZ\\aip.csv";
        List<Aircraft> planes = CSVReader.readCSV(filePath);

        if (planes.isEmpty()) {
            System.out.println("Не удалось загрузить данные из CSV файла");
        }

        System.out.println("Загружено " + planes.size() + " воздушных судов");


        CSVReader.printStatistics(planes);
        System.out.println();
        for (Aircraft plane : planes) {
            plane.displayInfo();
            System.out.println();
        }

    }
}