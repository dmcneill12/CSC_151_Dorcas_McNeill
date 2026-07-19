<<<<<<< HEAD
//@Author: Dorcas McNeill
//@Date: 7/7/2026
//@Purpose: This class allowes us to operate on files in the files directory
package labs.example.fileOperations.files;


import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;



public class FileOperator {
    
//Defining static variables to hold file names
private static final String FILE_PATH = "C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\";
//Fully qualified path to file: C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\users.csv"
private static final String FILE_NAME = FILE_PATH + "users.csv";
//Fully qualified path to log file: C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\
private static final String ERROR_LOG_FILE = FILE_PATH + "logs\\csv_error.log";


public static void main(String[] args){

    File file = new File(FILE_NAME);
    try{
        
        BufferedReader br = new BufferedReader(new FileReader(file));
        
        br.readLine(); //reads columns then skips to student records
        String line = br.readLine();

        while(line != null){
            String[] studentInfo = line.split(",");

            //Converting grades into integers
            int math = Integer.parseInt(studentInfo[1]);
            int science = Integer.parseInt(studentInfo[2]);
            int eng = Integer.parseInt(studentInfo[3]);

            //Calculating Average

            double ave = (math +science +eng) / 3.0;

            System.out.println(studentInfo[0] + "'s average is: " + ave);

            //Reading next line
            line = br.readLine();}

            br.close();

            File errorLog = new File(ERROR_LOG_FILE);
            if(!errorLog.exists()){

                errorLog.createNewFile();
                System.out.println("Error log file created");
            }

        
        br.close();}
        catch(IOException e){
            System.out.println("Error reading this file.");
        }








    }






}
=======
//@Author: Dorcas McNeill
//@Date: 7/7/2026
//@Purpose: This class allowes us to operate on files in the files directory
package src.labs.example.fileOperations.files;


import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;



public class FileOperator {
    
//Defining static variables to hold file names
private static final String FILE_PATH = "C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\";
//Fully qualified path to file: C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\users.csv"
private static final String FILE_NAME = FILE_PATH + "users.csv";
//Fully qualified path to log file: C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\
private static final String ERROR_LOG_FILE = FILE_PATH + "logs\\csv_error.log";


public static void main(String[] args){

    File file = new File(FILE_NAME);
    try{
        
        BufferedReader br = new BufferedReader(new FileReader(file));
        
        br.readLine(); //reads columns then skips to student records
        String line = br.readLine();

        while(line != null){
            String[] studentInfo = line.split(",");

            //Converting grades into integers
            int math = Integer.parseInt(studentInfo[1]);
            int science = Integer.parseInt(studentInfo[2]);
            int eng = Integer.parseInt(studentInfo[3]);

            //Calculating Average

            double ave = (math +science +eng) / 3.0;

            System.out.println(studentInfo[0] + "'s average is: " + ave);

            //Reading next line
            line = br.readLine();}

            br.close();

            File errorLog = new File(ERROR_LOG_FILE);
            if(!errorLog.exists()){

                errorLog.createNewFile();
                System.out.println("Error log file created");
            }

        
        br.close();}
        catch(IOException e){
            System.out.println("Error reading this file.");
        }








    }






}
>>>>>>> ed8f5e4832423a00181f004239f8e4d122b36af0
