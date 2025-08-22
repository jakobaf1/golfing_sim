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

    private static double lengthOfGolfCourse = 10.0; // in meters
    private static double meterToPixelScale = width/lengthOfGolfCourse;
    private static double g = -9.82*meterToPixelScale;

    public static void main(String[] args) {
        launch();
    }


    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();
        scene = new Scene(root, width, height, Color.LIGHTSKYBLUE);

        int distFromEdge = 5;
        int textWidth = 100;
        int textHeight = 25;
        int fontSize = 20;

        // grass
        Rectangle grass = new Rectangle();
        int grassHeight = 200;
        grass.setX(0);
        grass.setY(height - grassHeight);
        grass.setWidth(width);
        grass.setHeight(grassHeight);
        grass.setFill(Color.GREEN);

        // ball
        GolfBall ball = new GolfBall(height, grassHeight, width, meterToPixelScale);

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
        // setupEnterHandler(angle, val -> ball.initialAngle = val, currentAngle, "Angle: ");
        angle.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                try {
                    double value = Double.parseDouble(angle.getText());
                    ball.initialAngle = value;
                    currentAngle.setText("Angle: "+ value);
                    angle.setText("");
                    // TODO: Add visual angle component
                    // TODO: Add path for ball (visually)
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input in " + angle.getId());
                }
            }
        });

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
        // setupEnterHandler(velocity, val -> ball.initialVelocity = val, currentVelocity, "Velocity: ");
        velocity.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                try {
                    double value = Double.parseDouble(velocity.getText());
                    ball.initialVelocity = value*meterToPixelScale;
                    currentVelocity.setText("Velocity: "+ value);
                    velocity.setText("");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input in " + velocity.getId());
                }
            }
        });

        // "Shoot" button
        Button shoot = new Button();
        int buttonWidth = 100;
        shoot.setText("Shoot!");
        shoot.setLayoutX(width - (buttonWidth + distFromEdge));
        shoot.setLayoutY(distFromEdge);
        shoot.setMinSize(buttonWidth, textHeight);
        shoot.setOnAction(event -> {
            // Add a timeline so animation can happen
            int fps = 60;
            double deltaTime = 1.0/fps;
            ball.velocityY = ball.initialVelocity*Math.sin(ball.initialAngle/180*Math.PI);
            ball.velocityX = ball.initialVelocity*Math.cos(ball.initialAngle/180*Math.PI);
            System.out.println("iniVelocity in m: " + ball.initialVelocity/meterToPixelScale + ", iniVelocity in pix: " + ball.initialVelocity + ", Initial velocityX: " + ball.velocityX + ", " + "Initial velocityY: " + ball.velocityY);

            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(deltaTime), e -> {
                double t = deltaTime;

                // y movement: y = 1/2*g*t^2 + v0*t + y0
                ball.y -= 0.5*g*t*t + ball.velocityY*t;
                // System.out.println("ball.y: " + ball.y);
                ball.velocityY += g*t;
                // System.out.println("ball.x: " + ball.x);
                // x movement: x = v0*t
                ball.x += ball.velocityX*t;

                if (ball.y > height - (grassHeight + ball.radius)) {
                    ball.y = height - (grassHeight + ball.radius);
                    ball.setCenterY(ball.y);
                    ball.setCenterX(ball.x);
                } else {
                    ball.setCenterY(ball.y);
                    ball.setCenterX(ball.x);
                }
                
                // TODO: Add bounce

                // TODO: Add friction

            }));
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.play();
        });

        // add elements
        root.getChildren().add(grass);
        root.getChildren().add(ball);
        root.getChildren().add(angleLabel);
        root.getChildren().add(angle);
        root.getChildren().add(velocityLabel);
        root.getChildren().add(velocity);
        root.getChildren().add(shoot);
        root.getChildren().add(currentAngle);
        root.getChildren().add(currentVelocity);

        stage.setScene(scene);
        stage.setTitle("Golfing_sim");
        stage.show();

    }

    private void setupEnterHandler(TextField field, Consumer<Double> assignValue, Label label, String text) {
    field.setOnKeyPressed(event -> {
        if (event.getCode() == KeyCode.ENTER) {
            try {
                double value = Double.parseDouble(field.getText());
                assignValue.accept(value);
                label.setText(text + value);
                field.setText("");
                // TODO: Add visual angle component
                // TODO: Add path for ball (visually)
            } catch (NumberFormatException e) {
                System.out.println("Invalid input in " + field.getId());
            }
        }
    });
}


    

}