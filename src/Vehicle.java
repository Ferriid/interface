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

    public String getId() {
        return id;
    }

    public Vehicle setId(String id) {
        this.id = id;
        return this;
    }

    public String getModel() {
        return model;
    }

    public Vehicle setModel(String model) {
        this.model = model;
        return this;
    }


}
