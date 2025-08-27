package com.viru.dao;
import java.util.List;

import com.viru.pojo.*;

public interface Userinfodao {
	
	Userinfo checkUserCredential(Userinfo u);
	boolean addNewUser(Userinfo u);
	List<Userinfo> allUser();
	boolean DeleteCustomer(Userinfo u);

}
