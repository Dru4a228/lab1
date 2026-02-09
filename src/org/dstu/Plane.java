package org.dstu;

public class Plane extends Aircraft implements AircraftOperations{

    public Plane(String model, String manufacturer, int payload, double speed) {
        super(model, manufacturer, payload, speed);
    }

    public static Plane fromCSV(String[] data) {
        if (data.length != 4){
            throw new IllegalArgumentException("Для самолёта нужно 4 поля в CSV");
        }
        return new Plane(
                data[0].trim(),
                data[1].trim(),
                Integer.parseInt(data[2].trim()),
                Double.parseDouble(data[3].trim())
        );
    }

    @Override
    public void land() {
        System.out.println("Самолёт" + getModel() + "приземлился.");
    }

    @Override
    public double calculateFlightTime(double distance) {
        return distance/getSpeed();
    }

    @Override
    public void getTechnicalSpecifications() {
        System.out.println("Модель самолёта: " + getModel());
        System.out.println("Фирма: " + getManufacturer());
        System.out.println("Грузоподъёмность: " + getPayload());
        System.out.println("Максимальная скорость: " + getSpeed());
    }

    @Override
    public int compareTo(Object o) {
        ;
    }
}
