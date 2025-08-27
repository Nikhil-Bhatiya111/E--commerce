package com.viru.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.viru.daoimpl.Productdaoimpl;
import com.viru.pojo.Product;

@WebServlet("/SearchProductServlet")
public class SearchProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String pid = request.getParameter("pid");
        Productdaoimpl dao = new Productdaoimpl();
        Product p = dao.Search(pid);

        if (p != null) {
            request.setAttribute("product", p);
            request.setAttribute("msg", "Product Found");
        } else {
            request.setAttribute("msg", "Product Not Found");
        }

        RequestDispatcher rd = request.getRequestDispatcher("searchproduct.jsp");
        rd.forward(request, response);
    }
}
