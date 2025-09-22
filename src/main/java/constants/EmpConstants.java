package constants;

public class EmpConstants {
    private static final String DRIVER_NAME="com.mysql.cj.jdbc.Driver";
    private static final String URL="jdbc:mysql://localhost:3306/empmanagementsystem";
    private static final String USER="root";
    private static final String PASSWORD="root";

    public static String getDriverName() {
        return DRIVER_NAME;
    }
    public static String getURL() {
        return URL;
    }
    public static String getUser() {
        return USER;
    }
    public static String getPassword() {
        return PASSWORD;
    }


}
