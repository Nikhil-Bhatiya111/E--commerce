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

<h2>Your Cart Items</h2>
<%
            String msg = (String)request.getAttribute("msg");
            if(msg!=null)
            	out.print(msg);
            %>
           
<form action="RemovefromcartServlet" method="post">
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
        <td><img src="img/<%= p.getImage() %>" width="50">  <input type="hidden" name="pid" value="<%=p.getPid()%>">
                      <button type="submit" class="btn btn-primary" style="color:blue; background-color: aqua;">Remove from Cart</button>
        </td>
        
    </tr>
<%
        }
    } else {
%>
    <tr><td colspan="3">Your cart is empty.</td></tr>
<%
    }
%>
</table>
</form>
<div >
<a class="nav-link" href="OrderServlet" style="padding: 10px 610px; background-color: #dc3545; color: white; border-radius: 5px; text-decoration: none;">Order Now</a>
</div>
<hr>


<%@include file="footer.jsp" %>
</body>
</html>
