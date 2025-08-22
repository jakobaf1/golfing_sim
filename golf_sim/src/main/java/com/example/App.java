package com.example;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.util.Duration;
import java.util.function.Consumer;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static int width = 1280;
    private static int height = 960;
    private static Controller controller;
    private static GolfBall ball;


    private static double lengthOfGolfCourse = 10.0; // in meters
    private static double meterToPixelScale = width/lengthOfGolfCourse;

    public static void main(String[] args) {
        launch();
    }


    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();
        scene = new Scene(root, width, height, Color.LIGHTSKYBLUE);

        loadGUI(root);

        stage.setScene(scene);
        stage.setTitle("Golfing_sim");
        stage.show();

    }

    private void loadGUI(Group root) {
        int distFromEdge = 5;
        int textWidth = 100;
        int textHeight = 25;
        int fontSize = 20;
        int grassHeight = 200;

        // grass
        Rectangle grass = new Rectangle();
        grass.setX(0);
        grass.setY(height - grassHeight);
        grass.setWidth(width);
        grass.setHeight(grassHeight);
        grass.setFill(Color.GREEN);

        // ball
        ball = new GolfBall(grassHeight/meterToPixelScale);
        Circle ballVisual = new Circle(width/20.0, height - (grassHeight + ball.r*meterToPixelScale), ball.r*meterToPixelScale);
        ball.x = (width/20.0)/meterToPixelScale;
        ball.y = grassHeight/meterToPixelScale + ball.r;
        ballVisual.setFill(Color.WHITE);
        ballVisual.setStroke(Color.BLACK);

        // controller
        controller = new Controller(ball, meterToPixelScale, root);

        // ball stats
        Label currentAngle = new Label("Angle: 0");
        currentAngle.setMinSize(textWidth, textHeight);
        currentAngle.setLayoutX(distFromEdge);
        currentAngle.setLayoutY(height - (textHeight + distFromEdge));
        currentAngle.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, fontSize));

        Label currentVelocity = new Label("Velocity: 0");
        currentVelocity.setMinSize(textWidth, textHeight);
        currentVelocity.setLayoutX(width/5.0);
        currentVelocity.setLayoutY(height - (textHeight + distFromEdge));
        currentVelocity.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, fontSize));
        
        // initial angle
        Label angleLabel = new Label("Angle:");
        angleLabel.setMinSize(textWidth, textHeight);
        angleLabel.setLayoutX(distFromEdge);
        angleLabel.setLayoutY(distFromEdge);
        angleLabel.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, fontSize));

        TextField angle = new TextField();
        angle.setLayoutX(distFromEdge + textWidth);
        angle.setLayoutY(distFromEdge);
        angle.setMinWidth(textWidth);
        angle.setMinHeight(fontSize);

        angle.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) controller.angleInput(angle, currentAngle);});

        // initial velocity
        Label velocityLabel = new Label("Velocity:");
        angleLabel.setMinSize(textWidth, textHeight);
        velocityLabel.setLayoutX(distFromEdge);
        velocityLabel.setLayoutY(2*distFromEdge + textHeight);
        velocityLabel.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, fontSize));

        TextField velocity = new TextField();
        velocity.setLayoutX(distFromEdge + textWidth);
        velocity.setLayoutY(2*distFromEdge + textHeight);
        velocity.setMinWidth(textWidth);
        velocity.setMinHeight(fontSize);

        velocity.setOnKeyPressed(event -> { if (event.getCode() == KeyCode.ENTER) controller.velocityInput(velocity, currentVelocity);});

        // "Shoot" button
        Button shoot = new Button();
        int buttonWidth = 100;
        shoot.setText("Shoot!");
        shoot.setLayoutX(width - (buttonWidth + distFromEdge));
        shoot.setLayoutY(distFromEdge);
        shoot.setMinSize(buttonWidth, textHeight);
        shoot.setOnAction(event -> { controller.ballMovement(height, width, grassHeight, ballVisual); });

        // add elements
        root.getChildren().add(grass);
        root.getChildren().add(ballVisual);
        root.getChildren().add(angleLabel);
        root.getChildren().add(angle);
        root.getChildren().add(velocityLabel);
        root.getChildren().add(velocity);
        root.getChildren().add(shoot);
        root.getChildren().add(currentAngle);
        root.getChildren().add(currentVelocity);
    }

}