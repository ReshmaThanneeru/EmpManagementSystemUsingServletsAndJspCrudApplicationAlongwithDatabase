package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@WebServlet("/welcome-servlet")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("empId") != null) {
            // Set attributes to be used in welcome.jsp
            String empId = (String) session.getAttribute("empId");
            String email = (String) session.getAttribute("email");

            request.setAttribute("empId", empId);
            request.setAttribute("email", email);

            // Forward to welcome.jsp
            request.getRequestDispatcher("Welcome.jsp").forward(request, response);
        } else {
            // Redirect to login if session is invalid
            response.sendRedirect("login.jsp");
        }
    }

    // Optional: keep doPost if you want to support POST too
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        doGet(request, response); // reuse the logic
    }
}
