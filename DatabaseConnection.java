import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/orcl",
                "YOUR_ORACLE_USERNAME",
                "YOUR_ORACLE_PASSWORD"
            );

            System.out.println("Database connected successfully!");

            con.close();

        } catch (Exception e) {

            System.out.println("Connection failed!");
            System.out.println(e);
        }
    }
}
