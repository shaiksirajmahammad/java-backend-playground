package RequestDispatcher;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/firstServlet")
public class FirstServlet extends HttpServlet {




    @Override
    public void service(HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws ServletException, IOException {
        String name="siraj";

        RequestDispatcher requestDispatcher=servletRequest.getRequestDispatcher("/secondServlet");


        HttpSession httpSession=servletRequest.getSession();

        httpSession.setAttribute("name",name);
        httpSession.setMaxInactiveInterval(5000);
        requestDispatcher.forward(servletRequest,servletResponse);
        PrintWriter printWriter=servletResponse.getWriter();
        printWriter.println("response from 1st servlet");



    }


}
