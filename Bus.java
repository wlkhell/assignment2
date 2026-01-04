public class Bus extends Vehicle implements Servicable {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.03) + (passengerCapacity * 50);
    }

    @Override
    public void performService() {
        System.out.println("Servicing Bus " + getModel() + ": Checking air brakes and hydraulic systems.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 25000;
    }

    @Override
    public String toString() {
        return super.toString() + ", Type: Bus, Capacity: " + passengerCapacity;
    }
}