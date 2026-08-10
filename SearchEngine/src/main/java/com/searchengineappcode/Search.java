package com.searchengineappcode;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet("/Search")
public class Search extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        System.out.println(request.getParameter("keyword"));
        String clientKeyword=request.getParameter("keyword");
        try {



            Connection connection = DatabaseConnection.getConnection();

            // Storing History in DB
            PreparedStatement preparedStatement=connection.prepareStatement("Insert into history values (?,?)");
            preparedStatement.setString(1,clientKeyword);
            preparedStatement.setString(2,"http://localhost:8080/SearchEngine/Search?keyword="+clientKeyword);
            preparedStatement.executeUpdate();


            String query = "SELECT pageTitle, pageUrl, " +
                    "((LENGTH(LOWER(pageText)) - " +
                    "LENGTH(REPLACE(LOWER(pageText), '" + clientKeyword.toLowerCase() + "', ''))) " +
                    "/ LENGTH('" + clientKeyword.toLowerCase() + "')) AS occurrence " +
                    "FROM webpages " +
                    "ORDER BY occurrence DESC " +
                    "LIMIT 30";
            ResultSet resultset = connection.createStatement().executeQuery(query);
            ArrayList<SearchResult> results=new ArrayList<>();

            while(resultset.next()){
                SearchResult result=new SearchResult();
                result.setPageTitle(resultset.getString("pageTitle"));
                result.setPageUrl(resultset.getString("pageUrl"));
                results.add(result);
            }

            for(SearchResult res:results){
                System.out.println(res.getPageTitle()+"  "+res.getPageUrl());
            }
            request.setAttribute("results",results);
            request.getRequestDispatcher("SearchResultFrontEnd.jsp").forward(request,response);

            response.setContentType("text/html");
            PrintWriter out=response.getWriter();
            out.println("<h2> searched keyword "+clientKeyword+" </h2>");
        }catch(SQLException | ServletException e){
            e.printStackTrace();
        }
    //

    }

}
