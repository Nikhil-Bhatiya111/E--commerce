package com.viru.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.viru.daoimpl.Productdaoimpl;
import com.viru.daoimpl.Userinfodaoimpl;
import com.viru.pojo.Product;
import com.viru.pojo.Userinfo;


@WebServlet("/ShowallServlet")
public class ShowallServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  Userinfodaoimpl dao = new Userinfodaoimpl();
	        List<Userinfo> List = dao.allUser();

	        request.setAttribute("list", List);
	        RequestDispatcher rd = request.getRequestDispatcher("/Removecustomer.jsp");
	        rd.forward(request, response);
		
		
	}

}
