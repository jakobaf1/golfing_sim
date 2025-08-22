package com.example;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class Controller {

    private GolfBall ball;
    private double meterToPixelScale;
    private Group root;

    public Controller(GolfBall ball, double meterToPixelScale, @SuppressWarnings("exports") Group root) {
        this.ball = ball;
        this.meterToPixelScale = meterToPixelScale;
        this.root = root;
    }

    public void angleInput(TextField angle, Label currentAngle) {
        try {
            double value = Double.parseDouble(angle.getText());
            ball.theta = value;
            currentAngle.setText("Angle: "+ value);
            angle.setText("");
            ball.setV_ini(ball.v_ini);

            // TODO: Add visual angle component
            // TODO: Add path for ball (visually)


        } catch (NumberFormatException e) {
            System.out.println("Invalid input in " + angle.getId());
        }
    }

    public void velocityInput(TextField velocity, Label currentVelocity) {
        try {
            double value = Double.parseDouble(velocity.getText());
            ball.v_ini = value;
            ball.setV_ini(value);
            
            currentVelocity.setText("Velocity: "+ value);
            velocity.setText("");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input in " + velocity.getId());
        }
    }

    public void ballMovement(double height, double width, double grassHeight, @SuppressWarnings("exports") Circle ballVisual) {
        // Add a timeline so animation can happen
            int fps = 300;
            double deltaTime = 1.0/fps;

            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(deltaTime), e -> {

                // add tracing lines to see the path of the ball
                if (ball.v > ball.r) {
                    Circle tracing = new Circle(ball.x*meterToPixelScale, height - ball.y*meterToPixelScale, ball.r*meterToPixelScale);
                    tracing.setOpacity(0.2);
                    tracing.setFill(Color.RED);
                    tracing.setStroke(Color.RED);
                    root.getChildren().add(tracing);
                }
                

                // update ball movement
                ball.update(deltaTime);

                // if (ball.y < ball.r + grassHeight/meterToPixelScale) {
                //     ball.y = ball.r + grassHeight/meterToPixelScale;
                // }
                
                // if (ball.x > width/meterToPixelScale - ball.r || ball.x < ball.r) {
                //     ball.x = ball.x < ball.r ? ball.r : width/meterToPixelScale - ball.r;
                // }

                ballVisual.setCenterX(ball.x*meterToPixelScale);
                ballVisual.setCenterY(height - ball.y*meterToPixelScale);                
            }));
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.play();
    }

    // method for determining whether the ball hits the ground
    public boolean onGround() {
        return false;
    }

}
