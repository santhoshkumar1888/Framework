package day26DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Demo1 {

	public static void main(String[] args) throws SQLException {
		String url="jdbc:mysql://localhost:3306/erp";
		String un="root";
		String pw="";
		Connection connect = DriverManager.getConnection(url, un, pw);
	connect.close();
	System.out.println("done");
	}

}
