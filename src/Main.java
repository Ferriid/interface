
public class Main {
    public static void main(String[] args) {

        Vehicle bmw = new Vehicle("bmw", "5");
        Vehicle audi = new Vehicle("audi", "7");

        Rental bike = new BikeRental(bmw, "Farid");
        Rental car = new CarRental(audi, "Amin");

         processRent(car);
        processRent(bike);

    }

    public static void processRent (Rental rental) {
        rental.rentAnAuto();
        if (rental instanceof Secure) {
            System.out.println("Your auto is secure ");
        }
        else {
            System.out.println("Your auto not secure");
        }
    }
}