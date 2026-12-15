// Name: Robert Mensah | ID: 22454304 | Q2

import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("TX-1001-24", 12.0, true),
            new IntercityBus("IC-2002-24", 45, 30.0, "STC"),
            new VipBus("VIP-3003-24", 35, 40.0, "Metro Mass", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf(Locale.US, "20 km fare: GHS %.2f%n",
                    vehicle.calculateFare(20));
        }
    }
}
