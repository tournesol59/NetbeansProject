/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.ui;

/**
 *
 * @author frede
 */
import org.openjaxml.App;

import org.openjaxml.Task;
import org.openjaxml.dao.TaskDAO;
import org.openjaxml.TaskDataSource;
import org.openjaxml.control.TaskConverter;
import org.openjaxml.control.TaskListCell;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableStringValue;

import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import org.openjaxml.App;
import static org.openjaxml.ui.PrimaryController.INSTANCE;

public class SecondaryController implements Initializable {
    
    public static SecondaryController INSTANCE;
    
    private static TaskDataSource taskDataSource;
    	
    @FXML
    private VBox root;
    
    @FXML
    private TextField txtID;
    
    @FXML
    private TextField txtTitle;
    
    @FXML
    private TextField txtCode;
        
    @FXML
    private Label lblCheckStatus;
        
    public static SecondaryController newInstance() {
        FXMLLoader loader = new FXMLLoader(SecondaryController.class.getResource("secondary.fxml"));
                System.out.println("severe: secundary fxml not loaded");
        
        if (INSTANCE == null) {
            try {
                System.out.println("before loading secundary view");
                loader.load();
                System.out.println("secundary view loaded");
                INSTANCE=loader.getController();
            } catch (IOException e) {
            }
        }
        return INSTANCE;
    } 
    
    @Autowired
    public static void setTaskDataSource(TaskDataSource taskDataSourceDI) {
       taskDataSource  = taskDataSourceDI;
    }
    
    public VBox getRoot() {
	return root;
    }
    
    @FXML
    private ListView<Task> listView;
    
    private ObservableList obsvListTasks = FXCollections.observableArrayList();
    
    private TaskDAO taskDAO;

    
    @FXML
    public void switchToPrimary() throws IOException {  
        App.setRoot("ui/primary");
    }
     
    @FXML
    public void saveOrUpdate() {
        Task task = listView.getSelectionModel().selectedItemProperty().getValue();
        task.setId(Integer.parseInt(txtID.getText()));
        task.setTitle(txtTitle.getText());
        task.setCodeType(txtCode.getText());
        //task.setDueDate(dueDate);
        //task.setComplete(true);
        if (task.getId()< 0) {
            task=taskDAO.save(task);
        }
    }
    
    public void initialize(URL url, ResourceBundle rb) {
        taskDAO = TaskDAO.getInstance();
        
        Task task1 = new Task("Design pack regulations", "css");
        Task task2 = new Task("Test inertial tank sys", "cet");
        
        obsvListTasks.addAll(task1, task2);
        listView.setCellFactory(param -> new TaskListCell());
        listView.setEditable(true);
        listView.setItems(obsvListTasks);
        listView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Task>() {
            @Override
            public void changed(ObservableValue<? extends Task> observable, Task oldValue, Task newValue) {
                int taskId = listView.getSelectionModel().selectedIndexProperty().getValue();
                txtID.setText(Integer.toString(taskId));
                //System.out.println("ListView selection changed from oldValue = "
                //    + oldValue.getTitle() + " to new Value = " + newValue.getTitle());
                System.out.println("ListView selection changed");
                txtTitle.setText(newValue.getTitle());
                txtCode.setText(newValue.getCodeType());
            }
        });
        System.out.println("Secondary Controller loaded");
    }
}
