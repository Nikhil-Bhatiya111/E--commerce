<%@ page import="java.util.*, com.viru.pojo.Product" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    <link rel="stylesheet" href="css/bootstrap.css">
</head>
<body>
<%@include file="header.jsp" %>

<center>
<form action="ShowallOrderServlet" method="get">
<h1 style="color:Green;">Order Placed Succesfully</h1>
</center>
<input type="submit" value="Show All order">
<br>
</form>
<hr>


<%@include file="footer.jsp" %>
</body>
</html>
