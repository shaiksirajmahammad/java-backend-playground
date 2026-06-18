package Servlet;

import Entity.AppUser;
import Service.AppUserService;
import com.sun.net.httpserver.HttpServer;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/appuser")
public class userServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username=req.getParameter("username");
        String password=req.getParameter("password");
        AppUser appUser=new AppUser();
        AppUserService appUserService=new AppUserService();
        appUser.setUsername(username);
        appUser.setPassword(password);
        try {
            appUserService.AddUser(appUser);

            req.setAttribute("user", appUser);

        }
        catch (SQLException e){
            req.setAttribute("user","failed to add to db");
        }
        finally {
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("response.jsp");
            requestDispatcher.forward(req, resp);
        }



    }
}
