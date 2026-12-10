        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.control;

import org.openjaxml.Task;
import javafx.util.StringConverter;
/**
 *
 * @author frede
 */
public class TaskConverter<T> extends StringConverter<Task> {
    @Override
    public Task fromString(final String taskName) {
        return new Task(taskName, "ctl");
    }
    
    @Override
    public String toString(final Task task) {
        if (task == null) {
            return null;
        }
        return task.getTitle();
    }
} 
