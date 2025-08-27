package com.viru.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.viru.daoimpl.Productdaoimpl;
import com.viru.pojo.*;

@WebServlet("/AddCartServlet")
public class AddCartServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
	  	String pid = request.getParameter("pid");
		String pname = request.getParameter("pname");
		String Pprice = request.getParameter("Pprice");
		String image = request.getParameter("image");

		HttpSession session = request.getSession();
		String username = (String) session.getAttribute("user"); 
		
			Product p = new Product();
		p.setPid(pid);
		p.setPname(pname);
		p.setPprice(Pprice);
		p.setImage(image);
		p.setUsername(username);
		DBService db = new DBService();
		db.u.getUsername();
		boolean Result = db.addincart(p);
		
		if (Result==true) {
			session.setAttribute("msg", "Product added to cart.");
		} else {
			session.setAttribute("msg", "Product not added to DB.");
			
		}

		RequestDispatcher rd = request.getRequestDispatcher("cart.jsp");
		rd.forward(request, response);
	}
}
