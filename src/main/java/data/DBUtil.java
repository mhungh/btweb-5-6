package data;

import java.net.URI;
import java.net.URISyntaxException;
import java.sql.*;

public class DBUtil {

    /**
     * Connection settings are read from environment variables, in this order:
     *   1. DB_URL (+ DB_USER, DB_PASSWORD)  - a JDBC url, e.g. jdbc:postgresql://localhost:5432/howtojdbc
     *   2. DATABASE_URL                     - the url Render gives you, e.g. postgres://user:pass@host/db
     *   3. localhost defaults (local development)
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error loading the database driver.", e);
        }

        String dbUrl = System.getenv("DB_URL");
        String databaseUrl = System.getenv("DATABASE_URL");

        if (dbUrl == null && databaseUrl != null && !databaseUrl.isBlank()) {
            return connectFromDatabaseUrl(databaseUrl.trim());
        }

        return DriverManager.getConnection(
                env("DB_URL", "jdbc:postgresql://localhost:5432/howtojdbc"),
                env("DB_USER", "postgres"),
                env("DB_PASSWORD", "kgpoic5g"));
    }

    /** Accepts either a ready-made jdbc: url or the postgres://user:pass@host:port/db form. */
    private static Connection connectFromDatabaseUrl(String databaseUrl) throws SQLException {
        if (databaseUrl.startsWith("jdbc:")) {
            return DriverManager.getConnection(databaseUrl,
                    env("DB_USER", "postgres"), env("DB_PASSWORD", ""));
        }
        try {
            URI uri = new URI(databaseUrl);
            String host = uri.getHost();
            int port = uri.getPort() == -1 ? 5432 : uri.getPort();
            String user = env("DB_USER", "postgres");
            String password = env("DB_PASSWORD", "");
            if (uri.getUserInfo() != null) {
                String[] parts = uri.getUserInfo().split(":", 2);
                user = parts[0];
                password = parts.length > 1 ? parts[1] : "";
            }

            StringBuilder jdbc = new StringBuilder("jdbc:postgresql://")
                    .append(host).append(':').append(port).append(uri.getPath());

            // Render's internal hostname has no dot (no SSL needed);
            // the external hostname (xxx.render.com) requires SSL.
            String sslMode = System.getenv("DB_SSLMODE");
            if (sslMode == null && host != null && host.contains(".")) {
                sslMode = "require";
            }
            if (sslMode != null && !sslMode.isBlank()) {
                jdbc.append("?sslmode=").append(sslMode);
            }
            return DriverManager.getConnection(jdbc.toString(), user, password);
        } catch (URISyntaxException e) {
            throw new SQLException("DATABASE_URL is not a valid URL.", e);
        }
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null ? value : defaultValue;
    }

    public static void closeStatement(Statement s) {
        try {
            if (s != null) {
                s.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    
    public static void closePreparedStatement(Statement ps) {
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void closeResultSet(ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
