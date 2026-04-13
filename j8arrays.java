package apnacollege;
import java.util.*;
public class j8arrays {
	public static void main1(String args[]) {
	       System.out.println("How many names will you enter?");
	       Scanner sc= new Scanner(System.in);
	       int size= sc.nextInt(); 
	       String names[]=new String[size];
	       //TAKING NAME INPUTS
	       for(int i=0; i< size; i++) {
	    	   names[i]= sc.next();//TRY WITH sc.nextLine //try by giving name as well as 
	    	                         //surname for sc.next()
	       }
	       //PRINTING OUTPUT
	       for(int i=0; i< size; i++) {
	    	   System.out.println(names[i]);
	       }
	       
	}
	public static void main2(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("How many numbers will you enter?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		//input
		for(int i=0; i<size; i++) {
			nums[i]=sc.nextInt();
		}
		//compare
		int min= nums[0];
		int max= nums[1];
		for(int i=0; i<size; i++) {
			if(nums[i]<min) {
				min=nums[i];
				}
		}
		for(int i=0; i<size; i++){
			if(nums[i]>max) {
				max=nums[i];
			}
		}
		System.out.println("LARGEST ELEMENT:"+max);
		System.out.println("SMALLEST ELEMENT:"+min);
	}
	public static void main3(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("HOW MANY ENTERIES FOR THE ARRAY?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		//input elements
		for(int i=0; i< size; i++) {
			nums[i]=sc.nextInt();
		}
		int max= Integer.MAX_VALUE;
		int min= Integer.MIN_VALUE;
		for(int i=0; i<size; i++) {
			if(nums[i]>min) { //can't even do num[i]>max 
				//since, an int type variable can't store value greater than max_value in it 
				min= nums[i];//you could do min=nums[i]; => the value of largest entry
				//will be stored in variable min
			}
			if(nums[i]<max) {
		         max=nums[i];
			
		         }
			//aise toh gadbad ho jayegi
		
		}
		System.out.println("largest:"+max+"\n"+"smallest:"+min);
	}
	public static void main4(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("HOW MANY ELEMENTS?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		for(int i=0; i<size; i++) {
			nums[i]=sc.nextInt();
			
		}
		int min= Integer.MAX_VALUE;
		int max= Integer.MIN_VALUE;
		for(int i=0; i<size; i++) {
			if (nums[i]>max) {
				max=nums[i];
			}
			if(nums[i]<min) {
				min=nums[i];
			}
		}
		System.out.println("Largest Entry:"+max);
		System.out.println("Smallest Entry"+min);
	}
	public static void main5(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("HOW MANY ELEMENTS?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		//input elements
		for(int i=0; i<size; i++) {
			nums[i]=sc.nextInt();
		}
		for(int i =0; i<size; i++) {
			if(nums[i]>nums[i+1]) {
				System.out.println("UNSORTED ARRAY");
				break;
			}
		}//gives error array index out of bounds exception!!! yess!!!
		}
		public static void main6(String args[]) {
			Scanner sc= new Scanner(System.in);
			System.out.print("HOW MANY ELEMENTS?");
			int size= sc.nextInt();
			int nums[]= new int[size];
			//input elements
			for(int i=0; i<size; i++) {
				nums[i]=sc.nextInt();
			}
			for(int i =0; i<(size-1); i++) { 
				if(nums[i]>nums[i+1] ) {
					System.out.println("UNSORTED ARRAY");
					break;
				}//ab mujhe agar array sorted hai toh woh bhi print karna hai
			}
	}
	public static void main7(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("HOW MANY ELEMENTS?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		
		//input elements
		for(int i=0; i<size; i++) {
			nums[i]=sc.nextInt();
		}
		for(int i =0; i<(size-1); i++) { 
			if(nums[i]>nums[i+1]) {
				System.out.println("UNSORTED ARRAY");
				break;
			}
			else if( i== size-1) {//i-> size-1 value tak update hokar aata hi nahi
				System.out.println("SORTED ARRAY");
			}
		}
	}
	public static void main8(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("HOW MANY ELEMENTS?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		//input elements
		for(int i=0; i<size; i++) {
			nums[i]=sc.nextInt();
		}
		for(int i =0; i<(size); i++) { 
			if(nums[i]>nums[i+1] & i< size-1) {//array index out of bounds exception!!!
				System.out.println("UNSORTED ARRAY");
				break;
			}
			else if( i== size-1) {
				System.out.println("SORTED ARRAY");
			}
		}
	}
	public static void main9(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many numbers will you enter?");
		int size= sc.nextInt();
		int nums[]= new int[size];
		//taking array inputs
		for(int i= 0; i<size; i++) {
			nums[i]=sc.nextInt();
		}
		for(int i=1; i<size; i++) {
			if(nums[i]<nums[i-1]) {
				System.out.println("UNSORTED ARRAY");
				break;
			}
			else if(i==size-1) {
				System.out.println("SORTED ARRAY");
			}
		}
	}
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("HOW MANY NUMBERS WILL YOU ENTER?");
		int size= sc.nextInt();
		int nums[]= new int[size]; 
		//input elements of array
		for(int i=0; i<size; i++) {
			nums[i]= sc.nextInt();
		}
		boolean isascending= true;
		for(int i=0; i< size-1; i++) {
			if(nums[i]>nums[i+1]) {
				isascending= false;
				break;
			}
		}
		if(isascending) {
			System.out.println("SORTED ARRAY");
		}
		else{
			System.out.println("UNSORTED ARRAY");
		}
	}
}
