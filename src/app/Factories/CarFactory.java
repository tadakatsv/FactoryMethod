package app.Factories;

import app.Models.Car;
import app.Enums.EngineType;
import app.Models.Transport;

import java.util.Scanner;

public class CarFactory extends TransportFactory {
    @Override
    public Transport createTransport() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Creation of car");
        System.out.println("type brand: ");
        String brand = scanner.nextLine();

        System.out.println("type model: ");
        String model = scanner.nextLine();

        System.out.println("type doorsQuantity: ");
        int doorsQuantity = scanner.nextInt();
        scanner.nextLine();//Аномалия какая-то, только ИИ помог понять что случилось

        for (EngineType type : EngineType.values()) {
            System.out.println("- " + type);
        }
        System.out.println("type on of the EngineTypes");
        String engineTypeString = scanner.nextLine().toUpperCase();
        EngineType engineType = EngineType.valueOf(engineTypeString);

        return new Car(brand,model,doorsQuantity,engineType);
    }
}
