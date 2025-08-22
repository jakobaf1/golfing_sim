package com.example;


public class GolfBall {
    double x;
    double y;
    double groundHeight;
    
    double v;
    double v_x;
    double v_y;
    double v_ini;
    double a_x;
    double a_y;
    double theta;

    // Assumed conditions: 25 degrees celsius and 1 atm pressure
    double r = 21.335/1000; // radius in m
    double m = 45.93/1000.0; // mass in  kg
    double g = 9.82; // gravitational acceleration 
    double mu_dyn = 0.26; // dynamic friction coefficient of grass and ball (approximated and varies)
    double mu_stat = 0.30; // dynamic friction coefficient of grass and ball (approximated and varies)
    double A = Math.PI * r*r; // Cross-sectional Area m^2
    double rho_air = 1.22; // kg/m^3
    double C_d = (0.26 + 0.21)/2; // drag coefficient (approximated and varies)
    double C_l = (0.14 + 0.19)/2; // lift coefficient (approximated and varies)
    double e = (0.5+0.8)/2; // Coefficient of restitution (elasticity of golf ball)

    public GolfBall(double grassHeight) {
        this.v_x = 0;
        this.v_y = 0;
        this.a_x = 0;
        this.a_y = 0;
        this.theta = 0;
        this.v_ini = 0;
        this.groundHeight = grassHeight;
        
    }

    public void update(double t) {

        double theta1 = 0;
        boolean onGround = y <= groundHeight + r;

        double F_mu = 0;
        double F_lift = 0;
        
        if (onGround) { // ball is grounded
            double mu = v <= 0 ? mu_stat : mu_dyn; // if the ball has no velocity, the coefficient should be static.
            // Add friction (grass)
            F_mu = g*m*mu; // friction from grass
        } else { // ball is flying
            F_lift = 0.5*rho_air*A*v*v*C_l; // The lift force (force from spin)
            F_mu = 0.5*rho_air*A*v*v*C_d; // Add drag (air resistance)
        }

        // x movement: //
        double F_x = -F_lift * Math.sin(theta) - F_mu*Math.cos(theta);
        double a_x = F_x/m;

        x += 0.5*a_x*t*t + v_x*t;
        v_x += a_x*t;

        // y movement: //
        double F_y = F_lift * Math.cos(theta) - F_mu*Math.sin(theta) - m*g;
        if (y <= groundHeight + r) F_y = 0;
        double a_y = F_y/m;

        y += 0.5*a_y*t*t + v_y*t; // 
        v_y += a_y*t;
        
        // Add bounce if the ball hits the ground
        if (onGround && v_y < 0) {
            e = 0.510 - 0.0375*v_y + 0.000903*v_y*v_y;
            v_y = -e*v_y; // e is the elasticity coefficient.
        }    
        // Update size of velocity
        v = Math.sqrt(v_x*v_x + v_y*v_y);
        // Update angle of motion
        theta = Math.atan2(v_y,v_x) + theta1;



    }

    public void setV_ini(double initialVelocity) {
        v = initialVelocity;
        v_y = initialVelocity*Math.sin(theta/180*Math.PI);
        v_x = initialVelocity*Math.cos(theta/180*Math.PI);
    }

}
