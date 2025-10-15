/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_06task2;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Circle;

/**
 *
 * @author 2472608
 */
public class Lab_06Task2 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Rectangle grass = new Rectangle(0, 320, 400, 80);
        grass.setFill(Color.DARKGREEN);

        Rectangle house = new Rectangle(120, 180, 160, 140);
        house.setFill(Color.LIGHTGRAY);
        house.setStroke(Color.BLACK);

        Rectangle door = new Rectangle(185, 270, 30, 50);
        door.setFill(Color.BROWN);

        javafx.scene.shape.Polygon roof = new javafx.scene.shape.Polygon();
        roof.getPoints().addAll(
                120.0, 180.0,
                280.0, 180.0,
                200.0, 100.0
        );
        roof.setFill(Color.RED);
        roof.setStroke(Color.BLACK);

        Rectangle chimney = new Rectangle(175, 120, 20, 50);
        chimney.setFill(Color.GRAY);

        Rectangle windowLeft = new Rectangle(140, 210, 40, 40);
        windowLeft.setFill(Color.LIGHTBLUE);
        windowLeft.setStroke(Color.BLACK);

        Rectangle windowRight = new Rectangle(220, 210, 40, 40);
        windowRight.setFill(Color.LIGHTBLUE);
        windowRight.setStroke(Color.BLACK);

        Line leftVertLine = new Line(160, 210, 160, 250);
        Line leftHorizLine = new Line(140, 230, 180, 230);

        Line rightVertLine = new Line(240, 210, 240, 250);
        Line rightHorizLine = new Line(220, 230, 260, 230);

        Circle sun = new Circle(350, 60, 30);
        sun.setFill(Color.YELLOW);

        Line sunRay1 = new Line(350, 30, 380, 60);
        sunRay1.setStroke(Color.YELLOW);
        Line sunRay2 = new Line(380, 30, 350, 60);
        sunRay2.setStroke(Color.YELLOW);

        Pane root = new Pane(grass, house, door, roof, chimney, windowLeft, windowRight, sun, sunRay1, sunRay2);
        Scene scene = new Scene(root, 520, 520);
        stage.setScene(scene);
        stage.setTitle("Using Rectangles");
        stage.show();

    }

}
