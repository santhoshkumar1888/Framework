package day26DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Demo5 {
//connect to DB,insert data & disconnect
	public static void main(String[] args) throws SQLException {
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/erp","root","");
		
		String query="insert into emp values('A5','Ravi','Pune')";
		
		connection.createStatement().executeUpdate(query);
		
		connection.close();
		
		System.out.println("---Done---");
	}

}
