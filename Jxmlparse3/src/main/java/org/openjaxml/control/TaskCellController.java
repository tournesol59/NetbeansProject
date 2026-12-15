/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.control;

import org.openjaxml.User;
import org.openjaxml.Task;
import org.openjaxml.ui.SecondaryController;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.HBox;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import org.openjaxml.ui.PrimaryController;

/**
 *
 * @author frede
 */
public class TaskCellController implements Initializable {
  
    private static final String TAG = SecondaryController.class.getSimpleName();

    @FXML
    private HBox root;
    
    public HBox getRoot() {
        return root;
    }
    
    private Task task;

    @FXML
    private CheckBox chkCompleted;
    
    @FXML
    private TextField txtTitle;
    
    @FXML
    private TextField txtCodeType;
    
    public TaskCellController() throws UncheckedIOException {
        try {
            FXMLLoader loader = new FXMLLoader(TaskCellController.class.getResource("TaskListCell.fxml"));
            loader.setController(this);
            root = loader.load();
        } catch (IOException exc) {
            System.out.println("severe: TaskListCell fxml not loaded"); 
            throw new UncheckedIOException(exc);
        }
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }

    public void setTask(Task inTask) {
        this.task = inTask;
        txtTitle.setText(inTask.getTitle());
        txtCodeType.setText(inTask.getCodeType());
        
    }
}
