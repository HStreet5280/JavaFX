package application;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;

public class JavaFXComponents {
    public static MenuBar createMenuBar(TextArea textArea) {
        // Creating menu items
        MenuItem item1 = new MenuItem("Display the Current Date and Time");
        MenuItem item2 = new MenuItem("Prints Text to a File");
        MenuItem item3 = new MenuItem("Randomly Changes the Window to a Hue of Green");
        MenuItem item4 = new MenuItem("Exit the Program");

        // Creating menus and adding items
        Menu menu1 = new Menu("When is it?");
        menu1.getItems().add(item1);
        Menu menu2 = new Menu("Save");
        menu2.getItems().add(item2);
        Menu menu3 = new Menu("All the Greens!");
        menu3.getItems().add(item3);
        Menu menu4 = new Menu("Close");
        menu4.getItems().add(item4);
        
        // Event handlers for menu items
        item1.setOnAction(event -> MenuActions.handleDateAndTime(textArea));
        item2.setOnAction(event -> MenuActions.handlePrintToFile(textArea));
        item3.setOnAction(event -> MenuActions.handleRandomColor(menu3, textArea));
        item4.setOnAction(event -> MenuActions.handleExit());

        // Creating menu bar and adding menus
        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(menu1, menu2, menu3, menu4);

        return menuBar;
    }
}
