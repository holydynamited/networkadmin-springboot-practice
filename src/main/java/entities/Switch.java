package entities;

public class Switch extends NetworkDevice {
    private int portsCount;
    private boolean isManaged;

    public Switch(int id, String brand, String model, double price, int portsCount, boolean isManaged) {
        super(id, brand, model, price);
        this.portsCount = portsCount;
        this.isManaged = isManaged;
    }

    public int getPortsCount() { return portsCount; }
    public boolean isManaged() { return isManaged; }

    public void setPortsCount(int portsCount) { this.portsCount = portsCount; }
    public void setManaged(boolean managed) { isManaged = managed; }

    @Override
    public String toString() {
        String type = isManaged ? "Managed" : "Simple";
        return super.toString() + " | Ports: " + portsCount + " | Type: " + type;
    }
}