package src.labs.example.arrays;
//@Author: Dorcas McNeill
//@Date: 6/23/2026
//@Purpose: Arrays Lab
public class ArrayOperations {
    
    //Creating Array 
public static void createNewArray(int val){

    int[] newArray = new int[val];

    for(int i = 0; i < newArray.length; i++){
        newArray[i] = val + i;
    }
    displayArray(newArray);
     
}

private static void displayArray(int[] array){
    System.out.println("I created a new array and it now has " + array.length + " items in it");
    System.out.println("The array items and their values are listed below: ");

    for(int i = 0; i < array.length; i++){
        System.out.println(array[i]);
    }
}

public static void sortArray(int[] unsorted){

        // Bubble-sort logic
        for (int i = 0; i < unsorted.length - 1; i++) {
            for (int j = 0; j < unsorted.length - 1 - i; j++) {

                if (unsorted[j] > unsorted[j + 1]) {
                    // Swapping values
                    int temp = unsorted[j];
                    unsorted[j] = unsorted[j + 1];
                    unsorted[j + 1] = temp;
                }
            }
}
    System.out.println("Sorted Array: ");
     for(int i = 0; i < unsorted.length; i++){
            System.out.println(unsorted[i]);
        }

}

public static void getDaysAndMonths(){
     int[] daysInMonths = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
      String[] months = {"January", "February", "March", "April","May", "June", "July", "August","September", "October", "November", "December"
        };
         for(int i = 0; i < months.length; i++){
            System.out.println("There are " + daysInMonths[i] + " days in " + months[i]);
        }




}

}
