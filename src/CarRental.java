public class CarRental extends Rental implements Info, Secure{
    public CarRental(Vehicle vehicle, String renterName) {
        super(vehicle, renterName);
    }

    @Override
    public void rentAnAuto() {

    }
    public void printReceipt() {
        System.out.println(vehicle+", " + renterName);
    }
    @Override
    public void processRental() {
        System.out.println("You rent a car");
    }
}
