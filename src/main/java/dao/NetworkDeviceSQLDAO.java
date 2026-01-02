package dao;

import entities.Router;
import entities.Switch;
import utils.DbConnect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NetworkDeviceSQLDAO implements INetworkDevicesDao {

    private Connection getConnection() throws SQLException {
        return DbConnect.getConnection();
    }

    @Override
    public void createRouter(String brand, String model, double price, int ping, int port) {
        String sqlDevice = "INSERT INTO network_device (brand, model, price) VALUES (?, ?, ?)";
        String sqlRouter = "INSERT INTO router (device_id, ping, port) VALUES (?, ?, ?)";

        Connection conn = null;
        try {
            conn = getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);

            PreparedStatement psDevice = conn.prepareStatement(sqlDevice, Statement.RETURN_GENERATED_KEYS);
            psDevice.setString(1, brand);
            psDevice.setString(2, model);
            psDevice.setDouble(3, price);
            psDevice.executeUpdate();

            ResultSet rs = psDevice.getGeneratedKeys();
            int newId = 0;
            if (rs.next()) newId = rs.getInt(1);

            PreparedStatement psRouter = conn.prepareStatement(sqlRouter);
            psRouter.setInt(1, newId);
            psRouter.setInt(2, ping);
            psRouter.setInt(3, port);
            psRouter.executeUpdate();

            conn.commit();
            System.out.println("Router added ID: " + newId);

        } catch (SQLException e) {
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @Override
    public void createSwitch(String brand, String model, double price, int ports, boolean isManaged) {
        String sqlDevice = "INSERT INTO network_device (brand, model, price) VALUES (?, ?, ?)";
        String sqlSwitch = "INSERT INTO switch_device (device_id, ports_count, is_managed) VALUES (?, ?, ?)";

        Connection conn = null;
        try {
            conn = getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);

            PreparedStatement psDevice = conn.prepareStatement(sqlDevice, Statement.RETURN_GENERATED_KEYS);
            psDevice.setString(1, brand);
            psDevice.setString(2, model);
            psDevice.setDouble(3, price);
            psDevice.executeUpdate();

            ResultSet rs = psDevice.getGeneratedKeys();
            int newId = 0;
            if (rs.next()) newId = rs.getInt(1);

            PreparedStatement psSwitch = conn.prepareStatement(sqlSwitch);
            psSwitch.setInt(1, newId);
            psSwitch.setInt(2, ports);
            psSwitch.setBoolean(3, isManaged);
            psSwitch.executeUpdate();

            conn.commit();
            System.out.println("Switch added ID: " + newId);
        } catch (SQLException e) {
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @Override
    public List<Router> getAllRouters() {
        List<Router> list = new ArrayList<>();
        String sql = "SELECT n.id, n.brand, n.model, n.price, r.ping, r.port FROM router r JOIN network_device n ON r.device_id = n.id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Router(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getDouble("price"),
                        rs.getInt("ping"),
                        rs.getInt("port")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Switch> getAllSwitches() {
        List<Switch> list = new ArrayList<>();
        String sql = "SELECT n.id, n.brand, n.model, n.price, s.ports_count, s.is_managed FROM switch_device s JOIN network_device n ON s.device_id = n.id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Switch(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getDouble("price"),
                        rs.getInt("ports_count"),
                        rs.getBoolean("is_managed")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Router> getBadRouters(int minPing) {
        List<Router> list = new ArrayList<>();
        String sql = "SELECT n.id, n.brand, n.model, n.price, r.ping, r.port FROM router r JOIN network_device n ON r.device_id = n.id WHERE r.ping > ?";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, minPing);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Router(
                            rs.getInt("id"),
                            rs.getString("brand"),
                            rs.getString("model"),
                            rs.getDouble("price"),
                            rs.getInt("ping"),
                            rs.getInt("port")
                    ));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateRouterPing(int id, int ping) {
        String sql = "UPDATE router SET ping = ? WHERE device_id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ping);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Ping updated.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteDevice(int id) {
        String sql = "DELETE FROM network_device WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Device " + id + " deleted.");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}