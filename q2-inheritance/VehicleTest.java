
// Student: Frank Atsu Zuh
// Student ID: 22481847
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

                new Trotro("GR-1234-24", 15, 5.0,
                        "Madina - Accra"),

                new Taxi("GR-5678-25", 20.0, true),

                new IntercityBus("AS-1234-24", 50, 30.0,
                        "STC"),

                new VipBus("GT-9876-26", 35, 50.0,
                        "VIP Jeoun", true)
        };

        System.out.println("===== TRANSPORT FARE SYSTEM =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
        }
    }
}
