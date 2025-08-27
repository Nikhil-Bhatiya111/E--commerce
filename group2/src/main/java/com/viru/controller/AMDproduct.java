package com.viru.controller;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.viru.daoimpl.Productdaoimpl;
import com.viru.daoimpl.Productdaoimpl;
import com.viru.pojo.Product;

@WebServlet("/AMDproduct")
@MultipartConfig
public class AMDproduct extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
	
		 
        String op = request.getParameter("b1");
        String pid = request.getParameter("pid");
        String pname = request.getParameter("pname");
        String Pprice = request.getParameter("Pprice");

        Product p = new Product();
        p.setPid(pid);
        p.setPname(pname);
        p.setPprice(Pprice);

        Productdaoimpl daoimpl = new Productdaoimpl();

        Part filePart = request.getPart("image");
        String imageFileName = null;

        if (filePart != null) {
            imageFileName = filePart.getSubmittedFileName();
            p.setImage(imageFileName);

            String uploadPath = "/Users/virendrapatidar/Desktop/ADVANCE JAVA/Web/Group 1/src/main/webapp/img/" + imageFileName;
            System.out.println("Upload Path: " + uploadPath);

        try (FileOutputStream fos = new FileOutputStream(uploadPath);
             InputStream is = filePart.getInputStream()) {

            // Read and write the file data
            byte[] data = new byte[is.available()];
            is.read(data);
            fos.write(data);
        }
        catch (IOException e)
        {
            e.printStackTrace();
           
        }
    } else {
        System.out.println("No file part in the request.");
    }
    


		if(op.equals("Addproduct"))
		{
			if(daoimpl.Addproduct(p))
				request.setAttribute("msg", "Product Added Successfully");
			else
				request.setAttribute("msg", "Product Could Not Be Added");
		}
		if(op.equals("Updateproduct"))
		{
			if(daoimpl.Updateproduct(p))
				request.setAttribute("msg", "Product Updated Successfully");
			else
				request.setAttribute("msg", "Product Could Not Be Updated");
		}
		

		if(op.equals("Deleteproduct"))
		{
			if(daoimpl.Deleteproduct(p))
				request.setAttribute("msg", "Product Deleted Successfully");
			else
				request.setAttribute("msg", "Product Could Not Be Deleted");
		}

		RequestDispatcher rd = request.getRequestDispatcher("/amdproduct.jsp");
		rd.forward(request, response);
		
	}
}