JavaFX

This repository contains a JavaFX project demonstrating GUI menus and interactive features. The application allows users to display the current date and time, save text to a file, dynamically change GUI colors, and exit the program gracefully. It is designed for learning and showcasing JavaFX components and event handling.

Features

Menu-driven interface for easy navigation

Display current date and time in the text area

Save text area content to a file

Randomly change background colors of menus and text area

Confirmation window before exiting the program

Project Structure
csc372mod3/
└── application/
    ├── Main.java            # Launches the JavaFX application
    ├── JavaFXComponents.java # Creates the menu bar
    ├── MenuActions.java      # Handles menu actions and events

How to Run

Clone the repository:

git clone https://github.com/HStreet5280/JavaFX.git
cd JavaFX/csc372mod3


Compile the project (replace /path/to/javafx-sdk/lib with your JavaFX SDK path):

javac -d out --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml application/*.java


Run the application:

java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml application.Main

Usage

When is it? – Display current date and time

Save – Print text area content to a file

All the Greens! – Randomly change GUI colors

Close – Confirmation window before exiting