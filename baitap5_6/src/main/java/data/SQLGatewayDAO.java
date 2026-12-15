package data;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLGatewayDAO {

    /** Set SQL_GATEWAY_READONLY=true to allow SELECT statements only (recommended for public demos). */
    private static boolean isReadOnly() {
        return "true".equalsIgnoreCase(System.getenv("SQL_GATEWAY_READONLY"));
    }

    public String executeSql(String sqlStatement) throws SQLException {
        String sqlResult = "";
        sqlStatement = sqlStatement == null ? "" : sqlStatement.trim();

        if (sqlStatement.isEmpty()) {
            return "<p class=\"notice error\">Please enter a SQL statement.</p>";
        }

        boolean isSelect = sqlStatement.regionMatches(true, 0, "select", 0, 6);
        if (isReadOnly() && !isSelect) {
            return "<p class=\"notice error\">This server is read-only: only SELECT statements are allowed.</p>";
        }

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            if (isSelect) {
                try (ResultSet resultSet = statement.executeQuery(sqlStatement)) {
                    sqlResult = getHtmlTable(resultSet);
                }
            } else {
                int i = statement.executeUpdate(sqlStatement);
                if (i == 0) { // a DDL statement
                    sqlResult = "<p class=\"notice success\">The statement executed successfully.</p>";
                } else { // an INSERT, UPDATE, or DELETE statement
                    sqlResult = "<p class=\"notice success\">The statement executed successfully.<br>"
                            + i + " row(s) affected.</p>";
                }
            }
        }
        return sqlResult;
    }

    public static String getHtmlTable(ResultSet results) throws SQLException {
        StringBuilder htmlTable = new StringBuilder();
        ResultSetMetaData metaData = results.getMetaData();
        int columnCount = metaData.getColumnCount();
        int rowCount = 0;
        htmlTable.append("<div class=\"table-wrap\"><table class=\"result-table\">");

        htmlTable.append("<thead><tr>");
        for (int i = 1; i <= columnCount; i++) {
            htmlTable.append("<th>");
            htmlTable.append(escapeHtml(metaData.getColumnName(i)));
            htmlTable.append("</th>");
        }
        htmlTable.append("</tr></thead><tbody>");

        while (results.next()) {
            rowCount++;
            htmlTable.append("<tr>");
            for (int i = 1; i <= columnCount; i++) {
                String value = results.getString(i);
                if (value == null) {
                    htmlTable.append("<td class=\"null\">NULL</td>");
                } else {
                    htmlTable.append("<td>");
                    htmlTable.append(escapeHtml(value));
                    htmlTable.append("</td>");
                }
            }
            htmlTable.append("</tr>");
        }
        htmlTable.append("</tbody></table></div>");
        htmlTable.append("<p class=\"row-count\">").append(rowCount).append(" row(s)</p>");
        return htmlTable.toString();
    }

    /** Escapes text so database values / error messages cannot inject HTML into the page. */
    public static String escapeHtml(String text) {
        if (text == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(text.length() + 16);
        for (char c : text.toCharArray()) {
            switch (c) {
                case '&' -> sb.append("&amp;");
                case '<' -> sb.append("&lt;");
                case '>' -> sb.append("&gt;");
                case '"' -> sb.append("&quot;");
                case '\'' -> sb.append("&#39;");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }

    public static Connection getConnection() throws SQLException {
        return DBUtil.getConnection();
    }
}
