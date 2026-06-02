package com.jdbc;
import java.sql.*;
public class project1 {
    public static void main(String[] args) {
        Util util=new Util();
        Statement statement=null;
        Connection connection=null;
        try {
            //load and register the driver
            util.loadDriver();

            //establish the connection
            connection=util.establishConnection();

            //create the statement
            statement = connection.createStatement();

            //execute the query

            String query2 = "select * from studentInfo";
            boolean status = statement.execute(query2);
            if (!status) {
                int output = insert(query2, statement);

                //process the result
                if (output == 0) {
                    System.out.println("no rows get effected");


                } else {
                    System.out.println(output + " rows get effected");

                }
            } else {
                ResultSet resultSet = select(query2, statement);

                // process the result
                while (resultSet.next()) {
                    System.out.println(resultSet.getInt(1) + " " + resultSet.getString(2));

                }
                resultSet.close();
            }




        }
        catch (ClassNotFoundException | SQLException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
        finally {
            try {
                //close the resources

                assert statement != null;
                util.closeResources(connection,statement);
            }
            catch (SQLException e){
                System.out.println(e.getMessage());
            }
        }


    }
    public static int insert(String query,Statement statement) throws SQLException {
        return statement.executeUpdate(query);
    }
    public static ResultSet select(String query,Statement statement) throws SQLException {
        return statement.executeQuery(query);
    }
    // more methods

}
