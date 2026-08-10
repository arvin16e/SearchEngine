package org.example;

import org.jsoup.nodes.Document;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Indexer {

    static Connection connection=null;
    public Indexer(Document document, String url) {

        String pageTitle=document.title();
        String link=url;
        String pageText=document.text();

        try {

            System.out.println(11111111);

            connection = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("Insert into webpages values (?,?,?)");
            preparedStatement.setString(1,pageTitle);
            preparedStatement.setString(2,link);
            preparedStatement.setString(3,pageText);
            preparedStatement.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}
