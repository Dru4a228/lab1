package org.dstu;

public class Helicopter extends Aircraft implements AircraftOperations{

    public Helicopter(String model, String manufacturer, int payload, double speed) {
        super(model, manufacturer, payload, speed);
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }

    public static Helicopter fromCSV(String[] data) {
        if (data.length != 4){
            throw new IllegalArgumentException("Для вертолёта нужно 4 поля в CSV");
        }
        return new Helicopter(
                data[0].trim(),
                data[1].trim(),
                Integer.parseInt(data[2].trim()),
                Double.parseDouble(data[3].trim())
        );
    }

    @Override
    public void land() {
        System.out.println("Вертолёт приземлился.");
    }

    @Override
    public double calculateFlightTime(double distance) {
        return distance/getSpeed();
    }

    @Override
    public void getTechnicalSpecifications() {
        System.out.println("Модель вертолёта: " + getModel());
        System.out.println("Фирма: " + getManufacturer());
        System.out.println("Грузоподъёмность: " + getPayload());
        System.out.println("Максимальная скорость: " + getSpeed());
    }

}
