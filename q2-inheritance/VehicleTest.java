// Name: Maron Kabukuor Amenyah
// Student ID: 22487509
// Question: 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.0, true),
            new IntercityBus("AS-4321-22", 50, 20.0, "Intercity Express"),
            new VipBus("GW-8765-25", 30, 20.0, "VIP Travels", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}