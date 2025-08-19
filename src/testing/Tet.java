package testing;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "FileLibrary.txt";
		 Matcher m = Pattern.compile("<#(.*?)#>").matcher(input);
		 System.out.println(m);
		 while (m.find()) {
	            String property = m.group().substring(2, m.group().length() - 2);
	            System.out.println("pppp" +property );
	            if (property.contains("propertiesFile->")) {
	               System.out.println("1");
	            } else if (property.startsWith("scenarioStore->")) {
	            	 System.out.println("2");
	            } else if (property.startsWith("systemProperty->")) {
	            	 System.out.println("3");
	                String systemProperty = System.getProperty(property.split("->")[1]);
	                input = input.replace(m.group(), systemProperty);
	            } else if (property.startsWith("propertiesFileWithEncodedValue->")) {
	            	 System.out.println("4");
	             
	            } else if (property.startsWith("encodeValue->")) {
	               
	            	 System.out.println("5");
	            } else if (property.startsWith("scenarioStoreWithEncodedValue->")) {
	            	 System.out.println("6");
	                
	            } else if (property.startsWith("savedKeyValue->")) {
	            	 System.out.println("7");
	            } else if (property.startsWith("savedJsonObject->")) {
	            	 System.out.println("8");
	            } else if(property.startsWith("contains->")) {
	            	 System.out.println("9");
	                String[] propertyValue = property.split("->");
	                input = input.replace(m.group(), propertyValue[1]);
	            }
	            else {
	            	 System.out.println("nothing");
	            }
	        }
	}
}
