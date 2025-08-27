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
<center>
  <%
            String msg = (String)request.getAttribute("msg");
            out.print(msg);
            %>
<form action="AMDproduct" enctype="multipart/form-data" method="post">

<h2>Product Details</h2><br><br><hr>
Product Id <input type="text" name="pid" required> <br><br>
Product name <input type="text" name="pname" required ><br><br>
Product price <input type="text" name="Pprice" required><br><br>
Product Image <input type="file" name="image"accept="image/*" ><br><br><hr>

<br>
	<%
	String filename =(String) request.getAttribute("filename");
	if(filename!=null)
	{
	%>
	<img alt="image" src="img/<%=filename%>">
	<%
	}
	 %>

<input type="submit" value="Addproduct" name="b1">
<input type="submit" value="Updateproduct" name="b1">
<input type="submit" value="Deleteproduct" name="b1"> <br> <hr>

<a href="admin.jsp">Back to Home</a><br> <hr>
</center>





</form>

<%@include file="footer.jsp" %>
</body>
</html>