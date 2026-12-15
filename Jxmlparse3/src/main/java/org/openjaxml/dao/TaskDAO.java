package org.openjaxml.dao;

import org.openjaxml.Task;

import java.io.*;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.lang.Iterable;
import java.util.Iterator;
import java.util.ListIterator;

import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;

//@Configuration
public class TaskDAO implements IEntityDAO<Task> {

	// constants
	private static final String SQL_SAVE_ENTITY = 
			"INSERT INTO tbltask(title, codetype, complete, duedate) VALUES (:?, :?, :?, :?)";
        private static final String SQL_UPDATE_ENTITY =
                        "UPDATE tbltask title=?, codetype=?, complete=?, duedate=? WHERE id=?";
        
	private static final String SQL_COUNT = 
			"SELECT count(*) FROM tbltask";
	
	// Properties and Constructor
	public static TaskDAO INSTANCE;

	private IDatabase databaseAccess;

	private static Connection connect;
	
	private TaskDAO() {
		try {
			databaseAccess = new DatabaseH2Connect();
			connect = databaseAccess.getConnection();
		} catch (Exception e) {
			System.out.println("TaskDAO Constructor error");
			e.printStackTrace();
		}
	}

	public static TaskDAO getInstance() {
		if (INSTANCE == null)  {
                    INSTANCE = new TaskDAO();
		}
		return INSTANCE;
	}
	
	public List<Task> findAll() {
		List<Task> listtasks = new ArrayList<Task>();
                
		Task task1 = new Task("Design pack regulations", "css");
		Task task2 = new Task("Test inertial tank sys", "cet");
		listtasks.add(task1);
                listtasks.add(task2);

		return listtasks;
	}
	
	public Task save(Task task) {
		try {
			PreparedStatement pstmt = connect.prepareStatement(SQL_SAVE_ENTITY); //, Statement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, task.getTitle());
			pstmt.setString(2, task.getCodeType());
			pstmt.setBoolean(3, task.isComplete());
			pstmt.setDate(4, new java.sql.Date(task.getDueDate().getTime()));
			int numRows = pstmt.executeUpdate();
                        /*
			ResultSet generatedKeys = pstmt.getGeneratedKeys();
			
			pstmt = connect.prepareStatement(SQL_COUNT);
                        ResultSet query = pstmt.executeQuery();
                        int count = query.getInt(1);
                        // the info we needed
                        task.setId(count);
		    
			generatedKeys.close();
                        */
                        if (numRows >0) {
                            System.out.println("Task "+task.getId()+" with title="+task.getTitle()+" was saved successfully");
                        }
                        else {
                            System.out.println("Task "+task.getId()+" with title="+task.getTitle()+" save operation failed");
                        }                        
			pstmt.close();
                        return task;
		} catch (Exception e) {
			System.out.println("Task DAO exception in save "+task.getId());
                        e.printStackTrace();
			return null;
		}
	}

        public void update(Task task) {
            try {
                PreparedStatement pstmt = connect.prepareStatement(SQL_UPDATE_ENTITY);
                pstmt.setString(1, task.getTitle());
		pstmt.setString(2, task.getCodeType());
		pstmt.setBoolean(3, task.isComplete());
		pstmt.setDate(4, new java.sql.Date(task.getDueDate().getTime()));
                pstmt.setInt(5, (int) (task.getId()));
		pstmt.executeUpdate();
                pstmt.close();         
            } catch (Exception e) {
                System.out.println("Task DAO exception in update");
                e.printStackTrace();
            }
        }
}

