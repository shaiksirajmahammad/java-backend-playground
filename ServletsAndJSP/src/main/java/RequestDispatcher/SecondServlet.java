package RequestDispatcher;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/secondServlet")
public class SecondServlet extends HttpServlet {


    @Override
    public void service(HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws ServletException, IOException {
        HttpSession httpSession=servletRequest.getSession(false);
        String name=(String) httpSession.getAttribute("name");
        PrintWriter printWriter=servletResponse.getWriter();
        printWriter.println("response from 2nd servlet to "+name);


    }


}
