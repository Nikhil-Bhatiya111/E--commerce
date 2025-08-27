package com.viru.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.viru.daoimpl.Productdaoimpl;
import com.viru.pojo.Product;

@WebServlet("/ListofallServlet")
public class ListofallServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        Productdaoimpl dao = new Productdaoimpl();
        List<Product> productList = dao.GetAllProduct();

        request.setAttribute("plist", productList);
        RequestDispatcher rd = request.getRequestDispatcher("/listproducts.jsp");
        rd.forward(request, response);
    }
}