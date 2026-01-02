package entities;

public abstract class NetworkDevice {
    private int id;
    private String brand;
    private String model;
    private double price;

    public NetworkDevice(int id, String brand, String model, double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }

    public void setId(int id) { this.id = id; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "ID:" + id + " | " + brand + " " + model + " | $" + price;
    }
}