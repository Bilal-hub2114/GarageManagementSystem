public class Vehicle {
    private int id;
    private int customerId;
    private String plateNumber;
    private String brand;
    private String model;
    private int mileage;

public Vehicle(){

}
    public Vehicle(int id, int customerId, String plateNumber, String brand, String model, int mileage) {
        this.id = id;
        this.customerId = customerId;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.mileage = mileage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
}
