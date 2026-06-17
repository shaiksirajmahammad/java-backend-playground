package Servelets;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/signup")
public class SignUpServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String username=request.getParameter("username");
        String age=request.getParameter("age");
        String city=request.getParameter("city");
//        PrintWriter writer= response.getWriter();
//        writer.println("user with username "+username+" and age "+age+" registered successfully");
        response.sendRedirect("success.jsp");



    }
}
