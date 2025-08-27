<!DOCTYPE html>
<html lang="en">
<head>

<title>Login</title>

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
    <a href="amdproduct.jsp" style="padding: 10px 15px; background-color: #6f42c1; color: white; border-radius: 5px; text-decoration: none;">A M D Product</a>

    <a href="ListofallServlet" style="padding: 10px 15px; background-color: #007bff; color: white; border-radius: 5px; text-decoration: none;">List Of All Product</a>

    <a href="SearchProductServlet" style="padding: 10px 15px; background-color: #17a2b8; color: white; border-radius: 5px; text-decoration: none;">Search Product</a>

    <a href="login.jsp" style="padding: 10px 15px; background-color: #dc3545; color: white; border-radius: 5px; text-decoration: none;">Logout</a>
 <a href="ShowallServlet" style="padding: 10px 15px; background-color: #17a2a8; color: white; border-radius: 5px; text-decoration: none;">Show All Customer</a>

</div>

                       
                        </div>
                    </div>
                </nav>
            </div>
        </div>
        <!-- Navbar End -->
        


        <!-- Modal Search Start -->
        <div class="modal fade" id="searchModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog modal-fullscreen">
                <div class="modal-content rounded-0">
                    <div class="modal-header">
                        <h5 class="modal-title" id="exampleModalLabel">Search by keyword</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body d-flex align-items-center">
                        <div class="input-group w-75 mx-auto d-flex">
                            <input type="search" class="form-control p-3" placeholder="keywords" aria-describedby="search-icon-1">
                            <span id="search-icon-1" class="input-group-text p-3"><i class="fa fa-search"></i></span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <!-- Modal Search End -->


        <!-- Hero Start -->
        
        <div class="container-fluid py-5 mb-5 hero-header">
            <div class="container py-5">
                <div class="row g-5 align-items-center">
                  <h2 class="card-title text-center" style="color:pink;">Admin Product Home Page</h2> <hr> <br>
           <h5>Welcome...... 
            <%
            String username = (String)request.getAttribute("username");
            out.print(username);
            %>
           
           </h5>
           <br>
                    <div class="col-md-12 col-lg-7">
                        <h4 class="mb-3 text-secondary">100% Organic Foods</h4>
                        <h1 class="mb-5 display-3 text-primary">Organic Veggies & Fruits Foods</h1>
                        <div class="position-relative mx-auto">
                            <input class="form-control border-2 border-secondary w-75 py-3 px-4 rounded-pill" type="number" placeholder="Search">
                            <button type="submit" class="btn btn-primary border-2 border-secondary py-3 px-4 position-absolute rounded-pill text-white h-100" style="top: 0; right: 25%;">Submit Now</button>
                        </div>
                    </div>
                      <div class="card-body">
           
         

                </div>
       
	<div class="container px-0">
               
            </div>
        </div>
  <div class="login_section">
     <div class="container">
    <div class="row">
      <div class="col-sm-9 col-md-7 col-lg-5 mx-auto">
        <div class="card card-signin my-5">
        
            </div>
        </div>
        <!-- Hero End -->

			
			
			<br>
			<br>
           
          </div>
        </div>
      </div>
    </div>
  </div>
    </div>
  </div>
 <%@include file="footer.jsp" %>


</body>
</html>