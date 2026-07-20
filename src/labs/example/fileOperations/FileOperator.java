//@Author: Dorcas McNeill
//@Date: 7/7/2026
//@Purpose: This class allowes us to operate on files in the files directory
package labs.example.fileOperations;


import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;



public class FileOperator {
    
//Defining static variables to hold file names
private static final String FILE_PATH = "C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\";
//Fully qualified path to file: C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\files\\users.csv"
private static final String FILE_NAME = FILE_PATH + "files\\users.csv";
//Fully qualified path to log file: C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\logs\\csv_error.log"
private static final String ERROR_LOG_FILE = FILE_PATH + "logs\\csv_error.log";


public static void main(String[] args){

    openCSVFile();

    }

    
    
//this method opens specified CSV file    
public static void openCSVFile(){


    File file = new File(FILE_NAME); //file object directs program to the specified file
    try{
        
        BufferedReader br = new BufferedReader(new FileReader(file)); //reads file line by line
        //In CSV files, one line is considered one data record
        
        br.readLine(); //skipping first line 
        //First line is column headers and not student information. Loop will only process student info

        //Reading first record
        String line = br.readLine(); 

        //Loop through each record until no lines are left
        while(line != null){
            //Splitting records into seperate values 
            String[] studentInfo = line.split(",");

            //Converting grades into integers because CSV files are stored as strings
            int math = Integer.parseInt(studentInfo[1]);
            int science = Integer.parseInt(studentInfo[2]);
            int eng = Integer.parseInt(studentInfo[3]);

            //Calculating Average

            double ave = (math +science +eng) / 3.0; // 3.0 provides a result of a double 

            System.out.println(studentInfo[0] + "'s average is: " + ave);

            //Read next line in file
            line = br.readLine();}

            //Close BufferedReader when done with file
            br.close();

            
            File errorLog = new File(ERROR_LOG_FILE);
            
            //Create error file if it doesn't exist
            //Prevents overwriting an existing log

            if(!errorLog.exists()){

                errorLog.createNewFile();
                System.out.println("Error log file created");
            }}

        
        
        catch(IOException e){
            System.out.println("Error reading this file."); 
        }



    }




}
 