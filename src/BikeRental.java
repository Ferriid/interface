public class BikeRental extends Rental implements Info{
    public BikeRental(Vehicle vehicle, String renterName) {
        super(vehicle, renterName);
    }

    @Override
    public void rentAnAuto() {

    }

    @Override
    public void printReceipt() {
        System.out.println(vehicle+", " + renterName);
    }

    @Override
    public void processRental() {
        System.out.println("You rent a bike");
    }
}
