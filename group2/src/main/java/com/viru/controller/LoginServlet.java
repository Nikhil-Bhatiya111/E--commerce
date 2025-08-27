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
import com.viru.pojo.Userinfo;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Userinfo u = new Userinfo();
		u.setUsername(request.getParameter("username"));
		u.setPassword(request.getParameter("password"));
		
		Userinfodaoimpl daoimpl = new Userinfodaoimpl();
		Userinfo user = daoimpl.checkUserCredential(u);
		
		
		String target="";
		if(user!=null)
		{
			if(user.getRole().equals("admin"))
			{
			target = "/admin.jsp";
			}
			else
			{
				target = "/CustomerlistServlet";
			}
		
			HttpSession session = request.getSession(false);
			if(session!=null)
			{
				session.invalidate();
			}
			session = request.getSession(true);
			session.setAttribute("user", u.getUsername());
			request.setAttribute("username", u.getUsername());

		}
		else
		{
			request.setAttribute("msg", "Invalid Username / Password");
			target = "/login.jsp";
		}
		RequestDispatcher rd = getServletContext().getRequestDispatcher(target);
		rd.forward(request, response);
		
	
	}

}
