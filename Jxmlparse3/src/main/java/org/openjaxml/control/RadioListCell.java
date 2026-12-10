/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.control;
import javafx.event.EventType;
import org.openjaxml.ui.PrimaryController;

import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
/**
 *
 * @author frede
 * just to begin, with a single string element
 */
public class RadioListCell extends ListCell<String> {
    @Override
    public void updateItem(String obj, boolean empty) {
        super.updateItem(obj, empty);
        if (empty) {
            setText(null);
            setGraphic(null);
        } else {
            RadioButton radioButton = new RadioButton(obj);
            ToggleGroup group = PrimaryController.getGroup();
            radioButton.setToggleGroup(group);
            // add Listener if wanted
            setGraphic(radioButton);
        }
    }
}
