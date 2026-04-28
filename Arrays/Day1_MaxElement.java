public class MaxElement{
	public static void main(String [] args){
		int arr[] = new int[]{1,32,34,43,2,43,4,34,134,3,41};
		
		int maxRes = arr[0] ;
		for(int i=1;i<arr.length ;i++){
			if(maxRes<=arr[i]){
				maxRes = arr[i];	
			}
		}	

	System.out.println("Maximum Element is : " + maxRes );
	}
}