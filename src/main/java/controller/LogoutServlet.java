package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout-servlet")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false); // don’t create if not exists
        if (session != null) {
            session.invalidate(); // clear session
        }

        // Redirect to login page after logout
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}
