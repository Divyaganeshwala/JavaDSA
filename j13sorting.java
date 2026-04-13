package apnacollege;
import java.util.*;
public class j13sorting{
	public static void main0(String args[]) {
		int arr[]= {7,8,3,1,2};
		int endIndex=arr.length-1;
		//bubble sort
		for(int i=0;i<endIndex;i++) {
			for(int j=0;j<endIndex-i;j++) {
				if(arr[j+1]<arr[j]) {
					//swap
					int temp= arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		for(int i=0;i<=endIndex;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void main1(String args[]) {
		int arr[]= {7,8,3,1,2};
		int endIndex=arr.length-1;
		//selection sort
		for(int i=0;i<endIndex;i++) {
			int smallest=i;
			for(int j=i+1;j<=endIndex;j++) {
				if(arr[smallest]>arr[j]) {
					smallest=j;
				}
			}
			//swap
			int temp=arr[i];
			arr[i]=arr[smallest];
			arr[smallest]=temp;
		}
		for(int i=0;i<=endIndex;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void main2(String args[]) {
		int arr[]= {7,8,3,1,2};
		int endIndex=arr.length-1;
		//insertion sort
		for(int i=1;i<=endIndex;i++) {
			int current=arr[i];
			int j=i-1;
			while(j>=0 && current<arr[j]) {
				//push
				arr[j+1]=arr[j];
				j--;
			}
			//replace
			arr[j+1]=current;
		}
		for(int i=0;i<=endIndex;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}
