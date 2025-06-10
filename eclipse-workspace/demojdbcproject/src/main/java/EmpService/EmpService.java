package EmpService;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Statement;
	import java.util.ArrayList;
	import java.util.List;
	import java.util.Scanner;

import demojdbcproject.emp_driver.Employee;


	public class EmpService {
		private static Scanner sc=new Scanner(System.in);
		private static String url="jdbc:postgresql://localhost:5432/demojdbcproject?user=postgres&password=123";
		private static Connection con;
		static {
			
			try {
				Class.forName("org.postgresql.Driver");
				con=DriverManager.getConnection(url);
				
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		public int save()
		{
			int res=0;
			System.out.println("enter the employe id:");
			int id=sc.nextInt();
			System.out.println("enter employe name:");
			String name=sc.next();
			System.out.println("enter employe age");
			int age=sc.nextInt();
			System.out.println("enter the slaray of emoplye");
			int salary=sc.nextInt();
			
			String sql="INSERT into empdetails values(?,?,?,?)";
			try {
				PreparedStatement pstm=con.prepareStatement(sql);
				pstm.setInt(1, id);
				pstm.setString(2, name);
	            pstm.setInt(3, age);
	            pstm.setInt(4, salary);

	           res= pstm.executeUpdate();
	            
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return res;
			
		}
		public int delete()
		{
			int res=0;
			System.out.println("enter the id to be deleted");
			int id=sc.nextInt();
			String sql="DELETE from empdetails where id=?";
			try {
				PreparedStatement pstm=con.prepareStatement(sql);
				pstm=con.prepareStatement(sql);
				pstm.setInt(1, id);
				res=pstm.executeUpdate();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			return res;
		}
			
		public int update()
		
		{
			int res=0;
			System.out.println("enter the id to be updated");
			int id=sc.nextInt();
			System.out.println("enter the salaray to be updated");
			int salary=sc.nextInt();
			
			String sql="UPDATE empdetails"
					+ " set salary=? where id=?";
			
			try {
				PreparedStatement ptm=con.prepareStatement(sql);
				ptm.setInt(1, salary);
				ptm.setInt(2, id);
				
				res=ptm.executeUpdate();
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return res;
		}
		public List<Employee> getAll() {
			List<Employee> emp = new ArrayList<Employee>();
			String sql = "SELECT * from empdetails";
			try {
				Statement stm = con.createStatement();
				ResultSet rs = stm.executeQuery(sql);
				while (rs.next()) {
					int id = rs.getInt(1);
					String name = rs.getString(2);
					int age = rs.getInt(3);
					int salary = rs.getInt(4);
					
					emp.add(new Employee(id, name, age, salary));
					
					

				}

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return emp;
		}
		public boolean closeing()
		{
			 boolean flag=true;
			try
			{
				con.close();
			    flag=false;
			}catch(SQLException e) {
					e.printStackTrace();
				}
			return true;
			}
		}

