package src.labs.example.physics;

/*
@Author: Dorcas McNeill
@Date: 6/15/2026
@Purpose: Physics lab
*/

public class Main {
    
    public static void main(String[] args) {

        //Call to calculate distance
        Physics physics = new Physics();
        double velocity = 10; // meters per second
        double time = 30; // seconds
        double result = physics.getDistance(velocity, time);
        System.out.println("The distance traveled is: " + result + " miles.");

        //Call to calculate momentum
        double momentumResult = physics.getMomentum(10,20);
        System.out.println("The momentum is: " + momentumResult );
 
        //Calculate velocity without time
        double velocityWithoutTime = physics.getVelocityWithoutTime();
        System.out.println("The velocity without time is: " + velocityWithoutTime + " miles per hour.");

        //Call to calculate velocity
        double velocityResult = physics.getVelocity(10, 15);
        System.out.println("The velocity is: " + velocityResult + " mph.");

        //Call to calculate force
        double forceResult = physics.getForce(10, 5);
        System.out.println("The force is: " + forceResult + " kg m/s^2.");

        //Call to calculate work
        double workResult = physics.getWork(50, 10);
        System.out.println("The work is: " + workResult + " joules.");

        //Call to calculate kinetic energy
        double kineticEnergyResult = physics.getKineticEnergy(10, 20);
        System.out.println("The kinetic energy is: " + kineticEnergyResult + " joules.");

        //Call to calculate potential energy
        double potentialEnergyResult = physics.getPotentialEnergy(10, 5);
        System.out.println("The potential energy is: " + potentialEnergyResult + " joules.");

        //Call to calculate displacement
        double displacementResult = physics.getDisplacement(10, 5, 2);
        System.out.println("The displacement is: " + displacementResult + " miles.");

        //Call to calculate displacment with Average Velocity
        double displacementAvgVelocityResult = physics.getDisplacementAvgVelocity(10, 20, 7);   
        System.out.println("The displacement with average velocity is: " + displacementAvgVelocityResult + " miles.");
        
        //Call to calculate time from stopped position
        double timeFromStoppedResult = physics.getTimeFromStoppedPosition(10, 5);
        System.out.println("The time from stopped position is: " + timeFromStoppedResult + " seconds.");

        //Call to calculate Average Velocity
        double avgVelocityResult = physics.getAvgVelocityInUniformMotion(10, 20);
        System.out.println("The average velocity in uniform motion is: " + avgVelocityResult + " mph.");

        //Call to calculate vertical velocity
        double verticalVelocityResult = physics.getVerticalVelocity(10, 5);
        System.out.println("The vertical velocity is: " + verticalVelocityResult + " mph.");

        //Call to calculate velocity vector of missle
        double velocityVectorResult = physics.getVelocityVectorOfMissle(10, 20);
        System.out.println("Velocity vector of missle is: " + velocityVectorResult + "mph.");
        
        
        //Call to calculate hypotenuse of triangle
        double hyptResult = physics.getHypotenuseOfTriangle(4,3 );
        System.out.println("The angle theta for the right triangle is: " + hyptResult + " degrees.");

        double hypotenuse = Math.sqrt((3 * 3) + (4 * 4));
        System.out.println("The hypotenuse of the triangle is: " + hypotenuse + " inches.");


     



        //Checking to see if angle is greater that 37 or less than 36.87 degrees
        if(hyptResult > 37 || hyptResult < 36.87){
            physics.logInvalidAngleInfo(hyptResult);
        }
        else{
            physics.logValidAngleInfo(hyptResult);
        }

        //Call to calculate distance from the Earth to the Sun
        double lightSpeed = physics.getLightSpeedInMPH();
        double timeFromSunToEarth = physics.getTimeFromSunToEarthInHours();
        double earthToSunDistance = physics.getDistance(lightSpeed, timeFromSunToEarth);

        System.out.println("The calculated distance from Earth to Sun is: " + earthToSunDistance + " miles.");
        double knownDistance = physics.getKnownDistanceToEarth();
        
        if(earthToSunDistance != knownDistance){physics.logEarthToSunInvalidDistance();
    }

}   
}



