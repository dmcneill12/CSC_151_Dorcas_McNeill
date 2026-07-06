package labs.example.arrayops;
//@Author: Dorcas McNeill
//@Date: 7/1/2026
//@Purpose: supporting class for arrays2 lab

public class ArrayOperationsTwo {
    
    //Checking The Length of Array
    public static void arrayLength(int[] firstArray, int[] secondArray) {
    if (firstArray.length == secondArray.length) {
        System.out.println("Yes these arrays are the same length.");
    } else {
        System.out.println("No these arrays are not the same length.");
    }
}

    //Manually Checking Values of Array
    public static void arrayValuesComparison(int[]firstArray, int[] secondArray){
        if(firstArray.length != secondArray.length){
        System.out.println("No these arrays do not contain the same values."); //If different lengths, values will not be the same
        return;
    }
        for(int i = 0; i < firstArray.length; i++){
        if(firstArray[i] != secondArray[i]){
            System.out.println("No these arrays do not contain the same values.");
            return;
        }
    }
    System.out.println("Yes these arrays contain the same values.");
}

    //Finding Sum of Arrays and The Highest Value
    public static void sumOfArrays(int[]arr1, int[]arr2, int[]arr3){
        int sum1 = 0;
        int sum2 = 0;
        int sum3 = 0;

        //arr1 sum
           for (int i = 0; i < arr1.length; i++) {
            sum1 = sum1 + arr1[i];
        }

        //arr2 sum
         for (int i = 0; i < arr2.length; i++) {
            sum2 = sum2 + arr2[i];
        }

        //arr3 sum
        for (int i = 0; i < arr3.length; i++) {
            sum3 = sum3 + arr3[i];
        }

        System.out.println("Sum of arr1: " + sum1);
        System.out.println("Sum of arr2: " + sum2);
        System.out.println("Sum of arr3: " + sum3);

          //Finding Max sum of the arrays
        if(sum1 > sum2 && sum1 > sum3){
            System.out.println("arr1 has the highest value: " + sum1);
        } else if(sum2 > sum1 && sum2 > sum3){
            System.out.println("arr2 has the highest value: " + sum2);
        } else {
            System.out.println("arr3 has the highest value: " + sum3);
        }

    }

    //Finding the Highest Value of myArray
    public static void maxValue(int[] myArray){
        int max = myArray[0];
        for(int i = 1; i < myArray.length; i++){
            if(myArray[i] > max){
                max = myArray[i];
            }
        }
        System.out.println("The highest value in myArray is: " + max);
    }

    //Mod 10 Check for Credit Card Number
    public static void modTenCheck(String cardNum){
        //Converting String to int array to process individual numbers
        int[] cardNumber = new int[cardNum.length()];
        for(int i = 0; i < cardNum.length(); i++){
            cardNumber[i] = cardNum.charAt(i) - '0'; //Converting char to int
        }

        //Store sum of processed numbers
        int sum = 0;
        //Determines when to double  a number
        boolean doubleNum = false;//starts from false because we begin from the right

        //Looping From Right to Left
        for(int i = cardNumber.length - 1; i >= 0; i--){
            int num = cardNumber[i];
            if(doubleNum){
                num *= 2;
                if(num > 9){
                    num -= 9;//subtract 9 if greater than 9 to keep a single digit
                }
            }
            sum += num;//add to running total the processed number
            doubleNum = !doubleNum; 
        }

        if(sum % 10 == 0){//if sum is divisible by 10, the card is valid
            System.out.println("Credit card number " + cardNum + " is valid.");
        } else {
            System.out.println("Credit card number " + cardNum + " is not valid.");
        } 

    }
    public static void baseTenToBinary(int baseTenNum){
        int originalBaseTenNum = baseTenNum; // Storing the original number for printing later
        String binary = "";

        while(baseTenNum > 0){
            int remainder = baseTenNum % 2;
            binary = remainder + binary;
            baseTenNum /= 2;

         
        }
        System.out.println("The binary representation of " + originalBaseTenNum+ " is: " + binary);
    }



}
