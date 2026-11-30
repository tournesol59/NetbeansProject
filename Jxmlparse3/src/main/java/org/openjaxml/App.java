package org.openjaxml;

import org.openjaxml.ui.PrimaryController;
import java.util.List;
import java.util.ArrayList;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    public UserModelXML usrmodXml = null;
    public TaskModelXML taskmodXml = null;

    public PrimaryController controller;
    private static Scene scene;
	
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("ui/secondary"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException     
    {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    /* uncomment this to run the real project */
    public static void main(String[] args) {
        launch();
    }
    
      /*** test short run app only for Model Classes ***/ 
    /*
    public static void main(String[] args) {
	// UserModel reduced to single String name (lastName)
        App app = new App();
 	app.usrmodXml = new UserModelXML();
	List<String> listUsers = app.usrmodXml.findUserByName("Michel");
	for (String user : listUsers) {
		System.out.println("utilisateur corresp a Michel "+user);
	}        
        app.taskmodXml = new TaskModelXML();
        List<Task> listTasks = app.taskmodXml.getAllReviewsByTaskTitle("Design of the Conditioning Pack");
        for (Task task : listTasks) {
            System.out.println("Tache corresp a tache Design of Conditioning.. "+task.getTitle());
        }            
    }

    */
}
