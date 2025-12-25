package app.Models;

import app.Enums.EngineType;

public class Car implements Transport {
    String brand;
    String model;
    int doorsQuantity;
    EngineType engineType;

    @Override
    public String toString() {
        return """
             Car
            ├ Brand        : %s
            ├ Model        : %s
            ├ Doors        : %d
            └ Engine type  : %s
            """.formatted(
                brand,
                model,
                doorsQuantity,
                engineType.getDescription()
        );
    }


    public Car(String brand, String model, int doorsQuantity, EngineType engineType) {
        this.brand = brand;
        this.model = model;
        this.doorsQuantity = doorsQuantity;
        this.engineType = engineType;
    }

    @Override
    public void move() {
        System.out.println("*car driving*");
    }
}
