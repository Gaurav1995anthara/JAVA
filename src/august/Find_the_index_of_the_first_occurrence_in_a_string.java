package august;

public class Find_the_index_of_the_first_occurrence_in_a_string {

	public static int checkindex(String haystack,  String needle) {
		
		  if (haystack.contains(needle)) {
	            return haystack.indexOf(needle);
	        } else {
	            return -1;
	        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//input : haystack = "sadbutsad", needle = "sad"
        // here check first occurance "sad" is present in "sadbutsad" //it's starts at 0 index
		
		//input : haystack = "leetcode", needle = "leeto"
		// here check first occurance "leeto" is present in "leetcode" // not present so return -1
		
		//input : haystack = "sadbutsad", needle = "sad"
        // here check first occurance "sad" is present in "sabutsad" //it's starts at 5 index
		
		int ans = checkindex("sadbutsad","but");
		System.out.println(ans);
		
	}

}
