package arrays;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class WriteInto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String input = "key3=value333344";
	        
	        // Extract the value
	        String value = extractValue(input);
	        
	        // Print the extracted value
	        System.out.println("Extracted Value: " + value);
	    }

	    public static String extractValue(String input) {
	        // Split the string by the equals sign
	        String[] parts = input.split("=", 2); // Limit split to 2 parts
	        
	        // Return the second part, which is the value
	        if (parts.length == 2) {
	            return parts[1];
	        } else {
	            // Handle the case where there is no equals sign
	            throw new IllegalArgumentException("Invalid input format");
	        }
	}

}
