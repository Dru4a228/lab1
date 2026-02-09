package org.dstu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/**
 *Файл для чтения CSV Файлов
 */
public class CSVReader {
    public static List<Aircraft> readCSV(String filePath) {
        List<Aircraft> aircrafts = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Пропускаем заголовок
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                //Разделяем строку запятой
                String[] data = line.split(",");

                //Первое поле указывает на тип судна
                String planeType = data[0].trim().toLowerCase();

                switch (planeType) {
                    case "plane":
                        if (data.length >= 5) {
                            // Пропускаем первый элемент (тип)
                            String[] vesselData = new String[4];
                            System.arraycopy(data, 1, vesselData, 0, 4);
                            aircrafts.add(Plane.fromCSV(vesselData));
                        }
                        break;

                    case "helicopter":
                        if (data.length >= 5) {
                            // Пропускаем первый элемент (тип)
                            String[] vesselData = new String[4];
                            System.arraycopy(data, 1, vesselData, 0, 4);
                            aircrafts.add(Helicopter.fromCSV(vesselData));
                        }
                        break;

                    default:
                        System.out.println("Неизвестный тип судна: " + planeType);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Ошибка формата числа в CSV: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка данных: " + e.getMessage());
        }
        return aircrafts;
    }

    public static void printStatistics(List<Aircraft> aircrafts) {
        int planeCount = 0;
        int helicopterCount = 0;

        for (Aircraft vessel : aircrafts) {
            if (vessel instanceof Plane) {
                planeCount++;
            } else if (vessel instanceof Helicopter) {
                helicopterCount++;
            }
        }

        System.out.println("\n=== Статистика ===");
        System.out.println("Всего судов: " + aircrafts.size());
        System.out.println("Самолётов: " + planeCount);
        System.out.println("Вертолётов: " + helicopterCount);
    }
}