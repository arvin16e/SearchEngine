package com.searchengineappcode;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;






public class DatabaseConnection {

    static Connection connection=null;
    public static Connection getConnection(){

        if(connection!=null){
            System.out.println(0000000);
            return connection;
        }
        String username="root";
        String password="1234";
        String databaseName="SearchEngineApp";

        return getConnection(username,password,databaseName);
    }

    private static Connection getConnection(String username, String password, String databaseName) {
        try {
            System.out.println(2222222);
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/"+databaseName,username,password);
        }catch(SQLException | ClassNotFoundException   e){
            e.printStackTrace();
        }
        return connection;
    }
}
