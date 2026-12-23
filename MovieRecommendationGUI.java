import javax.swing.*;
// Import AWT components for layout management
import java.awt.*;
// Import JDBC classes for database connectivity
import java.sql.*;
public class MovieRecommendationGUI {
    public static void main(String[] args) {
        // Create the main window
        JFrame frame = new JFrame("Movie Recommendation System");
        // Create labels
        JLabel titleLabel = new JLabel("MOVIE RECOMMENDATION SYSTEM");
        JLabel genreLabel = new JLabel("Select Genre:");
        JLabel languageLabel = new JLabel("Select Language:");
        // Store available movie genres
        String[] genres = {
            "Sci-Fi",
            "Comedy",
            "Thriller",
            "Drama",
            "Romance",
            "Action"
        };
        // Store available movie languages
        String[] languages = {
            "English",
            "Hindi",
            "Malayalam",
            "Kannada"
        };

        // Create dropdown boxes for genre and language
        JComboBox<String> genreBox = new JComboBox<>(genres);
        JComboBox<String> languageBox = new JComboBox<>(languages);

        // Create the Recommend button
        JButton recommendButton = new JButton("Recommend");

        // Create a text area to display movie results
        JTextArea resultArea = new JTextArea(10, 35);

        // Prevent the user from editing the result area
        resultArea.setEditable(false);

        // Add a scroll bar to the text area
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Arrange GUI components using FlowLayout
        frame.setLayout(new FlowLayout());

        // Add components to the window
        frame.add(titleLabel);
        frame.add(genreLabel);
        frame.add(genreBox);
        frame.add(languageLabel);
        frame.add(languageBox);
        frame.add(recommendButton);
        frame.add(scrollPane);

        // Execute this code when the Recommend button is clicked
        recommendButton.addActionListener(e -> {

            // Get the selected genre and language
            String genre = (String) genreBox.getSelectedItem();
            String language = (String) languageBox.getSelectedItem();

            // Clear the previous results
            resultArea.setText("");

            try {

                // Connect to the Oracle database
                Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/orcl",
                    "YOUR_ORACLE_USERNAME",
                    "YOUR_ORACLE_PASSWORD"
                );

                // Prepare an SQL query to find matching movies
                String query = "SELECT title, rating FROM movies " +
                               "WHERE genre = ? AND language = ?";

                // Create PreparedStatement to execute the query
                PreparedStatement pst = con.prepareStatement(query);

                // Set the selected genre in the first placeholder
                pst.setString(1, genre);

                // Set the selected language in the second placeholder
                pst.setString(2, language);

                // Execute the query and store the results
                ResultSet rs = pst.executeQuery();

                // Check whether any matching movie is found
                boolean found = false;

                // Read each matching movie from the result
                while (rs.next()) {

                    // A matching movie has been found
                    found = true;

                    // Display the movie title and rating
                    resultArea.append(
                        rs.getString("title") +
                        "    Rating: " +
                        rs.getDouble("rating") +
                        "\n"
                    );
                }

                // Display a message if no matching movie exists
                if (!found) {
                    resultArea.setText("No movies found.");
                }

                // Close the database connection
                con.close();

            } catch (Exception ex) {

                // Display an error if database operations fail
                resultArea.setText("Database error:\n" + ex);
            }
        });

        // Set the window width and height
        frame.setSize(600, 500);

        // Close the application when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display the window
        frame.setVisible(true);
    }
}
