public class Main {
    //for maximun number of the array
	public static int MaxNum( int arr[]) {
	int max = arr[0];
		for(int i = 1; i <arr.length; i++) {
			if (arr[i] >  max){
			    max = arr[i];
			}
		}
		 return max;
	}
	//for minimum number of the array
	public static int MinNum(int arr2[]) {
	    int min = arr2[0];
	    for(int i = 1; i< arr2.length; i++) {
	        if (arr2[i]< min){
	        min = arr2[i];
	        }
	    }
	   return min;
	}
	
 public static void main (String arg[]) {
            int[] arr = {10,20,100,20,-500,1210,203,123};
            int[] arr2 = {10,20,100,20,-500,1210,203,123};
                System.out.println("The maximun Number of given number is : " + MaxNum(arr));
                System.out.println("The Minimum Number of given number is : " + MinNum(arr2));

 }
  
}
 
