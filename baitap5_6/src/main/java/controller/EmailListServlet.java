package controller;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import business.User;
import data.UserDB;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String url = "/email.jsp";
        
        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }
       // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/email.jsp";    // the "join" page
        } 
        else if (action.equals("add")) {
            String message = "";
            // get parameters from the request
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            // store data in User object
            User user = new User(email, firstName, lastName);
            // validate the parameters
            if (UserDB.emailExists(user.getEmail())) {
                message = "This email address already exists.<br>" +
                          "Please enter another email address.";
                url = "/email.jsp";
            }
            else if (UserDB.insert(user) == 0) {
                message = "Sorry, we could not save your details.<br>" +
                          "Please try again.";
                url = "/email.jsp";
            }
            else {
                message = "";
                url = "/thanks.jsp";
            }
            request.setAttribute("user", user);
            request.setAttribute("message", message);
        }
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override 
    protected  void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
            doPost (request, response);
        }
}