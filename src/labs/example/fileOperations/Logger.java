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

    //Full path of http file
    public static final String HTTP_ACCESS_LOG_FILE = FILE_PATH + "logs\\http_access.log";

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

    //Reopening file
    BufferedReader br4 = openErrorLog();

    //Finding errors & its IP
    getDiskSpaceErrorsWithIPAddress(br4);

    //Close file are processing 
    br4.close();

    //Open http file using overloaded method
    BufferedReader br5 = openErrorLog("http_access_log");

    //Finding Offsets
    getGMTOffset(br5);

    //Close after processing
    br5.close();

    //Reopening http file
    BufferedReader br6 = openErrorLog("http_access_log");

    //Finding status codes
    getHTTPCodes(br6);

    //Close after processing
    br6.close();

    //Reopening http file
    BufferedReader br7 = openErrorLog("http_access_log");

    //Response sizes > 3900 bytes
    getResponseSizes(br7);

    //Close after processing
    br7.close();

    //Reopen http file
    BufferedReader br8 = openErrorLog("http_access_log");
    
    //Find http methods & endpoints
    groupHTTPMethodsAndEndPoints(br8);

    //Close after processing
    br8.close();
  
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

//This overloaded method opens file based on the argument passed in it  
public static BufferedReader openErrorLog(String fileName){

    try{
        if(fileName.equals("http_access_log")){
            //Open http log
            BufferedReader br = new BufferedReader(new FileReader(HTTP_ACCESS_LOG_FILE));

            //Return to main()
            return br;
        }
        else{
            System.out.println("Error. Invalid file name.");
        }

    }
    catch(IOException e){
        System.out.println("Error opening file.");

    }
    return null;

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

//This method finds each occurrence of disk space errors & its line number & IP address
private static void getDiskSpaceErrorsWithIPAddress(BufferedReader file){

int lineNum = 0; //Keeping track of current line in the file
try{
    //Read first line of file
    String line =file.readLine();

    //Loop to read file until end
    while(line != null){
       
        //Increment line counter
       lineNum++;

       //Check if line contains specified error
       if(line.contains("Disk space")){
        //Splitting line to isolate the IP on left side of "-"
        String[] ipVal = line.split(" - ");

        if(ipVal.length > 0){
            //Seperating each section
            String[] ipChar = ipVal[0].split(" ");

            //IP is last value
            String ip = ipChar[ipChar.length - 1];

            System.out.println("Disk space error on line " + lineNum + " for IP Address " + ip);
        }
       }
       //Reading next line
       line = file.readLine();
    }
}
catch(IOException e){
    System.out.println("Error reading api file.");
}
}

//
private static void getGMTOffset(BufferedReader file){

    //Storing each GMT  offset
    ArrayList<String> gmt = new ArrayList<>();

    //Storing GMT Offset count
    ArrayList<Integer> counts = new ArrayList<>();

try{

    //Read first line
    String line = file.readLine();

    //Reading till end of file
    while(line != null){
        //Splitting line
        String[] sections = line.split(" ");

        //Removing last character of string
        String gmtOffset = sections[4].replace("]", "");
        
        //check to see if offset is stored
        if(gmt.contains(gmtOffset)){

            int index = gmt.indexOf(gmtOffset);

            //Increase counter
            counts.set(index, counts.get(index) +1 );
        }
        else{
            //Storing New offset
            gmt.add(gmtOffset);

            //Add the first occurrence
            counts.add(1);
        }
        //Reading next line
        line = file.readLine();
    }

    //Displaying results
    System.out.println("GMT Offsets: ");

    for(int i = 0; i < gmt.size(); i++){
        System.out.println("GMT Offset: " +gmt.get(i) + " occurred " + counts.get(i) + " times.");
    }


}
catch(IOException e){
    System.out.println("Error reading HTTP file.");
}
}

//This method counts response codes occurences 
private static void getHTTPCodes(BufferedReader file){
  
//Tracking status code
int count2 = 0;
int count3 = 0;
int count4 = 0;
int count5 = 0;

try{

    //Read first line
    String line = file.readLine();

    //Read file until end
    while(line != null){

        //Split into sections to get response codes
        String[] sections = line.split(" ");

        //Looping through each section
        for(String val : sections){
            
            //Check if sections have 3 nums for http status code
            if(val.length() == 3){

                //Convert to int
                int status = Integer.parseInt(sections[8]); //Stat code located after http request
                 if(status >= 200 && status < 300) {
                    count2++;}

                else if(status >= 300 && status < 400) {
                    count3++;}
                else if(status >= 400 && status < 500) {
                        count4++;}
                else if(status >= 500 && status < 600) {
                    count5++;}
            }
        }
        //reading next line
        line = file.readLine();
    }
    //Displaying results
    System.out.println("5xx Errors: " + count5);
    System.out.println("4xx Errors: " + count4);
    System.out.println("3xx Errors: " + count3);
    System.out.println("2xx Errors: " + count2);

}
catch(IOException e){
System.out.println("Error reading file.");
}
}

//This methods counts responses with size greater than 3900 bytes
public static void getResponseSizes(BufferedReader file){
    
    //Count num of of responses with 3900 bytes size
    int numResponse = 0;

    try{

        //Read first line 
        String line = file.readLine();

        //Read until end
        while(line != null){
            //Splitting into sections
            String[] sections = line.split(" ");

            int responseSize = Integer.parseInt(sections [9]);

            if(responseSize > 3900){
                numResponse++;
            }
              //Reading next line
              line = file.readLine();
            } 
            
            //Display result
           System.out.println("Response sizes that are greater than 3900 bytes: " + numResponse);
    
    }
    catch(IOException e){ System.out.println("Error reading file."); 
        } 
    
}


private static void groupHTTPMethodsAndEndPoints(BufferedReader file){

    //Storing endpoints & methods
    ArrayList<String> endPointMethods = new ArrayList<>();

    //Storing count
    ArrayList<Integer> count = new ArrayList<>();

    try{

        //Reading first line
        String line = file.readLine();

        //Read until end
        while(line != null){

            //Splitting into sections
            String[] sections = line.split(" ");

            //remove quotes for http method
            String methods = sections[5].replace("\"", "");

            //endpoint
            String ep = sections[6];

            String methodEP = methods + " " +ep;

            //see if ep and methods exists already
            if(endPointMethods.contains(methodEP)){
                //finding index 
                int index = endPointMethods.indexOf(methodEP);

                //increasing count
                count.set(index, count.get(index) + 1);
            }
            else{
                endPointMethods.add(methodEP);

                count.add(1);

            }

            line = file.readLine();
        }

        //Displaying results
        System.out.println("HTTP Methods  and Their Endpoints");

        for(int i = 0; i < endPointMethods.size(); i++){
            System.out.println(endPointMethods.get(i) + " occurred " + count.get(i) + " times.");
        }

    } catch(IOException E){

    }


}

}

