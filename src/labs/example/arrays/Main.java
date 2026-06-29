package src.labs.example.arrays;
//@Author: Dorcas McNeill
//@Date: 6/23/2026
//@Purpose: Array Lab
public class Main {
    
    public static void main(String[] args){
        ArrayOperations arrayOperations = new ArrayOperations();

        arrayOperations.createNewArray(15);

         int[] unsorted = {45, 12, 78, 3, 25, 90, 11, 67, 34, 1,49, 22, 88, 16, 59, 7, 39, 95, 28, 63,5, 71, 84, 18, 21, 86, 41, 56, 73, 9,27, 66, 81, 20, 37, 92, 24, 53, 76, 6,33, 87, 10, 69, 44, 2, 97, 30, 61, 50

        };

           //Sort array and display months and days
        arrayOperations.sortArray(unsorted);

       
        arrayOperations.getDaysAndMonths();







    }



}
