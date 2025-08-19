import java.lang.invoke.VarHandle;

public class Main {
    public static void main(String[] args) {

    Vehicle vehicle = new Vehicle("bmw", "5");
    Rental rental = new BikeRental(vehicle, "Farid");


        rental.processRental();
}
}