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
import org.openjaxml.User;
import org.openjaxml.UserModelXML;
import org.openjaxml.control.RadioListCell;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.ListView;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;


public class PrimaryController implements Initializable {
    
    public static PrimaryController INSTANCE;
    	
    @FXML
    private VBox root;
        
    @FXML
    private Label lblFirst;
    
    @FXML
    private Label lblLast;    
    
    @FXML
    private Label labelSelect;
 
    @FXML
    private TextField txtFirst;
    
    @FXML
    private TextField txtLast;    
    
    @FXML
    private TextField txtSelect;
    
    @FXML
    private ListView<String> listView;
    
    private ObservableList<String> lastnames = FXCollections.observableArrayList();
        
    private User selectUser;
    
    public static PrimaryController newInstance() {
        FXMLLoader loader = new FXMLLoader(PrimaryController.class.getResource("primary.fxml"));
                System.out.println("severe: primary fxml not loaded");
        
        if (INSTANCE == null) {
            try {
                System.out.println("before loading primary view");
                loader.load();
                System.out.println("primary view loaded");
                INSTANCE=loader.getController();
            } catch (IOException e) {
            }
        }
        return INSTANCE;
    } 
    
    public VBox getRoot() {
	return root;
    }
    
    @FXML
    public void switchToSecondary() throws IOException {  
        App.setRoot("ui/secondary");
    }
    
    public UserModelXML usrmodXml;// = new UserModelXML();
    
    public static ToggleGroup group = new ToggleGroup();
    
    public static ToggleGroup  getGroup() {
        return group;
    }
    
    public void initialize(URL url, ResourceBundle rb) {
        usrmodXml = UserModelXML.getInstance();
        List<String> allUsers = usrmodXml.findAllUsers();
        lastnames.addAll(allUsers);
        //lastnames.addAll("Michel", "Lajous", "Fourmeaux");
        listView.setItems(lastnames);
        listView.setCellFactory(param -> new RadioListCell());
        txtSelect.setText("radio selection");
        group.selectedToggleProperty().addListener(new ChangeListener<Toggle>()
        {
            public void changed(ObservableValue<? extends Toggle> ob, Toggle old_toggle, Toggle new_togggle)
            {
               RadioButton rb = (RadioButton) group.getSelectedToggle();
               if (rb != null) {
                   String strName = rb.getText();
                   // change the label
                   System.out.println("Radiobutton selected : "+strName);
                   txtSelect.setText(strName);
               }
            }
        });
        /*
       	List<String> listUsers = usrmodXml.findUserByName("Michel"); 
        lblFirst.setText(listUsers.get(0));  // as a first attenmpt
        lblLast.setText(listUsers.get(0));
        */
        listView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            public void changed(ObservableValue<? extends String> ob, String oldValue, String newValue)
            {
                int itemId = listView.getSelectionModel().getSelectedIndex();
                System.out.println("Change List Item "+itemId+ ", oldValue="+oldValue+", newValue="+newValue);
                txtLast.setText(allUsers.get(itemId));
            }
        });
    }
}
