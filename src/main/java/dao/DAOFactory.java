package dao;

public class DAOFactory {

    public enum TypeDAO {
        MySQL
    }

    public static INetworkDevicesDao getDAOInstance(TypeDAO type) {
        if (type == TypeDAO.MySQL) {
            return new NetworkDeviceSQLDAO();
        }
        return null;
    }
}