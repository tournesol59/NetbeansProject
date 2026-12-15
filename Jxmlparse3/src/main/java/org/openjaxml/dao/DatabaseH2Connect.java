package org.openjaxml.dao;

import java.io.IOException;
import java.sql.*;

public class DatabaseH2Connect implements IDatabase {

	public Connection getConnection() throws Exception {
		return DriverManager.getConnection("jdbc:h2:~/mytaskdb", "SA", "");
	}
}
