package application;

import javafx.scene.control.TextArea;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.layout.HBox; 
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import java.util.Random;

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
    

    public static void handleRandomColor(Menu menu, TextArea textArea) {
        // Generate random green hue
        Random rando = new Random();
        double minHue = 85; // Minimum hue for green
        double maxHue = 170; // Maximum hue for green
        double hue;
        do {
            hue = minHue + rando.nextDouble() * (maxHue - minHue); // Generate hue within the green range
        } while (hue >= 160 && hue <= 190); // Exclude hues of teal

        // Generate random brightness while excluding black
        double brightness;
        do {
            brightness = 0.2 + rando.nextDouble() * 0.8; // Generate brightness between 0.2 and 1.0
        } while (brightness <= 0.05); // Exclude very dark colors close to black

        Color color = Color.hsb(hue, 1.0, brightness);

        // Set the color as the background of the menu
        menu.setStyle("-fx-background-color: #" + color.toString().substring(2)); // Use substring(2) to remove 0x

        // Set the color as the background of the text area
        textArea.setStyle("-fx-control-inner-background: #" + color.toString().substring(2)); // Use substring(2) to remove 0x

        // Set the title to the color code
        String colorCode = String.format("#%02x%02x%02x", (int) (color.getRed() * 255), (int) (color.getGreen() * 255), (int) (color.getBlue() * 255));
        menu.setText("All the Greens! (" + colorCode + ")");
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
