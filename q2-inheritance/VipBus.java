// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 2: Inheritance (Transport Fares)

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        // super is IntercityBus, which inherits its fare from Vehicle
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
