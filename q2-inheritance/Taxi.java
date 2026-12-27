// Name: Elwina Gmah | Student ID: 22488314 | Question 2

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normalFare = super.calculateFare(km);
        if (airConditioned) {
            return normalFare * 1.20;
        }
        return normalFare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + " | A/C: " + acStatus;
    }
}


