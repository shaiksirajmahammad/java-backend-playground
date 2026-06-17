package DB;

import com.sun.net.httpserver.Request;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
@WebServlet("/db")
public class MySqlDB extends HttpServlet {
    public void service(HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws ServletException, IOException {
        PreparedStatement statement=null;
        Connection connection=null;
        Util util=new Util();
        try {
            HttpSession session=servletRequest.getSession(false);
            util.loadDriver();
            connection=util.establishConnection();


            String query="insert into Employee (username, password, phone_number) values(?,?,?) ";
            statement=connection.prepareStatement(query);
            statement.setString(1,(String)session.getAttribute("username"));
            statement.setString(2,(String)session.getAttribute("password"));
            statement.setString(3,(String)session.getAttribute("phone"));
            int count=statement.executeUpdate();
            if(count!=0){
                servletRequest.setAttribute(
                        "message",
                        "Data added successfully to database"
                );
            }
            else{
                servletRequest.setAttribute(
                        "message",
                        "Data not added to database"
                );
            }




        }
        catch (ClassNotFoundException | SQLException e){
            System.out.println(e.getMessage());
        }
        finally {
            try {
                util.closeResource(connection, statement);
                RequestDispatcher requestDispatcher = servletRequest.getRequestDispatcher("/response.jsp");
                requestDispatcher.forward(servletRequest, servletResponse);
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
