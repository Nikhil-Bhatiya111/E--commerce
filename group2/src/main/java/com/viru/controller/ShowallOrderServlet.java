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


@WebServlet("/ShowallOrderServlet")
public class ShowallOrderServlet extends HttpServlet 
{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		DBService db = new DBService();
		HttpSession session = request.getSession(false);
		String username = (String)session.getAttribute("user");
		
		ArrayList al =  db.showallorder(username);
		
		session.setAttribute("products", al);
		RequestDispatcher rd = request.getRequestDispatcher("/showallorder.jsp");
		rd.forward(request, response);
	}

}