package form;

public class addSwitchForm {
    private String brand;
    private String model;
    private double price;
    private int portsCount;
    private boolean managed; // Це галочка (true/false)

    public addSwitchForm() {
    }

    // Геттери та Сеттери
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getPortsCount() {
        return portsCount;
    }

    public void setPortsCount(int portsCount) {
        this.portsCount = portsCount;
    }

    public boolean isManaged() {
        return managed;
    }

    public void setManaged(boolean managed) {
        this.managed = managed;
    }
}