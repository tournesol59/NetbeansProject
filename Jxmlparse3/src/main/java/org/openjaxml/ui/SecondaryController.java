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

import java.io.IOException;
import org.openjaxml.App;

public class SecondaryController implements Initializable {
    
    //public static SecondaryController INSTANCE;
    	
    @FXML
    private VBox root;
    
    @FXML
    private Label lblId;
    
    @FXML
    private TextField txtTitle;
    
    @FXML
    private TextField txtCode;
        
    @FXML
    private Label lblCheckStatus;
    
    public VBox getRoot() {
	return root;
    }
    
    @FXML
    private ListView<Task> listView;
    
    private ObservableList obsvListTasks = FXCollections.observableArrayList();
    
    @FXML
    public void switchToPrimary() throws IOException {  
        App.setRoot("ui/primary");
    }
        
    public void initialize(URL url, ResourceBundle rb) {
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
                lblId.setText(Integer.toString(taskId));
                //System.out.println("ListView selection changed from oldValue = "
                //    + oldValue.getTitle() + " to new Value = " + newValue.getTitle());
                System.out.println("ListView selection changed");
                txtTitle.setText(newValue.getTitle());
                txtCode.setText(newValue.getCodetype());
            }
        });
        System.out.println("Secondary Controller loaded");
    }
}
