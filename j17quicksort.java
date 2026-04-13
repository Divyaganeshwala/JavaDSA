package apnacollege;

public class j17quicksort {


	public static void printArr(int arr[], int n){
		
		for(int i=0; i< n; i++) {
			
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	public static int partition(int arr[], int low, int high) {
		
		int pivot= arr[high];
		
		int i= low-1;
		
		for(int j=low; j<high; j++) {
			
			if( arr[j]< pivot) {
				
				i++;
				
				//SWAP
			    int temp= arr[i];
			    arr[i]= arr[j];
			    arr[j]= temp;
			    
			}
		}
		
		//SWAP WITH PIVOT ELEMENT
		i++;
		
		int temp= arr[i];
		arr[i]= arr[high];//don't write pivot in place of arr[high] here
		arr[high]= temp;
		
		return i;
	}
	
	public static void quickSort(int arr[], int low, int high) {
		
		if(low< high) {
			
			//find final index of the pivot
		    int pivotIndex= partition(arr, low, high);
			
			//to be in the first half => 
			//to be smaller than the pivot element
			quickSort(arr, low, pivotIndex-1);
			
			//to be in the second half => 
			//to be greater than the pivot element
			quickSort(arr, pivotIndex+1, high);
			
		}
		
	}
	
	public static void main(String args[]) {
		
		int arr[]= {2,1,8,7,6};
		
		int n= arr.length;
		
		printArr(arr, n);
		
		quickSort(arr, 0, n-1);
		
		printArr(arr, n);
			
	}
}
