package apnacollege;

public class j16mergesort {
	
	public static void printArr(int arr[]) {
		
		System.out.print("SORTED ARRAY: ");
		for(int i=0; i<arr.length; i++) {
			
			System.out.print(arr[i]+" ");
		}
	}
	
	public static void conquer(int arr[], int si, int mid, int ei){
		
		int merged[]= new int[ei-si+1];
		
		int idx1= si;
		int idx2= mid+1;
		int idxMerged= 0;
		
		while(idx1<=mid && idx2<=ei) {
			
			if(arr[idx1]<=arr[idx2]) {
				
				merged[idxMerged++]= arr[idx1++];
				
				//Instead of writing 
				//idxMerged++; idx1++; here;
				//we wrote ++ above
			}
			else {
				
				merged[idxMerged++]=arr[idx2++];
			}
			
		}
		
		//IF STILL THERE ARE ELEMENTS LEFT IN THE FIRST HALF OF ARR,
		//ADD THEM TO merged[]
		while(idx1<=mid) {
			
			merged[idxMerged++]= arr[idx1++];
		}
		
		//IF STILL THERE ARE ELEMENTS LEFT IN THE SECOND HALF OF THE ARR,
		//ADD THEM TO merged[]
		while(idx2<=ei) {
			
			merged[idxMerged++]= arr[idx2++];
		}
		
		//REPLACE ORIGINAL ARRAY W/ THE MERGED ARRAY
		for(int i=0, j=si; i< merged.length; i++, j++){
			
			arr[j]=merged[i];
			
			System.out.print(merged[i]);
			System.out.print("#"+" ");
		}
		System.out.println();
		
		//PRINT SORTED ARRAY
        for(int i=0; i< arr.length; i++){
			
			System.out.print(arr[i] +" ");
			
        }
        System.out.println();
        System.out.println("backtrack from conquer");
	}
	
	public static void divide(int arr[], int si, int ei) {
		
		//BASE CASE
		if(si>=ei) {
			
			return;
		}
		
		int mid= si+(ei-si)/2;
		
		//TO BE IN THE FIRST HALF
		divide(arr, si, mid);
		
		//TO BE IN THE SECOND HALF
		divide(arr, mid+1, ei);
		
		//CONQUER
		conquer(arr, si, mid, ei);
	}
	
	public static void main(String args[]) {
		
		int arr[]= {6, 3, 9, 5, 2, 8};
		
		int n= arr.length;
		
		divide(arr, 0, n-1);
		
		printArr(arr);
	}
}
