package august;
import java.util.LinkedHashMap;
import java.util.Map;


public class First_Unique_Character_in_String {

	public static Character uniqueCharacter(String s) {
		
		 char b[] = s.toCharArray();
		 LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();
		 
		 for(Character i : b) {
			 if(!hm.containsKey(i)) {
				 hm.put(i, 0);
			 }else {
				 hm.put(i, hm.get(i)+1);
			 }
		 }
		 
		for(Map.Entry<Character, Integer> entry : hm.entrySet()) {
			
			if(entry.getValue() == 0 ) {
				
				return entry.getKey();
			}
		}
		return null;
	       
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "lolooaveleetcode";
		// output : 2
		
		 Character ans = uniqueCharacter(a);
		 System.out.println(ans);
		
		
	}

}
