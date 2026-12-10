/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.control;

import javafx.event.EventType;
import org.openjaxml.Task;
import org.openjaxml.ui.SecondaryController;
import org.openjaxml.control.TaskCellController;

import java.io.IOException;
import java.io.UncheckedIOException;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.CheckBox; //after

/**
 *
 * @author frede
 */
public class TaskListCell extends ListCell<Task> {
   /* for the moment display the "title" (TextField) and "codetype" (TextField) and one checkbox of a Task object per line */ 
    private TaskCellController controller=null;
    private HBox renderer=null;
    
    public TaskListCell() {
        try {
            this.controller = new TaskCellController();
            this.renderer = controller.getRoot();
        } catch (UncheckedIOException exc) {
            exc.printStackTrace();
        }
    }
    
    @Override
    public void updateItem(Task obj, boolean empty) {
        super.updateItem(obj, empty);
        if (empty) {
            setText(null);
            setGraphic(null);
        } else {
            //TextField textTitle = new TextField();
            //textTitle.setText(obj.getTitle());
            //HBox hRoot = new HBox(textTitle);
            controller.setTask(obj);
            setText(null);
            setGraphic(renderer);
        }
    }

}
