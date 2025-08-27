<%@ page import="java.util.*, com.viru.pojo.Product" %>
<!DOCTYPE html>
<html lang="en">
<head>

<title>Login</title>
<style >


</style>
</head>
<body>

    <head>
        <meta charset="utf-8">
        <title>Fruitables - Vegetable Website Template</title>
        <meta content="width=device-width, initial-scale=1.0" name="viewport">
        <meta content="" name="keywords">
        <meta content="" name="description">

        <!-- Google Web Fonts -->
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
        <link href="https://fonts.googleapis.com/css2?family=Open+Sans:wght@400;600&family=Raleway:wght@600;800&display=swap" rel="stylesheet"> 

        <!-- Icon Font Stylesheet -->
        <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.15.4/css/all.css"/>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css" rel="stylesheet">

        <!-- Libraries Stylesheet -->
        <link href="lib/lightbox/css/lightbox.min.css" rel="stylesheet">
        <link href="lib/owlcarousel/assets/owl.carousel.min.css" rel="stylesheet">


        <!-- Customized Bootstrap Stylesheet -->
        <link href="css/bootstrap.min.css" rel="stylesheet">

        <!-- Template Stylesheet -->
        <link href="css/style.css" rel="stylesheet">
    </head>

    <body>

       


        <!-- Navbar start -->
        <div class="container-fluid fixed-top">
            <div class="container topbar bg-primary d-none d-lg-block">
                <div class="d-flex justify-content-between">
                    <div class="top-info ps-2">
                        <small class="me-3"><i class="fas fa-map-marker-alt me-2 text-secondary"></i> <a href="#" class="text-white">Indore</a></small>
                        <small class="me-3"><i class="fas fa-envelope me-2 text-secondary"></i><a href="#" class="text-white"><%
         String user = (String)session.getAttribute("user");
         if(user!=null)
        	 out.print(user);
         %></a></small>
          <h2 class="card-title text-center">Customer  Home Page</h2>
                    </div>
                              
                </div>
            </div>
            <div class="container px-0">
                 <nav class="navbar navbar-light bg-white navbar-expand-xl">
                    <a href="index.html" class="navbar-brand"><h1 class="text-primary display-6">Fruitables</h1></a>
                    <button class="navbar-toggler py-2 px-3" type="button" data-bs-toggle="collapse" data-bs-target="#navbarCollapse">
                        <span class="fa fa-bars text-primary"></span>
                    </button>
                    <div class="collapse navbar-collapse bg-white" id="navbarCollapse">
    <div class="navbar-nav mx-auto" style="display: flex; gap: 20px; flex-wrap: wrap; justify-content: center; padding: 10px;">
        
 <a class="nav-link" href="ShowCartServlet" style="padding: 10px 15px; background-color: #ffc107; color: black; border-radius: 5px; text-decoration: none;">Show Cart</a>

<a class="nav-link" href="ShowallOrderServlet" style="padding: 10px 15px; background-color: aqua; color: black; border-radius: 5px; text-decoration: none;">Show All Orders</a>

        <a class="nav-link" href="login.jsp" style="padding: 10px 15px; background-color: #dc3545; color: white; border-radius: 5px; text-decoration: none;">Logout</a>
    </div>
</div>

                       
                        </div>
                    </div>
               
        


       

        <!-- Hero Start -->
        
        <div class="container-fluid py-5 mb-5 hero-header">
            <div class="container py-5">
                <div class="row g-5 align-items-center">
                
                   <h3>Welcome.... 
            <%
            String username = (String)request.getAttribute("username");
            out.print(username);
            %>
           
           </h3>
           <br>
                    <div class="col-md-12 col-lg-7">
                               <center><h2>All Product List</h2></center>
								<div class="container">
   								<div class="row">
     		   <%
     		       List<Product> list = (List<Product>) request.getAttribute("plist");
     		       if (list != null) {
     	           for (Product p : list) {
      		   %>
        <div class="col-md-3 mb-4">
            <form action="AddCartServlet" method="post">
                <div class="card">
        <img src="img/<%=p.getImage()%>" class="card-img-top" alt="<%=p.getPname()%>">
        <div class="card-body">
            <h5 class="card-title"><%=p.getPname()%></h5>
            <p class="card-text"><%=p.getPprice()%></p>
            <input type="hidden" name="pid" value="<%=p.getPid()%>">
            <input type="hidden" name="pname" value="<%=p.getPname()%>">
            <input type="hidden" name="Pprice" value="<%=p.getPprice()%>">
            <input type="hidden" name="image" value="<%=p.getImage()%>">
            <button type="submit" class="btn btn-primary">Add to Cart</button>
        </div>
    </div>
            </form>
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
                   
       

        </div>
 


<a href="cart.jsp">View Cart</a>
        

			
			
			<br>
			<br>
       
    </div>
  </div>
    </div>
  </div>
 <%@include file="footer.jsp" %>


</body>
</html>