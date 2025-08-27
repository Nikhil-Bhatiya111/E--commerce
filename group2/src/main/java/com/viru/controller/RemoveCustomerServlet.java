package com.viru.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.viru.daoimpl.Userinfodaoimpl;
import com.viru.pojo.Userinfo;


@WebServlet("/RemoveCustomerServlet")
public class RemoveCustomerServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Userinfo u = new Userinfo();
		u.setUsername(request.getParameter("username"));
		u.setPassword(request.getParameter("password"));
	   
		
		Userinfodaoimpl daoimpl = new Userinfodaoimpl();
	  	String target="";
		

		boolean isValid = daoimpl.DeleteCustomer(u);
		
		if(isValid==true) {
			
			request.setAttribute("msg", "Deletion done ");
			target="/login.jsp";
			
		}
		else
		{
			request.setAttribute("msg", "Try again");
			target = "/Registration.jsp";
		}
		RequestDispatcher rd = getServletContext().getRequestDispatcher(target);
		rd.forward(request, response);
				
	}

}
