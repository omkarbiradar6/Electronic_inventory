package Database;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnect {

	private static Connection con=null;
	private DBConnect()
	{
		
	}
	
	static
	{
		try
		{
			Class.forName("oracle.jdbc.OracleDriver");
			con = DriverManager.getConnection(DBInfo.dbUrl,DBInfo.dbuname,DBInfo.dbUpsd);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static Connection connect() {
		// TODO Auto-generated method stub
		return con;
	}
	
}
