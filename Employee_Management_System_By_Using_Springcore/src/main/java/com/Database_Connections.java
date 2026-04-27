package com;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
@PropertySource("com/application.properties")
public class Database_Connections {
	@Value("${mysqlurl}")
	private String url;
	@Value("${mysqlusername}")
	private String user_name;
	@Value("${mysqlpassword}")
	private String password;
	@Value("${mysqlDriverClass}")
	private String driver_class;
	public Connection mysql_db_connection() {
		try {
			Class.forName(driver_class);
			return DriverManager.getConnection(url, user_name, password);
		} catch(SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return null;
	}
	public Connection oracle_db_connection() {
		try {
			return DriverManager.getConnection(url, user_name, password);
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	@Override
	public String toString() {
		return "Database_Connections [url=" + url + ", user_name=" + user_name + ", password=" + password + ", driver_class=" + driver_class + "]";
	}
}