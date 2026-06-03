package com.jdbc;

import java.sql.*;

public class project2 {
    public static void main(String[] args) {
        Util util=new Util();
        PreparedStatement preparedStatement=null;
        Connection connection=null;
        try {
            //load and register the driver
            util.loadDriver();

            //establish the connection
            connection=util.establishConnection();

            //create the statement
            String query2 = "select * from studentInfo where id =?";
            preparedStatement = connection.prepareStatement(query2);

            //execute the query
            preparedStatement.setInt(1,101);




            boolean status = preparedStatement.execute();
            if (!status) {
                int output = insert(query2, preparedStatement);

                //process the result
                if (output == 0) {
                    System.out.println("no rows get effected");


                } else {
                    System.out.println(output + " rows get effected");

                }
            } else {
                ResultSet resultSet = select(query2, preparedStatement);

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

                assert preparedStatement != null;
                util.closeResources(connection,preparedStatement);
            }
            catch (SQLException e){
                System.out.println(e.getMessage());
            }
        }


    }
    public static int insert(String query,PreparedStatement statement) throws SQLException {
        return statement.executeUpdate();
    }
    public static ResultSet select(String query,PreparedStatement statement) throws SQLException {
        return statement.executeQuery();
    }
}
