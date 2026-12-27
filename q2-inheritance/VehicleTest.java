// Name: Elwina Gmah | Student ID: 22488314 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle");
        vehicles[1] = new Taxi("GW-5678-23", 10.0, true);
        vehicles[2] = new IntercityBus("GS-9012-22", 45, 25.0, "STC");
        vehicles[3] = new VipBus("GT-3456-25", 30, 35.0, "VIP Jeoun", true);

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            System.out.println(v.getDetails() + " | 20km Fare: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}

  

