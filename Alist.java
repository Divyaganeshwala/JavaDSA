package apnacollege;
import java.util.*;
import java.util.ArrayList;

public class Alist {

	public static void main0(String[] args) {
		
		ArrayList<Integer> list1= new ArrayList<>();
		
		list1.add(1);
		list1.add(2);
		list1.add(3);
		list1.add(4);
		list1.add(5);
		System.out.println(list1);
	
		list1.add(2,10);
		System.out.println(list1);
		
		System.out.println(list1.get(2));
		
		list1.remove(2);
		System.out.println(list1);
		
		list1.set(4, 0);
		System.out.println(list1);
		
		System.out.println(list1.contains(0));
		System.out.println(list1.contains(5));
	}
	
	public static void main1(String args[]) {
		
		ArrayList<Integer> list1= new ArrayList<>();
		
		list1.add(5,3);
		System.out.println(list1);
	
	}
	
	public static void main2(String args[]) {
		
		ArrayList<Integer> list1= new ArrayList<>();
		
		list1.add(4);
		list1.add(6);
		list1.add(2);
		list1.add(9);
		list1.add(7);
		
		int max= Integer.MIN_VALUE;
		
		for(int i=0; i< list1.size(); i++) {
			
			if(list1.get(i)> max) {
				
				max= list1.get(i);
			}
		}
		
		System.out.println(max);
	}
	
	public static void main3(String[] args) {
		
		ArrayList<ArrayList<Integer>> mainList= new ArrayList<>();
		
		ArrayList<Integer> list1= new ArrayList<>();
		ArrayList<Integer> list2= new ArrayList<>();
		ArrayList<Integer> list3= new ArrayList<>();
		
		list1.add(1);
		list1.add(2);
		list1.add(3);
		
		list2.add(2);
		list2.add(4);
		
		list3.add(3);
		list3.add(6);
		list3.add(9);
		list3.add(12);
		list3.add(15);
		
		mainList.add(list1);
		mainList.add(list2);
		mainList.add(list3);
		
		System.out.println(mainList);
		
		//accessing individual elements
		for(int i=0; i< mainList.size(); i++) {
			ArrayList<Integer> currentList= mainList.get(i);
			
			for(int j=0; j< currentList.size(); j++) {
				
				System.out.print(currentList.get(j)+" ");
				
			}
			System.out.println();
		}
	}
	
	public static void main4(String[] args) {
		
		ArrayList<Integer> trap= new ArrayList<>();
		trap.add(1);
		trap.add(8);
		trap.add(6);
		trap.add(2);
		trap.add(5);
		trap.add(4);
		trap.add(8);
		trap.add(3);
		trap.add(7);
		
		int maxWater=0; 
		
	    for(int i=0; i< trap.size(); i++) {
	    	
	    	int h1= trap.get(i);
	    	
	    	for(int j=i+1; j< trap.size(); j++) {
	    		
	    		int h2= trap.get(j);
	    		
	    		int height= Math.min(h1, h2);
	    		
	    		int width= j-i;
	    		
	    		int currWater= height* width;
	    		
	    		maxWater= Math.max(maxWater, currWater);
			
			
		    }
	    }
	    
	    System.out.println("Max water trapped: "+ maxWater);
	}
	
	//2 pointer approach
	
	public static int maxWater(ArrayList<Integer> trap) {
		
		int idx1= 0;
		int idx2= trap.size()-1;
		
		int maxWater=0;
		
		while(idx2> idx1) {
			
			int h1= trap.get(idx1);
			int h2= trap.get(idx2);
			int height= Math.min(h1, h2);
			int width= idx2- idx1;
			
			int currWater= height* width;
			
			maxWater= Math.max(maxWater, currWater);
			
			if(h1< h2) {
				idx1++;
			}
			else {
				idx2--;
			}
		}
		
		return maxWater;
	}
	public static void main5(String[] args) {
		
		ArrayList<Integer> trap= new ArrayList<>();
		trap.add(1);
		trap.add(8);
		trap.add(6);
		trap.add(2);
		trap.add(5);
		trap.add(4);
		trap.add(8);
		trap.add(3);
		trap.add(7);
		
		System.out.println("Max water trapped: "+ maxWater(trap));
	}
	
	public static boolean pairSum2( ArrayList<Integer> list) {
		
		int target= 16;
		
		int n= list.size();
		int rp=0;
		
		//Finding pivot point OR break point OR rp
		while( rp< n-1) {
			
			if(list.get(rp)> list.get(rp+1)) {
				
				break;
			}
			rp++;
		}
		
		int lp= rp+1;
		
		while( rp!= lp) {
			
			if(list.get(rp) + list.get(lp)== target) {
				return true;
				
			}
			
			else if( list.get(rp) + list.get(lp) < target) {
				//move lp towards larger elements
				
				lp= (lp+1)%n;
			}
			
			else { 
				//when list.get(lp)+ list.get(rp) >target
				//move rp towards smaller elements
				
				rp= (rp- 1+ n)%n;
			}
		}
		return false;
		
	}public static void main6(String[] args) {
		
		ArrayList<Integer> list= new ArrayList<>();
		
		list.add(11);
		list.add(15);
		list.add(6);
		list.add(8);
		list.add(9);
		list.add(10);
		
		System.out.println(pairSum2(list));
	}
	
	public static void main7(String args[]) {
		ArrayList<Integer> list= new ArrayList<>();
		
		list.add(11);
		list.add(15);
		list.add(6);
		list.add(8);
		list.add(9);
		list.add(10);
		
		int target=16;
		
		for(int i=0; i< list.size(); i++) {
			
			for(int j=i+ 1; j< list.size(); j++) {
				
				if(list.get(i)+ list.get(j)== target) {
					System.out.println("idx: "+i+" "+"idx2: "+j);
					
				}
			}
		}
		
	}
	
	//INCREASING OR DECREASING monotone
	public static void main8(String args[]) {
		
		ArrayList<Integer> list= new ArrayList<>();
		
		list.add(2);
		list.add(2);
		list.add(0);
		
		System.out.println(list+ " is monotonic: "+ isMonotonic(list));
	}
	
	public static boolean isMonotonic(ArrayList<Integer> list) {
		
		boolean inc= true;
		boolean dec= true;
		
		for(int i=0; i<list.size()-1; i++) {
		    if( list.get(i)> list.get(i+1)) {
				inc= false;
			}
		    if( list.get(i)< list.get(i+1)) {
		    	dec= false;
		    }
		}
		return inc|| dec;
	}
	
	public static void LonelyNum(ArrayList<Integer> list) {
		
		Collections.sort(list);
		ArrayList<Integer> newList= new ArrayList<>();
		int n= list.size();
		
		if( n==1) {
			newList.add(list.get(0));
		}
		
		else if( n==2) {
			
			if(list.get(0)+1 < list.get(1)) {
				newList.add(list.get(0));
				newList.add(list.get(1));
				
			}
		}
		
		else if( n> 2) {
		for(int i=1; i< n-1; i++) {
			
			if(list.get(i-1)+1 <list.get(i) && list.get(i)+1 <list.get(i+1)) {
				
				newList.add(list.get(i));
			}
			
		}
		
		if( list.get(0)+1< list.get(1)){
		newList.add(list.get(0));
		}
		
		if( list.get(n-2)+ 1< list.get(n-1))
		newList.add(list.get(n-1));
		
		}
		
		System.out.println(newList);
	}
	
	public static void main9(String[] args) {
		
		ArrayList<Integer> list= new ArrayList<>();
		
		list.add(1);
		list.add(4);
		list.add(9);
		list.add(5);
		list.add(6);
		list.add(1);
		list.add(3);
		
	LonelyNum(list);	
	}
	
	public static void mostFrequentNum(ArrayList<Integer> list, int key) {
		
		int[] arr= new int[1000];
		
		int n= list.size();
		for(int i=0; i< n; i++) {
			
			if(list.get(i)== key && i!= n-1) {
				int followNum= list.get(i+1);
				arr[followNum]++; 
			}
		}
		
		int max= Integer.MIN_VALUE;
		
		for(int i=0; i< 1000; i++) {
			if(arr[i]>0) {
				max= Math.max(max, arr[i]);
			}
		}
		
		for(int i=0; i< n; i++ ) {
			if(arr[i]==max) {
				System.out.println("Most Frequent Number following the key: "+i);
				break;
			}
			else if(i== n-1){
				System.out.println("You cannot input the last element of the array as key");
				break;
			}
		}
	}
	public static void main10(String[] args) {
		
		ArrayList<Integer> list= new ArrayList<>();
		
		list.add(2);
		list.add(2);
		list.add(2);
		list.add(2);
		list.add(3);
		
		int key=2;
		
		mostFrequentNum(list, key);
	}
	
	
	public static void divideConquer(int arr[], int si, int ei) {
		
		//BASE CONDITION
		if(si>= ei) {
			
			return;
		}
		
		ArrayList<Integer> right= new ArrayList<>();
		ArrayList<Integer> left= new ArrayList<>();
		
		boolean alter= true;
		
		//Divide
		for(int i= si; i<= ei; i++ ) {
			
			if(alter) {
				left.add(arr[i]);
			}
			else {
				right.add(arr[i]);
			}
			
			alter= !alter;
		}
		
		//Conquer
		for(int i=si; i<= ei; i++) {
			
			if(!left.isEmpty()) {
				arr[i]= left.remove(0);
			}
			
			else {
				arr[i]= right.remove(0);
			}
		}
		
		//Divide and conquer for left side
		divideConquer(arr, si, (si+ei)/2);
		
		//Divide and conquer for right side
		divideConquer(arr, (si+ei)/2+ 1, ei);

	}
	
	public static int[] beautifulArray(int arr[]) {
		
		int si= 0;
		int ei= arr.length-1;
		
		divideConquer(arr, si, ei);
		return arr;
	}
	
	public static void main(String args[]) {
		
		int n=10;
		int arr[]= new int[n];
		
		for(int i=0; i< n; i++ ) {
			arr[i]= i+1;
			System.out.print(arr[i]+" ");
		}
		
		System.out.println();
        int beautifulArray[]= beautifulArray(arr);
        
        for(int i=0; i<beautifulArray.length; i++) {
        	System.out.print(beautifulArray[i]+" ");
        }
		
	}
}


