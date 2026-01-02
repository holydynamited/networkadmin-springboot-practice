package entities;

public class Router extends NetworkDevice {
    private int ping;
    private int port;

    public Router(int id, String brand, String model, double price, int ping, int port) {
        super(id, brand, model, price);
        this.ping = ping;
        this.port = port;
    }

    public int getPing() { return ping; }
    public int getPort() { return port; }

    public void setPing(int ping) { this.ping = ping; }
    public void setPort(int port) { this.port = port; }

    @Override
    public String toString() {
        return super.toString() + " | Ping: " + ping + "ms | Port: " + port;
    }
}