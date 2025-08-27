package com.viru.pojo;

public class Product {
	
	private String pprice;
	private String pid;
	private String pname;
	private String image;
	private String username;
	
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}

	public String getPprice() {
		return pprice;
	}
	public void setPprice(String pprice) {
		this.pprice = pprice;
	}
	public String getPid() {
		return pid;
	}
	public void setPid(String pid) {
		this.pid = pid;
	}
	
	
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	@Override
	public String toString() {
		return "Product [pprice=" + pprice + ", pid=" + pid + ", pname=" + pname + ", image=" + image + ", username="
				+ username + "]";
	}
	
	

}
