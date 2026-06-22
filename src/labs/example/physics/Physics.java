package src.labs.example.physics;
/*
@Author: Dorcas McNeill
@Date: 6/15/2026
@Purpose: Physics lab
*/

import java.lang.Math;



public class Physics {
    final static double GRAVITY = 9.81; 
public static double getDistance(double velocity, double time){
    // x =VT
  
    double distance = velocity * time;

    return distance;
}
public static double getMomentum(double mass, double velocity){
    // p = mv
    double momentum = mass * velocity;

    return momentum;

}

public static double getVelocityWithoutTime(){
    
    double u = 20;
    double a = 5;
    double s = 2;
    double velocity = Math.sqrt((u * u) + (2 * a * s));
    return velocity;
}
public static double getVelocity(double distance, double time){
    // v = d/t
    double velocity = distance / time;
    return velocity;


}
public static double getForce(double mass, double acceleration){
    // F = ma
    double force = mass * acceleration;
    return force;
}
 public static double getWork(double force, double distance){
    // W = Fd
    double work = force * distance;
    return work;
 }

 public static double getKineticEnergy(double mass, double velocity){
    // KE = 1/2 mv^2
    double kineticEnergy = 0.5 * mass * velocity * velocity;
    return kineticEnergy;
 }
 public static double getPotentialEnergy(double mass, double height){
    // PE = mgh
    double potentialEnergy = mass * GRAVITY * height;
    return potentialEnergy;
 }
 public static double getDisplacement(double initialVelocity, double time, double acceleration){
    // s = ut + 1/2 at^2
    double displacement = (initialVelocity * time) + (0.5 * acceleration * time * time);
    return displacement;
 }
 public static double getDisplacementAvgVelocity(double initialVelocity, double finalVelocity, double time){
    // s = ((u + v)/2) * t
    double displacement = ((initialVelocity + finalVelocity) / 2) * time;
    return displacement;
 }
 public static double getTimeFromStoppedPosition(double displacement, double acceleration){
    // t = sqrt(2s/a)
    double time = Math.sqrt((2 * displacement) / acceleration);
    return time;
 } 
 public static double getAvgVelocityInUniformMotion(double displacement, double time){
    // v = s/t
    double velocity = displacement / time;
    return velocity;
 }
 public static double getVerticalVelocity(double initialVelocityY, double time){
    // v = u + at
    double verticalVelocity = initialVelocityY - (GRAVITY * time);
    return verticalVelocity;
 }
 public static double getVelocityVectorOfMissle(double velocityX, double velocityY){
    // v = sqrt(vx^2 + vy^2)
    double velocity = Math.sqrt((velocityX * velocityX) + (velocityY * velocityY));
    return velocity;
 }

}
