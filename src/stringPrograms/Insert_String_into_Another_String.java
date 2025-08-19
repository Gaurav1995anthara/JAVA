package stringPrograms;

public class Insert_String_into_Another_String {
	
	public static String insert(String org, String ins, int index) {
	
		//Method 1
		/*
		String fin = new String();
		
		fin = org.substring(0,index+1)+ins+" "+org.substring(index+1);
		
		return fin;
		*/
		
		//Method 2
		
		StringBuffer ss = new StringBuffer(org);
		ss.insert(index+1, ins +" ");
		return ss.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String org = "gaurav is running";
		String ins = "varma";
		int index = 6;
		
		Insert_String_into_Another_String s = new Insert_String_into_Another_String();
		
		System.out.println(s.insert(org, ins, index));

	}

}
