package app.Factories;

import app.Models.Plane;
import app.Enums.PlaneType;
import app.Models.Transport;

import java.util.Scanner;

public class PlaneFactory extends TransportFactory {
    @Override
    public Transport createTransport() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Creation of plane");
        System.out.println("type brand: ");
        String brand = scanner.nextLine();

        System.out.println("type model: ");
        String model = scanner.nextLine();

        System.out.println("type capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();//Аномалия какая-то, только ИИ помог понять что случилось

        for (PlaneType type : PlaneType.values()) {
            System.out.println("- " + type.getType());
        }
        System.out.println("type on of the PlaneTypes");
        PlaneType planeType = PlaneType.valueOf(scanner.nextLine().toUpperCase());

        return new Plane(brand,model,capacity,planeType);
    }
}
