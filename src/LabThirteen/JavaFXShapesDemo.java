package LabThirteen;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class JavaFXShapesDemo extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create a Line
        Line line = new Line();
        line.setStartX(50);
        line.setStartY(50);
        line.setEndX(300);
        line.setEndY(50);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(3);

        // Create a Rectangle
        Rectangle rectangle = new Rectangle();
        rectangle.setX(50);
        rectangle.setY(100);
        rectangle.setWidth(200);
        rectangle.setHeight(100);
        rectangle.setFill(Color.LIGHTGREEN);
        rectangle.setStroke(Color.DARKGREEN);
        rectangle.setStrokeWidth(2);

        // Create Text
        Text text = new Text();
        text.setText("Welcome to JavaFX!");
        text.setX(50);
        text.setY(270);
        text.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        text.setFill(Color.RED);

        // Create additional shapes for demonstration

        // Another Line (diagonal)
        Line diagonalLine = new Line();
        diagonalLine.setStartX(300);
        diagonalLine.setStartY(100);
        diagonalLine.setEndX(450);
        diagonalLine.setEndY(200);
        diagonalLine.setStroke(Color.PURPLE);
        diagonalLine.setStrokeWidth(2);

        // Another Rectangle (with rounded corners)
        Rectangle roundedRect = new Rectangle();
        roundedRect.setX(300);
        roundedRect.setY(220);
        roundedRect.setWidth(150);
        roundedRect.setHeight(80);
        roundedRect.setArcWidth(20);
        roundedRect.setArcHeight(20);
        roundedRect.setFill(Color.LIGHTYELLOW);
        roundedRect.setStroke(Color.ORANGE);
        roundedRect.setStrokeWidth(2);

        // Additional Text
        Text labelText = new Text();
        labelText.setText("Shapes Demo");
        labelText.setX(320);
        labelText.setY(250);
        labelText.setFont(Font.font("Verdana", FontWeight.NORMAL, 14));
        labelText.setFill(Color.DARKBLUE);

        // Create Group and add all shapes
        Group root = new Group();
        root.getChildren().addAll(line, rectangle, text, diagonalLine, roundedRect, labelText);

        // Create Scene
        Scene scene = new Scene(root, 500, 350);
        scene.setFill(Color.WHITE);

        // Configure Stage
        primaryStage.setTitle("JavaFX Shapes Demo");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);

        // Display the Stage
        primaryStage.show();

        // Console output
        System.out.println("JavaFX Application Started Successfully!");
        System.out.println("Window Title: " + primaryStage.getTitle());
        System.out.println("Scene Size: 500 x 350");
    }

    public static void main(String[] args) {
        System.out.println("--- JavaFX Shapes Demo ---");
        System.out.println("Launching JavaFX Application...\n");
        launch(args);
    }
}
