<%@page import="java.util.*"  %>
<%@page import="com.searchengineappcode.SearchResult"  %>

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
        <table border=2 class="resultTable">
            <tr>
                <th>PageTitle</th>
                <th>Page Link</th>
            </tr>

            <%
                ArrayList<SearchResult> res= ( ArrayList<SearchResult>)request.getAttribute("results");
                for(SearchResult result:res){
            %>
            <tr>
                <td><% out.println(result.getPageTitle()); %></td>
                <td><a href="<% out.println(result.getPageUrl()); %>"><% out.println(result.getPageUrl()); %></a></td>


            </tr>

            <%
                }
            %>
        </table>

    </body>
</html>