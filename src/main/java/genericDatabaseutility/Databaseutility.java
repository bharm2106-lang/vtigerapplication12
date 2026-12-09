package genericDatabaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Databaseutility {
	Statement stat;
	Connection conn;
	ResultSet result;
	
	public void connectToDatabase() throws ClassNotFoundException, SQLException {
		//step1: register to db
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//step2: get connection for database
		conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/STUDENT","root","BhaktiR@1998");
	}
	
	public void excuteAndgetDataFromDatabase(String query) throws SQLException
	{
		//step3:create statement
	stat = conn.createStatement();
	
	//step4
	ResultSet result = stat.executeQuery(query);
	boolean flag = false;
	while(result.next()) {
		String actual = result.getString(0);
		if(actual.contains(actual)) {
			flag=true;
			break;
		}
	}
	if(flag==true) {
		System.out.println("--data is verified--");
	}else {
		System.out.println("--data is not present--");
	}
	}
	
	
	public ResultSet executeSelectQuery(String query) {
		ResultSet result = null;
		try {
			Statement stat = conn.createStatement();
			result = stat.executeQuery(query);
		}
		catch(Exception e) {
		}
		return result;
	}
	
	
	
	public int executeNonSelectQuery(String query) {
		int result = 0;
		try {
			Statement stat = conn.createStatement();
			result = stat.executeUpdate(query);
		}
		catch(Exception e) {
		}
		return result;
	}
	
	
	
	public int executeUpdate(String query) { //execute insert update delete
		return 0;
	}
	
	public int getRowCount(String query) { //get a row count
		return 0;
	}
	
	public int getColumnCount(String query) { //get column count
		return 0;
	}
	
	public boolean inDataBaseConnected() { //check db connection
		return false;
	}
	
	public void closeDataBase() throws SQLException { //close database
		conn.close();
	}
}

