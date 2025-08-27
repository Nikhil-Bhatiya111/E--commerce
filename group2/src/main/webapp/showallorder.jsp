<%@ page import="java.util.*, com.nikhil.pojo.Product" %>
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

<h2>Your Cart Items</h2>
<%
            String msg = (String)request.getAttribute("msg");
            if(msg!=null)
            	out.print(msg);
            %>
           

<table class="table table-bordered">
    <tr>
        <th>Product</th>
        <th>Price</th>
        <th>Image</th>
    </tr>
<%
    ArrayList<Product> cart = (ArrayList<Product>) session.getAttribute("products");
    if (cart != null) {
        for (Product p : cart) {
%>
    <tr>
        <td><%= p.getPname() %></td>
        <td><%= p.getPprice() %></td>
        <td><img src="img/<%= p.getImage() %>" width="50">
                       </td>
        
    </tr>
<%
        }
    }
%>
</table>


<hr>


<%@include file="footer.jsp" %>
</body>
</html>
