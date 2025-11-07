import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import java.util.*;

public class jdbc {
	public static void main (String [] args)throws ClassNotFoundException,SQLException
	{
		//upload required driver details
		//establish the connection via url
		//create a statement
		//execute the process
		//close the connection
		
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Loading....");
		
		String URL="jdbc:mysql://localhost:3306/jdbc";
		String username ="root";
		String password ="";
		
		Connection conn = DriverManager.getConnection(URL,username,password);
		Statement stmt = conn.createStatement();
		String createTable ="create table student(id int primary key ,name varchar(99),address varchar(99),marks int)";
        int flag = stmt.executeUpdate(createTable);
        if(flag!=-1)
        {
        	System.out.println("Table is created");
        }
        else
        {
        	System.out.println("Table is not created");
        }
		System.out.println("Connection Established....");
	}

}
