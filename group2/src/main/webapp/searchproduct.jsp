<%@ page import="java.util.*, com.viru.pojo.Product" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
<head><title>Search Product</title></head>
<body background="">
<%@include file="header.jsp" %>
<center>
    <h2>Search Product</h2>
    <form action="SearchProductServlet" method="get">
        Enter Product ID: <input type="text" name="pid"><br><br>
        <input type="submit" value="Search">
    </form>

    <hr>

    <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null) {
            out.print("<h3>" + msg + "</h3>");
        }

        Product product = (Product) request.getAttribute("product");
        if (product != null) {
    %>
            <h3>Product Details:</h3>
            Product ID: <%= product.getPid() %><br>
            Product Name: <%= product.getPname() %><br>
            Product Price: <%= product.getPprice() %><br>
            Product Image: <img  src="img/<%= product.getImage()%>" width="60"> <br><hr>
    <%
        }
    %>
</center>

<%@include file="footer.jsp" %>
</body>
</html>
