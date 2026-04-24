package in.ineuron.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JdbcUtil {
	
	private JdbcUtil()
	{
		
	}
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static Connection getJdbcConnection() throws SQLException, IOException
	{
		Properties property = new Properties();
		FileInputStream fis = new FileInputStream("src\\in\\ineuron\\properties\\Properties");
		property.load(fis);
		String url = property.getProperty("url");
		String username = property.getProperty("user");
		String password = property.getProperty("password");
		Connection connection = DriverManager.getConnection(url,username,password);
		return connection;
	}

}
