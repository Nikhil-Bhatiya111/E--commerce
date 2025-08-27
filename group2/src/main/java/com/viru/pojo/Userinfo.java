package com.viru.pojo;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/Userinfo")
public class Userinfo {
	
	private String username;
	private String password;
	private String role;
	
	
	public Userinfo() {
		super();
		
	}


	public Userinfo( String username, String password, String role) {
		super();
		
		this.username = username;
		this.password = password;
		this.role = role;
	}


	

	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}
	
	
	
}
	