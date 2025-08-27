package com.viru.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.mysql.cj.Session;
import com.mysql.cj.protocol.ServerSessionStateController.SessionStateChangesListener;
import com.viru.pojo.Product;
import com.viru.pojo.Userinfo;

public class DBService 
{
Connection con=null;
 Userinfo u = new Userinfo();
	public DBService() 
	{
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project?user=root&password=root");
		}
		catch (Exception e) 
		{
			System.out.println("Error in loading drive or meking connection");
		}
	}
	public boolean check(Userinfo u)
	{
		boolean isvalid=false;
		try 
		{
	PreparedStatement ps = con.prepareStatement("select * from userinfo where username = ? and password = ?");
		ps.setString(1, u.getUsername());
		ps.setString(2, u.getPassword());
		ResultSet rs = ps.executeQuery();
		if(rs.next()==true)
		{
			isvalid=true;
		}
		else
		{
			isvalid=false;
		}
		}
		catch (Exception e) 
		{
		
		}
		return isvalid;
	}
	
public boolean addincart(Product p) {
		
		try
		{
			PreparedStatement ps = con.prepareStatement(
"insert into mycart (username, pid, pname, Pprice, image) values (?, ?, ?, ?, ?)");
			ps.setString(1,p.getUsername());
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
public ArrayList<Product> getCart(String user) {
    ArrayList<Product> al = new ArrayList<>();
    try {
        PreparedStatement ps = 
        con.prepareStatement("select * from mycart where username = ?");
        ps.setString(1, user);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Product p = new Product();
            p.setPid(rs.getString("pid"));
            p.setPprice(rs.getString("Pprice"));
            p.setUsername(rs.getString("username"));
            p.setPname(rs.getString("pname"));
            p.setImage(rs.getString("image"));
            al.add(p);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return al;
}
public boolean Removefromaddtocart(Product p) {
	try
	{
		PreparedStatement ps = con.prepareStatement("delete from mycart where pid=? ");
		ps.setString(1,p.getPid());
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

public boolean Deleteaddtocart(Product p) {
	try
	{
		PreparedStatement ps = con.prepareStatement("delete from mycart ");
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
 public boolean addinorder(Product p)
 {
	 try
	{
		PreparedStatement ps = con.prepareStatement(
"insert into ordertable (username, pid, pname, Pprice, Image) values (?, ?, ?, ?, ?)");
		ps.setString(1,p.getUsername());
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
 public ArrayList<Product>showallorder(String user) {
	    ArrayList<Product> al = new ArrayList<>();
	    try {
	        PreparedStatement ps = 
	        con.prepareStatement("select * from ordertable where username = ?");
	        ps.setString(1, user);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Product p = new Product();
	            p.setPid(rs.getString("pid"));
	            p.setPprice(rs.getString("Pprice"));
	            p.setUsername(rs.getString("username"));
	            p.setPname(rs.getString("pname"));
	            p.setImage(rs.getString("image"));
	            al.add(p);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return al;
 }

}