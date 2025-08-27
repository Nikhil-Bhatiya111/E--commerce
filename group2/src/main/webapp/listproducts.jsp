<%@ page import="java.util.*, com.viru.pojo.Product" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Products</title>
</head>
<body>
<%@include file="header.jsp" %>
   <center><h2>All Product List</h2></center>
<div class="container">
    <div class="row">
        <%
            List<Product> list = (List<Product>) request.getAttribute("plist");
            if (list != null) {
                for (Product p : list) {
        %>
        <div class="col-md-3 mb-4">
            
                <div class="card">
                    <img src="img/<%=p.getImage()%>" class="card-img-top" alt="<%=p.getPname()%>">
                    <div class="card-body">
                        <h5 class="card-title"><%=p.getPname()%></h5>
                        <p class="card-text"><%=p.getPprice()%></p>
                       
                    </div>
                </div>
            
        </div>
        <%
                }
            } else {
        %>
        <p>No products available.</p>
        <%
            }
        %>
    </div>
</div>
    <%@include file="footer.jsp" %>
</body>
</html>
