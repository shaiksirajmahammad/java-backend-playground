package Servlets;

import Entity.Employee;
import com.mysql.cj.Session;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/signup")
public class SignUpServlet extends HttpServlet {


    @Override
    public void doPost(HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws ServletException, IOException {
        String username=servletRequest.getParameter("username");
        String password=servletRequest.getParameter("password");
        String phone=servletRequest.getParameter("phoneNumber");
//        Employee employee=new Employee();
//        employee.setUsername(username);
//        employee.setUsername(password);
//        employee.setPhone(phone);
        HttpSession session=servletRequest.getSession();
        session.setAttribute("username",username);
        session.setAttribute("password",password);
        session.setAttribute("phone",phone);
        RequestDispatcher requestDispatcher=servletRequest.getRequestDispatcher("/db");
        requestDispatcher.forward(servletRequest,servletResponse);
    }


}
