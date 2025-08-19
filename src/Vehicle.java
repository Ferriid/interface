public class Vehicle {
    private String id;
    private String model;


    public Vehicle(String model, String id) {
        if (id.length()!=1 || model.matches("[A-Z]") || model.length()>12) {
            throw new RuntimeException("Yanlish daxil etme");
        }
        else {
            this.model=model;
            this.id=id;
        }

    }

}
