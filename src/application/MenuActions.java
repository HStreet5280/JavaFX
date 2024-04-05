package application;

import javafx.scene.control.TextArea;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox; 
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MenuActions {
	
	
    public static void handleDateAndTime(TextArea textArea) {
        // Get current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy h:mm a");
        String formattedDateTime = currentDateTime.format(formatter);

        // Print date and time to text area
        printToTextArea(textArea, "Current Date and Time: " + formattedDateTime);
    }
    

    public static void handlePrintToFile(TextArea textArea) {
        // Method for handling 'Prints Text to a File' action
        // Create a new window
    	Stage printWindow = new Stage();
    	printWindow.initModality(Modality.APPLICATION_MODAL);
    	printWindow.setTitle("save to File");
    	
    	// Create label with message
    	Label label = new Label("Would you like to save?");
    	
    	// Create buttons
    	Button yesButton = new Button("Yes");
    	Button noButton = new Button("No");
    	
    	// Button actions
    	yesButton.setOnAction(event -> {
            if (saveToFile(textArea.getText())) {
                label.setText("File Saved Successfully");
            } else {
                label.setText("Error Saving File");
            }
            VBox layout = new VBox(20);
            layout.getChildren().addAll(label);
            layout.setAlignment(Pos.CENTER);
            Scene scene = new Scene(layout, 250, 100);
            printWindow.setScene(scene);
    	});
    	
    	noButton.setOnAction(Event -> {
    		label.setText("File Was Not Saved");
    		VBox layout = new VBox(20);
    		layout.getChildren().addAll(label);
    		layout.setAlignment(Pos.CENTER);
    		Scene scene = new Scene(layout, 250, 100);
    		printWindow.setScene(scene);
    	});
    	
    	// Set up button layout
    	HBox buttonLayout = new HBox(10);
    	buttonLayout.getChildren().addAll(label, yesButton, noButton);
    	buttonLayout.setAlignment(Pos.CENTER);
    	
        // Set up layout
        VBox layout = new VBox(20);
        layout.getChildren().addAll(label, buttonLayout); // Add buttonLayout instead of yesButton and noButton
        layout.setAlignment(Pos.CENTER);
    	
    	// Set up scene and show window
    	Scene scene = new Scene(layout, 250, 150);
    	printWindow.setScene(scene);
    	printWindow.showAndWait();
    }
    
    
    private static boolean saveToFile(String text) {
    	// Define the File Path
    	String filePath = "C:/Users/stree/eclipse-workspace/csc372mod3/Mod3Saves.txt";
    	
    	// Write text to file
    	try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
    		writer.write(text);
    		return true; // Return true if filed saved successfully
    	} catch (IOException e) {
    		e.printStackTrace();
    		return false; // Return false if there is error saving the file
    	}
    }
    

    public static void handleRandomColor() {
        // Method for handling 'Randomly Changes the Window to a Hue of Green' action
        System.out.println("Randomly Changes the Window to a Hue of Green");
    }

    public static void handleExit() {
        // Method for exiting the program
    	// Create a new window
    	Stage exitWindow = new Stage();
    	exitWindow.initModality(Modality.APPLICATION_MODAL);
    	exitWindow.setTitle("Exit Program");
    	
    	// Create label 
    	Label label = new Label("Would you like to close the program?");
    	
    	// Create buttons
    	Button yesButton = new Button("Yes");
    	Button noButton = new Button("No");
    	
    	// Button Actions
    	yesButton.setOnAction(event -> {
    		System.exit(0); // Closes the program    		
    	});
    	noButton.setOnAction(event -> {
    		label.setText("Resuming Program");
    		VBox layout = new VBox(20);
    		layout.getChildren().addAll(label);
    		layout.setAlignment(Pos.CENTER);
    		Scene scene = new Scene(layout, 250, 100);
    		exitWindow.setScene(scene);
    	});
        
    	// Set up button layout
    	HBox buttonLayout = new HBox(10);
    	buttonLayout.getChildren().addAll(label, yesButton, noButton);
    	buttonLayout.setAlignment(Pos.CENTER);
    	
        // Set up layout
        VBox layout = new VBox(20);
        layout.getChildren().addAll(label, buttonLayout); // Add buttonLayout instead of yesButton and noButton
        layout.setAlignment(Pos.CENTER);

    	
    	// Set up scene and show window
    	Scene scene = new Scene(layout, 300, 150);
    	exitWindow.setScene(scene);
    	exitWindow.showAndWait();
    }

    public static void printToTextArea(TextArea textArea, String message) {
        // Method to print a message to the text area
        // This method can be reused by different action handlers
        textArea.appendText(message + "\n");
    }
}
