//@Author: Dorcas McNeill
//@Date: 7/15/2026
//@Purpose: This class allows us read from a log file and gain insights into the information

package labs.example.fileOperations;

import java.io.*;
import java.util.*;

public class Logger {

    //File path to  directory with api file
    public static final String FILE_PATH = "C:\\Users\\mcnei\\OneDrive\\Email attachments\\Documents\\Java\\CSC_151_Dorcas_McNeill\\src\\labs\\example\\fileOperations\\";

    //Full path to api file
    public static final String ERROR_LOG_FILE = FILE_PATH + "logs\\api_error.log";


//Entry point to Java class
public static void main(String[] args){

    try{
    //Opening error log & storing BufferedReader object
    BufferedReader br2 = openErrorLog();

    //Passing file into method that will count log types
    getCountOfErrorTypes(br2);

    //Closing api file after done processing
    br2.close();

    //Reopening file after it was closed
    BufferedReader br3 = openErrorLog();

    //Count of memory exceeded erros & endpoints
    getMemoryLimitExceededCount(br3);

    br3.close(); //Closing file again after processing 
  }
  catch(IOException e){
    System.out.println("Error closing api log.");
  }

}

//This method opens api file and returning BufferedReader object
public static BufferedReader openErrorLog(){
    
    try{
        //Opening api file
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

//This method counts all error types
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
        System.out.println("Count Of Error Types: ");
        System.out.println("Error count: " + countError);
        System.out.println("Warn count: " + countWarn);
        System.out.println("Info count: " + countInfo);
        System.out.println("Debug count: " + countDebug);
    } 
    catch(IOException e){
    System.out.println("Error reading api log.");
}

}

//This method counts memory limit exceeded errors and displays their endpoints
private static void getMemoryLimitExceededCount(BufferedReader file){

    //Storing endpoints where the errors occur
    ArrayList<String> memoryEP = new ArrayList<>();  

    //Count how many times memory limit was exceeded
    int memLimitCount = 0;

    try{
        //Reading first line
        String line = file.readLine();

        //Read file until end
        while(line != null){

            //Checking if lines contains limit exceeded message
            if(line.contains("Memory limit exceeded")){

                //Increase memory limit count
                memLimitCount++;

                //api file stores endpoints as :  | Endpoint: /api/v1/....
                //Split to isolate endpoint value
                String[] epResult = line.split("Endpoint: ");

                //Ensuring endpoint exists before storage
                if(epResult.length >1){
                    //removing extra spaces
                    String ep = epResult[1].trim();
                    //Storing in ArrayList
                    memoryEP.add(ep);
                }
            }
            //Read next line 
            line = file.readLine();
             }

            //Display num of errors found
             System.out.println("Memory limit exceeded count: " + memLimitCount);

             //Display every occurrence
             System.out.println("Endpoints: ");

             //Enhanced for statement iterates through each endpoint stored in memoryEP
             for (String endpoint: memoryEP){
                System.out.println("->" + endpoint);
        }
    }
    catch(IOException e){
        System.out.println("Error reading api log");
    }    
}
}
