package stringPrograms;

import java.util.HashSet;

public class Remove_Duplicates_From_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "gaurarav";
		char c[] = a.toCharArray();
		
		HashSet<Character> hs = new HashSet<Character>();
		
		for(Character cc : c)
		{
			if(!hs.contains(cc)) {
				hs.add(cc);
			}
		}
		
		System.out.println(hs);

	}

}
