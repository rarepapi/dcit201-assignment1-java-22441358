
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3, "Madina"),
            new Taxi("GT-2345-24", 10, true),
            new IntercityBus("GT-3456-24", 45, 20, "Transit"),
            new VipBus("GT-4567-24", 30, 20, "Transit", true)
        };
        for (Vehicle v : vehicles)
            System.out.printf(java.util.Locale.US, "%s | 20 km: GHS %.2f%n", v.getDetails(), v.calculateFare(20));
    }
}
