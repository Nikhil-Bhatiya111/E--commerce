package com.viru.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.viru.dao.Productdao;
import com.viru.pojo.Product;
import com.viru.pojo.Userinfo;

public class Productdaoimpl implements Productdao {
	

	
	Connection con=null;
	public Userinfo u = new Userinfo();
	 public Productdaoimpl() {
		 {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project?user=root&password=root");
		}
		catch (Exception e) 
		{
			System.out.println("Error in loading drivers and making connection");
		}
		 }
		 
	 }

	@Override
	public boolean Addproduct(Product p) {
		try
		{
			PreparedStatement ps = con.prepareStatement("insert into product1 values(?,?,?,?)");
			ps.setString(1, p.getPid());
			ps.setString(2, p.getPprice());
			ps.setString(3, p.getPname());
			ps.setString(4, p.getImage());
		
			
			int x = ps.executeUpdate();
			if(x>0)
				return true;
			else
				return false;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	} 

	@Override
	public boolean Updateproduct(Product p) {
		try
		{
			PreparedStatement ps = con.prepareStatement("update product1 set pname = ?, Pprice = ?,image=? where pid = ?");
			ps.setString(1, p.getPname());
			ps.setString(2, p.getPprice());
			ps.setString(3, p.getImage());
			ps.setString(4, p.getPid());
			int x = ps.executeUpdate();
			if(x>0)
				return true;
			else
				return false;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean Deleteproduct(Product p) {
		try
		{
			PreparedStatement ps = con.prepareStatement("delete from product1  where pid = ?");
			
			ps.setString(1, p.getPid());
			int x = ps.executeUpdate();
			if(x>0)
				return true;
			else
				return false;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	@Override
	public Product Search(String pid) {
		Product p = new Product();
		try
		{
			PreparedStatement ps = 
			con.prepareStatement("select * from product1 where pid = ?");
			ps.setString(1, pid);
			ResultSet rs = ps.executeQuery();
			if(rs.next()==true)
			{
				p.setPid(rs.getString("pid"));
				p.setPname(rs.getString("pname"));
				p.setPprice(rs.getString("Pprice"));
				p.setImage(rs.getString("image"));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return p;
		}
	


	@Override
	public List<Product> GetAllProduct() {
		ArrayList<Product>lst = new ArrayList<>();
		try
		{
			PreparedStatement ps = con.prepareStatement("select * from product1");
	
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				Product p = new Product();
				p.setPid(rs.getString("pid"));
				p.setPname(rs.getString("pname"));
				p.setPprice(rs.getString("Pprice"));
				p.setImage(rs.getString("image"));
				lst.add(p);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return lst;
	}

	@Override
	public boolean addincart(Product p) {
		
		try
		{
			PreparedStatement ps = con.prepareStatement("insert into mycart values(?,?,?,?,?)");
			ps.setString(1, u.getUsername());
			ps.setString(2, p.getPid());
			ps.setString(4, p.getPprice());
			ps.setString(3, p.getPname());
			ps.setString(5, p.getImage());
		
			
			int x = ps.executeUpdate();
			if(x>0)
				return true;
			else
				return false;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	

	

}
