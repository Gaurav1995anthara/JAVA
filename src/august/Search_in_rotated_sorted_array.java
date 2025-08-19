package august;

public class Search_in_rotated_sorted_array {

	public static int search(int a[], int target) {
		
		int low = 0;
		int high = a.length-1;
		int mid = 0;
		
		while(low<=high) {
			mid = (low+high)/2;
			
			if(target == a[mid]) {
				return mid;
			}
			// left sorted portion
			else if(a[low] <= a[mid]) {
				if(target >= a[low] && target < a[mid]) {
					high = mid -1;
				}else {
					low = mid + 1;
				}
			}
			// right sorted position
			else {
				if(target > a[mid] && target <= a[high]) {
					low = mid + 1;
				}else {
					high = mid -1;
				}
			}
		}
		
		return -1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int ar[] = {4,5,6,7,8,1,2};
		int ans = search(ar,2);
		System.out.println(ans);
	}

}
