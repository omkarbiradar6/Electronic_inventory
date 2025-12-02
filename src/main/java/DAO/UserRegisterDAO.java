package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import Bean.UserBean;
import Database.DBConnect;

public class UserRegisterDAO 
{

	public int insertData(UserBean ub)
	{
		
		int rowCount =0;
		
		try
		{
			Connection con = DBConnect.connect();
			PreparedStatement pstmt = con.prepareStatement("insert into userlogin values (?,?,?)");
			
			pstmt.setString(1,ub.getUser_name());
			pstmt.setString(2,ub.getEmail_id());
			pstmt.setString(3,ub.getPassword());
			
			
			rowCount = pstmt.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		return rowCount;
	}
}
