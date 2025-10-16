package com.jenkinsdemo;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h2>Hello from Jenkins Deployment!</h2>");
        response.getWriter().println("<p>Continuous Delivery successful 🚀</p>");
    }
}
