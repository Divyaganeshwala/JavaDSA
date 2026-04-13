package apnacollege;
import java.util.*;
public class j14recursion3 {
	
	//print permutations of a string
	
	public static void printPerm(String str, String permutation) {
		
		//BASE CASE
		
		if(str.length()==0) {
			
			System.out.println(permutation);
			
			return;
			
		}
		
		for(int i=0; i<str.length(); i++) {
			
			char currChar= str.charAt(i);
			
			String newStr= str.substring(0,i)+str.substring(i+1);
			
			printPerm(newStr, permutation + currChar);
			
		}
		
	}
	
	public static void main(String args[]) {
		
		String str="abc";
		
		printPerm(str, "");
		
	}
	
	//count all paths in a maze to move from (0,0) to (n,m)
	//RULES:
	//1)You can only move DOWNWARDS or RIGHTWARDS
	
	public static int countAllPaths(int n, int m, int i, int j) {
		
		//BASE CASE
		
		if(i==m-1 && j==n-1) {
			
			return 1;
			
		}
		
		if(i==m || j==n) {
			
			return 0;
			
		}
		
		int rightPaths= countAllPaths(n, m, i+1, j);
		
		int downPaths= countAllPaths(n, m,i ,j+1);
		
		return rightPaths + downPaths;
	}
	
	public static void main1(String args[]) {
		
		int n=3;
		int m=3;
		
		System.out.println(countAllPaths(n ,m ,0 ,0));
		
	}
	
	//place tiles of size 1 X m on floor of size n X m
	//In how many ways can this be done??
	
	public static int placeTiles(int n, int m) {
		
		//BASE CASE
		
		if(m==n) {
			
			return 2;
			
		}
		
		if(n < m) {
			
			return 1; 
			
		}
		
		int horPlacements= placeTiles(n-1, m);
		
		int verPlacements= placeTiles(n-m, m);
		
		return horPlacements + verPlacements;
	}
	
	public static void main2(String args[]) {
		
		int n=4;
		int m=2;
		
		System.out.println(placeTiles(n, m));
	}
	
	//find the number of ways in which you can invite people to your party
	//single or in pairs
	
	public static int callGuests(int n) {
		
		if(n<=1) {
			
			return 1;
			
		}
		
		int singleWay= callGuests(n-1);
		
		int pairaWay= (n-1)*callGuests(n-2);
		
		return singleWay + pairaWay;
	}
	
	public static void main3(String args[]) {
		
		int n=4;
		
		System.out.println(callGuests(n));
		
	}
	
	//print all subsets of set containing n natural numbers
	
	public static void findSubsets(int n, ArrayList<Integer> subset ) {
		
		if(n==0) {
			System.out.println(subset);
			return;
		}
		
		//to be
		subset.add(n);
		findSubsets(n-1, subset);
		
		//not to be
		subset.remove(subset.size()-1);
		findSubsets(n-1, subset);
	
	}
	
	public static void main4(String args[]) {
		
		int n=3;
		ArrayList<Integer> subset= new ArrayList<>();
		
		
		findSubsets(n, subset);
	}
}
