package com.example;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class GolfBall extends Circle{
    double x;
    double y;
    double radius; // mm to meters
    double velocityX;
    double velocityY;
    double initialVelocity;
    double acceleration;
    double initialAngle;
    double mass = 45.93/1000.0; // g to kg

    public GolfBall(double height, double grassHeight, double width, double meterToPixelScale) {
        // super(width/20.0, height - (grassHeight + radius), 21.335/1000);
        super();

        this.radius = 21.335/1000*meterToPixelScale;
        // this.radius = 5;
        this.x = width/20.0;
        this.y = height - (grassHeight + radius);
        
        setLayoutX(x);
        setLayoutY(y);
        setRadius(radius);

        setFill(Color.WHITE);
        setStroke(Color.BLACK);

        this.velocityX = 0;
        this.velocityY = 0;
        this.acceleration = 0;
        this.initialAngle = 0;
        this.initialVelocity = 0;
        
    }


}
