public class BikeRental extends Rental implements Info{
    public BikeRental(Vehicle vehicle, String renterName) {

        super(vehicle, renterName);
    }

    @Override
    public void rentAnAuto() {
        System.out.println("You rent a bike..");
        printReceipt();
    }

    @Override
    public void printReceipt() {
        System.out.println(vehicle.getModel()+", " +vehicle.getId() +" - " + renterName);
    }


}
