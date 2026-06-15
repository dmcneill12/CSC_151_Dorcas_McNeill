package src.labs.example.mammals;
/*
@Author: Dorcas McNeill
@Date: 6/3/2026
@Purpose: Mammal lab
*/
public class Mammal {

    //Mammal attributes 
    public static String eyeColor = "brown"; // String representation of Eye color of mammal
    public static String hairColor = "black"; // String representation of Hair color of mammal
    public static String bodyTemp = "98.0";// Body temperature in Fahrenheit
    public static String age = "5"; // String representation of Age in years
    public static String weight = "455.0"; //Weight in pounds
    public static String name = "Dave"; // String representation of Name 



    //Entry point of program
public static void main(String[] args){
    getMammalDetails();

}

public static void run(){
    return;
    //This method allos the mammal to run
}
public static void sit(){
    System.out.println("The mammal is sitting.....");
    //This method allows the mammal to sit
}
public static void stand(){
    System.out.println("The mammal is standing.");
    //This method allows the mammal to stand
}
public static void bark(){
    System.out.println("The mammal is barking.");
    //This method allows the mammal to bark
}

public static void eat(){
    return; 
//This method allows the mammal to eat
}

public static void sleep(){
    return; 
//This method allows the mammal to sleep
}

public static void scratch(){
    return; 
    //This method allows the mammal to scratch 
}

public static void walk(){
    return; 
 //This method allows the mammal to walk
}

public static void drink(){
    return; 
    //This method allows the mammal to drink
}

public static void play(){
    return; 
    //This method allows the mammal to play
}

public static void growl(){
    return; 
    //This method allows the mammal to growl
}

public static void hibernate(){
    return; 
    //This method allows the mammal to hibernate
}


public static void getMammalDetails() {
    //This method prints the details of the mammal
   System.out.println("Eye Color: " + eyeColor);
   System.out.println("Hair Color: " + hairColor);
    System.out.println("Body Temperature in Fahrenheit: " + bodyTemp);
    System.out.println("Age in years: " + age);
    System.out.println("Weight in pounds: " + weight);
    System.out.println("Name: " + name);

}



}