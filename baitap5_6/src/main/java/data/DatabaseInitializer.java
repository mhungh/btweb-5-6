package data;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Runs once when the web app starts: creates the Users table if it does not
 * exist and, when the table is empty, fills it with the 10 sample users from
 * /db/seed.sql. Existing data is never overwritten.
 */
public class DatabaseInitializer implements ServletContextListener {

    private static final int MAX_ATTEMPTS = 5;
    private static final long WAIT_MS = 3000;

    @Override
    public void contextInitialized(ServletContextEvent event) {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                initialize();
                return;
            } catch (SQLException | IOException e) {
                System.out.println("[DatabaseInitializer] attempt " + attempt + "/"
                        + MAX_ATTEMPTS + " failed: " + e.getMessage());
                if (attempt < MAX_ATTEMPTS) {
                    try {
                        Thread.sleep(WAIT_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        }
        System.out.println("[DatabaseInitializer] Could not initialise the database. "
                + "The app will still start; check DB_URL / DATABASE_URL.");
    }

    private void initialize() throws SQLException, IOException {
        try (Connection connection = DBUtil.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(readResource("/db/schema.sql"));

            try (ResultSet rs = statement.executeQuery("SELECT COUNT(*) FROM Users")) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    statement.execute(readResource("/db/seed.sql"));
                    System.out.println("[DatabaseInitializer] Users table was empty: inserted sample users.");
                }
            }
        }
    }

    private String readResource(String path) throws IOException {
        try (InputStream in = DatabaseInitializer.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IOException("Resource not found: " + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
