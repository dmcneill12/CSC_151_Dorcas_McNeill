package src.labs.example.mammals;
//@Author: Dorcas McNeill
//@Date: 6/11/2026
//@Purpose: Main class for Mammal lab
public class Main {
    
public static void main(String[] args){
    
//Instantiating Mammal class
Mammal mammal = new Mammal();

mammal.sit();
try { Thread.sleep(15000);}catch (Exception e){}// Pauses the program for 15 seconds to simulate the mammal sitting for a while

System.out.println("The mammal is no longer sitting....");
mammal.stand();//After 15 secs
mammal.bark();


}
}