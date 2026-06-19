package org.openjaxml;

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
public class App { //extends Application {

	private static UserModelXML usrmodXml = new UserModelXML();
	/*
    private static Scene scene;
	
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
   */
   public static void main(String[] args) {
	    // UserModel reduced to single String name (lastName)
        App app = new App();
 	app.usrmodXml = new UserModelXML();
	List<String> listUsers = app.usrmodXml.findUserByName("Prevost");
	for (String user : listUsers) {
		System.out.println("utilisateur corresp a Prevost "+user);
	}
   }
}
