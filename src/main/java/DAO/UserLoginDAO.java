package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Bean.UserBean;
import Database.DBConnect;

public class UserLoginDAO {

	
	public UserBean checkLogin(String uname,String upwd)
	{
		
		UserBean ub = null;
		
		try
		{
			
			
			Connection con = DBConnect.connect();
			PreparedStatement pstmt= con.prepareStatement("select * from userlogin where name=? and password=?");
			pstmt.setString(1, uname);
			pstmt.setString(2, upwd);
			
			ResultSet rs= pstmt.executeQuery();
			
			while(rs.next())
			{
				ub=new UserBean();
				ub.setUser_name(rs.getString(1));
				ub.setPassword(rs.getString(2));
				
				
				
			}
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return ub;
		
	}
}




//ub.setMailid(rs.getString(5));