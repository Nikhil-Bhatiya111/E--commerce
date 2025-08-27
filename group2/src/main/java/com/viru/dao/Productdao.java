package com.viru.dao;

import java.util.List;

import com.viru.pojo.Product;

public interface Productdao {
	
	boolean Addproduct(Product p);
	boolean Updateproduct(Product p);
	boolean Deleteproduct(Product p);
	Product Search(String pid);
	List<Product> GetAllProduct();
	boolean addincart(Product p);
	

}
