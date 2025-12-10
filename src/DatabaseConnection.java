import java.sql.Connection;
import java.sql.DriverManager; //Manages JDBC drivers + gives connections.
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL  = "jdbc:mysql://localhost:3306/unidb"; //protocol+location+port+database name
    private static final String USER = "root";
    private static final String PASS = "Info2023";

    public static Connection get() throws SQLException { //something fails ---> caller must handle the error
        return DriverManager.getConnection(URL, USER, PASS); //connection other classes can use
    }
}
