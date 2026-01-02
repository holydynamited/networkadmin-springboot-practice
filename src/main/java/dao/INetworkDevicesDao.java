package dao;

import entities.Router;
import entities.Switch;
import java.util.List;


public interface INetworkDevicesDao {
    void createRouter(String brand, String model, double price, int ping, int port);
    void createSwitch(String brand, String model, double price, int ports, boolean isManaged);

    List<Router> getAllRouters();
    List<Switch> getAllSwitches();
    List<Router> getBadRouters(int minPing);

    void updateRouterPing(int id, int ping);
    void deleteDevice(int id);
}