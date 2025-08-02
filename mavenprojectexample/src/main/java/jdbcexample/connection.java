package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.sql.ResultSetMetaData;


public class connection {
	public static void main(String[] args) {
		student s = new student();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/clg ? user=root & password=vamsi");
			PreparedStatement s1 = con.prepareStatement("insert into student values(?,?,?,?,?)");
			ResultSet rs = s1.executeQuery();
			while(rs.next() == true) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + "	" + rs.getInt(3) + " " + rs.getString(4) + " " + rs.getInt(5));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
