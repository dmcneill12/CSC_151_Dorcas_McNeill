//@Author: Dorcas McNeill
//@Date: 7/22/26
//@Purpose: Create chatbot using Gemini 2.0 flash API
package labs.example.restAPI;

import java.net.URI;
import java.net.URISyntaxException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Chatbot {
 
//Storing API key to authenticate requests
public static final String apiKey = "AQ.Ab8RN6Jyfv6ZUMOw2uf4-MDa2FViB1We_HFRXpjdjKis7Otmtg";
    
//Entry point to program
public static void main(String[] args){

//Chatbot title
System.out.println("Simple Chatbot using Gemini 3.6 Flash API");
System.out.println("-----------------------------------------");
System.out.println("Type 'exit' to end conversation.");
System.out.println("-----------------------------------------");

//Allows user to enter messages to be sent to Gemini as a prompt
Scanner inputScanner = new Scanner(System.in);

//Keeps chatbot running until user exits
while(true){

//Prompting for input 
System.out.print("\nYou: ");

//Store user input
String userInput = inputScanner.nextLine();

//Allow user to end conversation
if(userInput.equalsIgnoreCase("exit")){
    System.out.println("Goodbye!");
    break;
}

//Send message to Gemini
String responseString = messageToGemini(userInput);

//Display Response
System.out.println("Gemini: " + responseString);

}

//Close scanner when conversation ends
inputScanner.close();






}

//This method sends users input to gemini through REST API request
public static String messageToGemini(String message){

//Store Gemini endpoint url with api key
//Stores the Gemini API endpoint URL with our API key
String stringURL = "https://generativelanguage.googleapis.com/v1beta/interactions";

try{

//Create URI object from api url
URL url = new URL(stringURL);

HttpURLConnection connect = (HttpURLConnection) url.openConnection();

//method POST to send user data
connect.setRequestMethod("POST");

//Allow to send info through connection
connect.setDoOutput(true);

//data being sent is JSON format
connect.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
connect.setRequestProperty("x-goog-api-key", apiKey);

//Creating json request body format with users message
String json =  "{"
                + "\"model\": \"gemini-3.6-flash\","
                + "\"input\": \"" + message + "\""
                + "}";

//converts json into bytes to be sent through connection
byte[] input = json.getBytes(StandardCharsets.UTF_8);

//Open output strean to send requesr to Gemini
OutputStream output = connect.getOutputStream();

//Writing data into connection
output.write(input);

//Close stream after sending the request
output.close();


//Read Gemini's response
BufferedReader br = new BufferedReader(new InputStreamReader(connect.getInputStream()));

//Store response
String responseString = "";

String line;
while ((line = br.readLine()) != null) {
    responseString += line;
    
}

//Closing reader
br.close();

//Finding start of Gemini's response text
int start = responseString.indexOf("\"text\":\"") + 8;

//Finding ending quote after Gemini's response
int end = responseString.indexOf("\"", start);

//Return Gemini's message
return responseString.substring(start, end);



}

catch(IOException e){
    System.out.println("Error connecting to Gemini's API.");
    
}

return null;
}






















}
