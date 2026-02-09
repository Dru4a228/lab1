package org.dstu;

public abstract class Aircraft implements Comparable {
    private String model;
    private String manufacturer;
    private double speed; // скорость км/ч
    private int payload; //грузоподъёмность в тоннах

    public Aircraft(String model, String manufacturer, int payload, double speed) {
        this.model = model;
        this.manufacturer = manufacturer;
        this.payload = payload;
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        if (speed > 0) {
            this.speed = speed;
        } else {
            this.speed = 0;
        }
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getPayload() {
        return payload;
    }

    public void setPayload(int payload) {
        if (payload > 0) {
            this.payload = payload;
        } else {
            this.payload = 0;
        }
    }

    public void displayInfo() {
        System.out.println("Модель самолёта: " + getModel());
        System.out.println("Фирма: " + getManufacturer());
        System.out.println("Грузоподъёмность: " + getPayload());
        System.out.println("Максимальная скорость: " + getSpeed());
    }


    @Override
    public int compareTo(Aircraft other) {
        return this.model.compareTo(other.model);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aircraft aircraft = (Aircraft) obj;
        return model.equals(aircraft.model) &&
                manufacturer.equals(aircraft.manufacturer);

    }
}
