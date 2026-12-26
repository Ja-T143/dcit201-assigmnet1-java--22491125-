
public class vehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Accra-Circle"),
            new Taxi("GR-5678-24", 8.0, true),
            new IntercityBus("GR-9012-24", 50, 20.0, "STC"),
            new vipbus("GR-3456-24", 40, 30.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
}