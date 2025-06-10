package demoservlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Service {
	public static String url="jdbc:postgresql://localhost:5432/demoserv";
	private static String user="postgres";
	private static String pswd="123";
	private static Connection con;
	  
	   static{
		   try {
			   Class.forName("org.postgresql.Driver");
			    con= DriverManager.getConnection(url,user,pswd);
		   }
		   catch(ClassNotFoundException e) {
			   e.printStackTrace();
		   }catch(SQLException e)
		   {
			   e.printStackTrace();
		   }
		   
	   }
	   public int save(String name,int ages)
	   {
		   int res = 0;
		   String sql = "INSERT into  student values(?,?)";
		   try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, name);
			pstm.setInt(2, ages);
			res = pstm.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		  
	   }

}
