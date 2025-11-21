package day26DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Demo4 {
	//connect to DB,execute query , print table content & disconnect
	public static void main(String[] args) throws SQLException {
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/erp","root","");
		
		String query="select *  from emp";
		ResultSet resultSet = connection.createStatement().executeQuery(query);
		
		int colcount = resultSet.getMetaData().getColumnCount();
		while(resultSet.next()) {
			for (int i = 1; i <=colcount; i++) {
				String v = resultSet.getString(i);
				System.out.println(v);
				
			}
		}
		connection.close();
		System.out.println("Query executed");

	}

}
