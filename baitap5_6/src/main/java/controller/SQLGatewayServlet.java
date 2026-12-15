package controller;

import data.SQLGatewayDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

public class SQLGatewayServlet extends HttpServlet {

    private final SQLGatewayDAO sqlGatewayDAO = new SQLGatewayDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        String url = "/sql.jsp";

        if ("execute".equals(action)) {
            String sqlStatement = request.getParameter("sqlStatement");
            String sqlResult;

            try {
                sqlResult = sqlGatewayDAO.executeSql(sqlStatement);
            } catch (SQLException e) {
                sqlResult = "<p class=\"notice error\">Error executing the SQL statement:<br>"
                        + SQLGatewayDAO.escapeHtml(e.getMessage()) + "</p>";
            } catch (IllegalStateException e) {
                sqlResult = "<p class=\"notice error\">Cannot connect to the database:<br>"
                        + SQLGatewayDAO.escapeHtml(e.getMessage()) + "</p>";
            }

            HttpSession session = request.getSession();
            session.setAttribute("sqlResult", sqlResult);
            session.setAttribute("sqlStatement", sqlStatement);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
