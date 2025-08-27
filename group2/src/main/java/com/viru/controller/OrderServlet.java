package com.viru.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.viru.pojo.Product;


@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	  		HttpSession session = request.getSession();
	  		String username = (String) session.getAttribute("user"); 
	  		
	  		ArrayList<Product> cart = (ArrayList<Product>) session.getAttribute("products");
			
	  		
	  		DBService db = new DBService();
	  		db.u.getUsername();
	  		
	  			if (cart != null) {
				for (Product p : cart) {
					p.setUsername(username); 
					boolean result = db.addinorder(p);
					
			
	  		
	  		if (result==true) {
	  			session.setAttribute("msg", "Product Ordered Succesfully.");
	  			boolean isdeleted =db.Deleteaddtocart(p);
	  		} else {
	  			session.setAttribute("msg", "Product Not Ordered Succesfully.");
	  			
	  		}
				}
	  			}
	  			

	  		RequestDispatcher rd = request.getRequestDispatcher("order.jsp");
	  		rd.forward(request, response);
	  	}
}


