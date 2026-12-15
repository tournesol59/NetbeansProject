package org.openjaxml.dao;

import org.openjaxml.Task;

import java.io.IOException;
import java.sql.*;

public interface IDatabase {

	public Connection getConnection() throws Exception;
}
