package com.searchengineappcode;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet("/History")
public class History extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response){

        Connection connection=DatabaseConnection.getConnection();
        String query="select * from history order by searchWord desc";
        try {
            ResultSet resultSet = connection.createStatement().executeQuery(query);
            ArrayList<HistoryResult> results=new ArrayList<>();
            while(resultSet.next()){
                HistoryResult historyResult=new HistoryResult();
                historyResult.setSearchWord(resultSet.getString("searchWord"));
                historyResult.setLink(resultSet.getString("Link"));
                results.add(historyResult);
            }
            request.setAttribute("results",results);
            request.getRequestDispatcher("HistoryResultFrontEnd.jsp").forward(request,response);


            response.setContentType("text/html");
            PrintWriter out=response.getWriter();

        }catch(SQLException  | ServletException | IOException e){
            e.printStackTrace();
        }
    }
}
