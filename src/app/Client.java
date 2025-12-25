package app;

import app.Factories.CarFactory;
import app.Factories.PlaneFactory;

public class Client {
    public static void main(String[] args) {
        run();
    }
    static void run(){
        CarFactory carFactory = new CarFactory();
        PlaneFactory planeFactory = new PlaneFactory();

        var car1 = carFactory.createTransport();
        var plane1 = planeFactory.createTransport();

        System.out.println("Demonstration of moving:");
        car1.move();
        plane1.move();

        System.out.println(car1);
        System.out.println(plane1);
    }
}
