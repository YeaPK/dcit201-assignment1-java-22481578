// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 2: Inheritance (Transport Fares)

public class Taxi extends Vehicle {

    private static final int TAXI_CAPACITY = 4;

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        // The caller does not choose the capacity: a taxi always has 4
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20; // 20% more
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
