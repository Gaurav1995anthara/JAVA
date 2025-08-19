package arrays;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class AAAa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String filePath = "C:\\ThirdPartyBin\\kps";
		 
		 /*
	        String val1 = "value1";
	        String val2 = "value2";
	        String val3 = "value33334455";
	        String test1 = "key1=" + val1;
	        String test2 = "key2=" + val2;
	        String test3 = "key3=" + val3;
*/
		 String val1 = "15.218.116.80";
	        String val2 = "25";
	        String val3 = "administrator@exch2016.net";
	        String test1 = "SMTPServer=" + val1;
	        String test2 = "SMTPServerPort=" + val2;
	        String test3 = "SMTPSenderAddress=" + val3;
	        
	        Set<String> existingContent = new HashSet<>();

	        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
	            String line;
	            while ((line = reader.readLine()) != null)
	           {
	                existingContent.add(line);
	            }
	        } catch (IOException e) {
	            System.err.println("Error reading file: " + e.getMessage());
	            return;
	        }

	        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
	            if (!existingContent.contains(test1)) {
	            	if(test1.contains("key1")) {
	            		 writer.newLine();
	                writer.write(test1);
	            	}else {
	            	  writer.newLine();
		                writer.write(test1);
	            	}
	            }
	            if (!existingContent.contains(test2)) {
	            	if(test2.contains("key2")) {
	            		 writer.newLine();
	                writer.write(test2);
	            	}else {
	            	  writer.newLine();
		                writer.write(test2);
	            	}
	            }
	            if (!existingContent.contains(test3)) {
	            	if(test3.contains("key3")) {
	            		 writer.newLine();
	                writer.write(test3);
	            	}else {
	            	  writer.newLine();
		                writer.write(test3);
	            	}
	            }
	            System.out.println("Content appended successfully.");
	        } catch (IOException e) {
	            System.err.println("Error writing to file: " + e.getMessage());
	        }
	}

}
