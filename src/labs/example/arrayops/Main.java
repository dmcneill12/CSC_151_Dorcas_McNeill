package labs.example.arrayops;
//@Author: Dorcas McNeill
//@Date: 7/1/2026
//@Purpose: Main class for arrays2 lab

public class Main {
    public static void main(String[] args){

        ArrayOperationsTwo arrayOperationsTwo = new ArrayOperationsTwo();

        //Creating First and Second Arrays To Compare Length and Values
        int[] firstArray = {10, 20, 30, 40, 50};
        int[] secondArray = {10, 20, 30, 40, 50};

        arrayOperationsTwo.arrayLength(firstArray, secondArray);
        arrayOperationsTwo.arrayValuesComparison(firstArray, secondArray);
        
        //Creating Three Arrays To Find Highest Sum
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
        int[] arr2 = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50};
        int[] arr3 = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100,105, 110, 115, 120, 125};
        ArrayOperationsTwo.sumOfArrays(arr1,arr2,arr3);

        //Finding Highest Value of myArray
        int[] myArray = { 45, 12, 78, 3, 25, 90, 11, 67, 34, 1, 49, 22, 88, 16, 59, 7, 39, 95, 28, 63, 5, 71, 84, 18, 21, 27, 41, 56, 73, 9, 27, 66, 81, 20, 37, 92, 24, 53, 76, 6, 33, 8, 10, 69, 44, 2, 97, 30, 61, 50};
        ArrayOperationsTwo.maxValue(myArray);

        //Mod 10 Check
        String cardNumTestValid = "4012888888881881";
        String cardNumTestInvalid = "1234567890123456";
        ArrayOperationsTwo.modTenCheck(cardNumTestValid);
        ArrayOperationsTwo.modTenCheck(cardNumTestInvalid);

        //Base 10 to Binary
        int baseTenNum = 57;
        ArrayOperationsTwo.baseTenToBinary(baseTenNum);

    }

}


