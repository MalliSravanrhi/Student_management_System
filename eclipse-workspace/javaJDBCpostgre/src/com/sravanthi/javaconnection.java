package com.sravanthi;

public class javaconnection {
	public static void main(String[] args) {
		Connection connection = null;
		
		try {
			Class.forName("org.postgresql.Diver");
			connection = DriverManager.getConnection("jdbc.postgresql://localhost:5432/postgres","postgres","root");
			if(connection!=null) {
				System.out.println("connection");
			}
			
		}catch
		
		
	}

}
