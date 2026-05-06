package practice;

import java.sql.*;

public class FirstJDBC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("DRIVER LOADED");
			
			//Step 2
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mypractice", "root", "ismail06");
			System.out.println("Connection Established");
			
			//Step 3
			Statement stmt = con.createStatement();
			System.out.println("Statement meadium created");

			//Step 4
			ResultSet rs = stmt.executeQuery("Select * from student");
			System.out.println("Query executed and reacieved resultset");
			
			//Step 5
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			}
			 //Step 6
			con.close();
			stmt.close();
			rs.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
