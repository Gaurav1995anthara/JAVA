package stringPrograms;

public class Remove_Character_from_First_String_whic_is_present_in_second_String_without_map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String a = "abcdef"; // string 1
		    String b = "cefz"; // string 2
		   
		    String ans = "";
		    char c[] = a.toCharArray();
		    char d[] = b.toCharArray();
		    
		    for(int i=0;i<c.length;i++) {
		    	 boolean flag = true;
		    	for(int j=0;j<d.length;j++) {
		    		
		    		if(c[i] == d[j]) {
		    			
		    			flag = false;
		    			break;
		    		}else {
		    			
		    			flag = true;
		    		}
		    	}
		    	
		    	if(flag == true) {
		    		ans = ans + c[i];
		    	}
		    	
		    		
		    }
		    
		    System.out.println(ans);
		    
		   
		    
	}

}
