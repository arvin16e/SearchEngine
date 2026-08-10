<%@page import="java.util.*" %>
<%@page import="com.searchengineappcode.HistoryResult" %>

<html>
<head>

<link rel="stylesheet" type="text/css"  href="style.css">
</head>

    <body>
    <h1>Simple Search Engine</h1>
        <form action="Search">
        <input type="text" name="keyword"></input>
        <button type="submit">Search</button>
        </form>

        <form action="History">
            <button type="submit">History</button>
        </form>
        <table border = 2 class="resultTable">
            <tr>
                <th>Searched Keyword</th>
                <th>Link</th>
            </tr>

            <%
                ArrayList<HistoryResult> res=(ArrayList<HistoryResult>) request.getAttribute("results");
                for(HistoryResult result:res){
            %>
                <tr>
                    <td><% out.println(result.getSearchWord()); %></td>
                    <td><% out.println(result.getLink()); %></td>
                </tr>
            <%
                }
            %>
        <table>
    </body>

</html>