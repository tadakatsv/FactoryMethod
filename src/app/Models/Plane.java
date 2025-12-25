package app.Models;

import app.Enums.PlaneType;

public class Plane implements Transport {
    String brand;
    String model;
    int capacity;
    PlaneType planeType;

    @Override
    public String toString() {
        return """
             Plane
            ├ Brand        : %s
            ├ Model        : %s
            ├ Capacity     : %d
            └ Plane type   : %s
            """.formatted(
                brand,
                model,
                capacity,
                planeType
        );
    }


    public Plane(String brand, String model, int capacity, PlaneType planeType) {
        this.brand = brand;
        this.model = model;
        this.capacity = capacity;
        this.planeType = planeType;
    }

    @Override
    public void move() {
        System.out.println("*plane flying*");
    }
}
