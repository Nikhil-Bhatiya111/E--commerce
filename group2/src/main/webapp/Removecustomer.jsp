<%@page import="java.util.List"%>
<%@page import="com.viru.pojo.Userinfo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@include file="header.jsp" %>
 <div class="col-md-12 col-lg-7">
                               <center><h2>All Customer List</h2>
								<div class="container">
   								<div class="row">
     		   <%
     		       List<Userinfo> list = (List<Userinfo>) request.getAttribute("list");
     		       if (list != null) {
     	           for (Userinfo user : list) {
      		   %>
        <div class="col-md-3 mb-4">
            <form action="RemoveCustomerServlet" method="post">
                <div class="card">
                     <div class="card-body">
                      <p class="card-text"><%=user.getUsername() %></p>
                        <input type="hidden" name="username" value="<%=user.getUsername() %>">
                        
                       
                          <input type="hidden" name="password" value="<%=user.getPassword() %>">
                      
                    <input type="submit" value="Remove" >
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
        </center>

</body>
</html>