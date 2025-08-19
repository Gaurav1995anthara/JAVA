package arrays;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Wri {

	  public static String readFileContent(String filePath) {
	        StringBuilder content = new StringBuilder();
	        try (BufferedReader reader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                content.append(line).append(System.lineSeparator());
	                
	            }
	        } catch (IOException e) {
	            System.err.println("Error reading file: " + e.getMessage());
	        }
	        return content.toString();
	    }

	    public static String modifyContent(String existingContent, String newContent) {
	        // Example modification: Append new content if it doesn't already exist
	        if (!existingContent.contains(newContent.trim())) {
	            return existingContent + newContent;
	        }
	        return existingContent;
	    }

	    public static void writeFileContent(String filePath, String content) {
	        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, StandardCharsets.UTF_8))) {
	            writer.write(content);
	            System.out.println("File updated successfully.");
	        } catch (IOException e) {
	            System.err.println("Error writing to file: " + e.getMessage());
	        }
	    }
			    
	public static void main(String[] args) {
		// TODO Auto-generated method stub


		String filePath = "C:\\ThirdPartyBin\\kps"; // Replace with your file path
		String val1 = "value1";
		String val2 = "value2";
		String val3 = "value3";
        String key1 = "key1=";
        String key2 = "key2=";
        String key3 = "key3=";

        
        // Define new content to add or update
        String oldContent1 = "";
        String oldContent2 = "";
        String oldContent3 = "";
        String newContent1 = key1 + val1;
        String newContent2 = key2 + val2;
        String newContent3 = key3 + val3;
        
        // Read the existing content from the file
        String fileContent = readFileContent(filePath);

        // Define new content to add or update
        String newContent = "New content to be added\n";

        // Modify the content as needed
        String updatedContent = modifyContent(fileContent, newContent);

        // Write the updated content back to the file if needed
        if (!fileContent.equals(updatedContent)) {
            writeFileContent(filePath, updatedContent);
        } else {
            System.out.println("No changes detected. File not updated.");
        }
     
	}

}
