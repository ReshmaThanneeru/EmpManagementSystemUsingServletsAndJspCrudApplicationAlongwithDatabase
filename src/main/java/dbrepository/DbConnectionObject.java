package dbrepository;

import constants.EmpConstants;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionObject {
    public static String driverName;
    public static String url;
    public static String user;
    public static String password;

    static {
        driverName = EmpConstants.getDriverName();
        url = EmpConstants.getURL();
        user = EmpConstants.getUser();
        password = EmpConstants.getPassword();
    }

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        //load the driver
        Class.forName(driverName);
        //get the connection from the database
        Connection connection = DriverManager.getConnection(url, user, password);
        //check the connection created or not
        if (connection != null) {
            return connection;
        }
        return null;
    }
}

//    Connection conn;
//
//    {
//        try {
//            conn = DriverManager.getConnection(driverName,url,user);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

