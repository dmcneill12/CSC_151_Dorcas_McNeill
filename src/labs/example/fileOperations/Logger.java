//@Author: Dorcas McNeill
//@Date: 7/15/2026
//@Purpose: This class allowes us read from a log file and gain insights into the information

package labs.example.fileOperations;

import java.io.*;
import java.util.*;

public class Logger {

public static final String FILE_PATH = "C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\";
public static final String ERROR_LOG_FILE = FILE_PATH + "logs\\api_error.log";



//Entry point to Java class
public static void main(String[] args){

    try{
    //Opening error log & storing BufferedReader object
    BufferedReader br2 = openErrorLog();

    //Passing file into method that counts log types
    getCountOfErrorTypes(br2);

    //Closing api file after done processing
    br2.close();

    //Reopening file after it was closed
    BufferedReader br3 = openErrorLog();

    //finding if limit exceeds and endpoints
    getMemoryLimitExceededCount(br3);

    br3.close(); //Closing file again after processing 
  }
  catch(IOException e){
    System.out.println("Error closing api log.");
  }

}


public static BufferedReader openErrorLog(){

    File file = new File(ERROR_LOG_FILE); //File object directs program to api fie

    //If file fails to open
    //Opening api file
    try{

        BufferedReader br = new BufferedReader(new FileReader(ERROR_LOG_FILE));
        //Returns as BufferedReader so other methods can access/read file
        return br;
    }
    catch(IOException e){
    System.out.println("Error. 'api_error.log' could not be opened.");
}
        return null; //return null if api file fails to open
        //Main method checks for null before using reader and prevents errors

    }


public static void getCountOfErrorTypes(BufferedReader file){
    
    int countError = 0;
    int countWarn = 0;
    int countInfo = 0;
    int countDebug = 0;

   try{
    //Reading first line of file
    String line = file.readLine();

      //Reading every line and checking which type of log entry 
      while(line != null){

      
      if(line.contains("[ERROR]")){
        countError++;

            }

            if(line.contains("[WARN]")){
                countWarn++;
            }

            if(line.contains("[INFO]")){
                countInfo++;
            }

            if(line.contains("[DEBUG]")){
                countDebug++;
            }
            line = file.readLine();
        }
        //Printing num of log types
        System.out.println("Error Type Counts:");
        System.out.println("Warn count: " + countWarn);
        System.out.println("Info count: " + countInfo);
        System.out.println("Debug count: " + countDebug);
    } 
    catch(IOException e){
    System.out.println("Error reading api log.");
}

}


private static void getMemoryLimitExceededCount(BufferedReader file){

    //Storing endpoints where the errors occur
    ArrayList<String> endPoints = new ArrayList<>();  

    //Counter for errors
    int errorCount = 0;
    try{

        //Reading first line
        String line = file.readLine();

        //Read file until end
        while(line != null){

            //Checking for memory limit error
            if(line.contains("Memory limit exceeded")){

                //Keeps track of error count
                errorCount++;

                //Splitting entry to isolate endpoint
                String[] errorInfo = line.split("\\\\| Endpoint: ");

                if(errorInfo.length > 1){
                    String endP = errorInfo[1].trim();
                    endPoints.add(endP);
                
                }   
            }
            //Read next line 
            line = file.readLine();

          
             }

            //Display num of errors found
             System.out.println("Memory limit exceeded count: " + errorCount);

             //Display every occurence 
             System.out.println("Endpoints: ");
             for (String currentEndpoint: endPoints){
                System.out.println("--" + currentEndpoint);

        }

    }
    catch(IOException e){
        System.out.println("Error reading api log");
    }




    
}





}
