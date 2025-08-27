package com.viru.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.viru.daoimpl.Userinfodaoimpl;
import com.viru.pojo.Product;
import com.viru.pojo.Userinfo;


@WebServlet("/RemovefromcartServlet")
public class RemovefromcartServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String pid = request.getParameter("pid");
		String pname = request.getParameter("pname");
		String Pprice = request.getParameter("Pprice");
		String image = request.getParameter("image");

		HttpSession session = request.getSession();
		
			Product p = new Product();
		p.setPid(pid);
		p.setPname(pname);
		p.setPprice(Pprice);
		p.setImage(image);
	
    	DBService db = new DBService();
		
		boolean Result = db.Removefromaddtocart(p);
		
		if (Result==true) {
			session.setAttribute("msg", "Product removed from cart.");
		} else {
			session.setAttribute("msg", "Product not removed from DB.");
			
		}

		RequestDispatcher rd = request.getRequestDispatcher("cart.jsp");
		rd.forward(request, response);
				
	}

}
