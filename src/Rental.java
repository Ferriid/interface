import java.util.SplittableRandom;

public abstract class Rental {
    public abstract void rentAnAuto ();

    public Vehicle vehicle;
    public String renterName;

    public Rental (Vehicle vehicle, String renterName){
        this.vehicle=vehicle;
        this.renterName = renterName;
    }

    public abstract void processRental();


}
