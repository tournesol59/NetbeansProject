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

import java.io.IOException;
import org.openjaxml.App;

public class SecondaryController implements Initializable {
    
    //public static SecondaryController INSTANCE;
    	
    @FXML
    private VBox root;
    
    public VBox getRoot() {
	return root;
    }
        
    @FXML
    public void switchToPrimary() throws IOException {  
        App.setRoot("ui/primary");
    }
        
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Secondary Controller loaded");
    }
}
