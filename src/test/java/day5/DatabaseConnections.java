package day5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnections {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		
		try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        Connection con = DriverManager.getConnection("jdbc:Mysql://localhost:3306/Students", "root", "Harini");
        Statement st = con.createStatement();
        String Query = "create table Sunday(id int, name varchar(20))";
        System.out.println("Table is created");
        
        st.close();
        con.close();

	}

}
