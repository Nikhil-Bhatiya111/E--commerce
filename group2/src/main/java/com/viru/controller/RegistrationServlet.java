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


@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		

		Userinfo u = new Userinfo();
		u.setUsername(request.getParameter("username"));
		u.setPassword(request.getParameter("password"));
	    u.setRole("Customer");
		
		Userinfodaoimpl daoimpl = new Userinfodaoimpl();
	  	String target="";
		

		boolean isValid = daoimpl.addNewUser(u);
		
		if(isValid==true) {
			
			request.setAttribute("msg", "Registration done , can Login here");
			target="/login.jsp";
			
		}
		else
		{
			request.setAttribute("msg", "Invalid Username / Password");
			target = "/Registration.jsp";
		}
		RequestDispatcher rd = getServletContext().getRequestDispatcher(target);
		rd.forward(request, response);
			
	}

}
