import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MovieDAO {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/orcl",
                "YOUR_ORACLE_USERNAME",
                "YOUR_ORACLE_PASSWORD"
            );

            String query = "SELECT * FROM movies";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                    rs.getInt("movie_id") + "  " +
                    rs.getString("title") + "  " +
                    rs.getString("genre") + "  " +
                    rs.getString("language") + "  " +
                    rs.getDouble("rating")
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error!");
            System.out.println(e);
        }
    }
}