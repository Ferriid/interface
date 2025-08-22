public class CarRental extends Rental implements Info, Secure{
    public CarRental(Vehicle vehicle, String renterName) {
        super(vehicle, renterName);
    }

    @Override
    public void rentAnAuto() {
        System.out.println("You rent a car..");
        printReceipt();
    }
    public void printReceipt() {

        System.out.println(vehicle.getModel()+", " +vehicle.getId() +" - " + renterName);
    }

}
