package com.viru.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.viru.dao.Userinfodao;
import com.viru.pojo.Product;
import com.viru.pojo.Userinfo;

public class Userinfodaoimpl implements Userinfodao {

	Connection con = null;
	public Userinfodaoimpl() {
		
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project?user=root&password=root");
		} catch (Exception e) {
			System.out.println("Error in loading dirivers");
		}
	}

	@Override
	public List<Userinfo> allUser() {
		ArrayList<Userinfo>lst = new ArrayList<>();
		try
		{
			PreparedStatement ps = con.prepareStatement("select * from userinfo");
	
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				Userinfo user = new Userinfo(); 
				user.setUsername(rs.getString("username"));
				user.setPassword(rs.getString("password"));
			
				lst.add(user);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return lst;

	}

	@Override
	public boolean DeleteCustomer(Userinfo u) {
		try
		{
			PreparedStatement ps = con.prepareStatement("delete from userinfo  where username = ?");
			
			ps.setString(1, u.getUsername());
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
	public Userinfo checkUserCredential(Userinfo u) {
		
     Userinfo user = new  Userinfo();
		try
		{
			PreparedStatement ps = con.prepareStatement("select * from userinfo where username = ? and password = ?");
			ps.setString(1, u.getUsername());
			ps.setString(2, u.getPassword());
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()==true)
			{
				user.setUsername(rs.getString("username"));
				user.setPassword(rs.getString("password"));
				user.setRole(rs.getString("role"));
			}
			else
				return null;
			
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
				return null;
			}
			return user;
		
	}


	@Override
	public boolean addNewUser(Userinfo u) {
		try {
			
			 PreparedStatement ps = con.prepareStatement("insert into userinfo values(?,?,?)");
				ps.setString(1, u.getUsername());
				ps.setString(2, u.getPassword());
				ps.setString(3, "Customer");
				
				int x = ps.executeUpdate();
				if(x>0)
				{
					return true;
				}
				else
				{
					return false;
				}
			
		}catch (Exception e) 
		{
			e.printStackTrace();
			return false;
		}
	}
}

