package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        
    	// Creating text area
    	TextArea textArea = new TextArea();
    	textArea.setPrefSize(300,200);
    	
    	// Creating menu bar
        MenuBar menuBar = JavaFXComponents.createMenuBar(textArea);

        // Creating layout
        VBox root = new VBox();
        root.getChildren().addAll(menuBar, textArea);

        // Creating scene and setting the layout
        Scene scene = new Scene(root, 400, 300);

        // Setting the scene and showing the stage
        primaryStage.setScene(scene);
        primaryStage.setTitle("JavaFX Menu Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
