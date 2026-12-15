/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.dao;
/**
 *
 * @author frede
 */
import org.openjaxml.TaskDataSource;
import java.io.IOException;
import java.sql.*;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowired;


public class DatabaseInject implements IDatabase {

    @Autowired
    public TaskDataSource taskDataSource;

    public DatabaseInject(TaskDataSource taskDataSource) {
        this.taskDataSource = taskDataSource;
    }
    
    public Connection getConnection() throws Exception {
	return DriverManager.getConnection(taskDataSource.getDatabUrl(), taskDataSource.getUserName(), taskDataSource.getPassword());
    }
    
}
