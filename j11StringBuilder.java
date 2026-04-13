package apnacollege;
import java.util.*;
public class j11StringBuilder {
	public static void main0(String args[]) {
		Scanner sc= new Scanner(System.in);
		//input a StringBuilder
		System.out.println("Enter a string:");
		String str= sc.nextLine();
		//reverse of a string
		StringBuilder sb= new StringBuilder(str);
		for(int i=0; i<sb.length()/2; i++) {
			int  frontIndex= i;
			int  backIndex= sb.length()-1-i;
			
			char frontChar= sb.charAt(frontIndex);
			char backChar= sb.charAt(backIndex);
			
			sb.setCharAt(backIndex,frontChar);
			sb.setCharAt(frontIndex, backChar);
			if(i==0) {
				System.out.println("The Process:");
			}
			System.out.println(sb);
			}
		System.out.println("Reverse :"+ sb);
	}
	//cumulative length of the string code
     public static void main1(String args[]) {
    	 Scanner sc= new Scanner(System.in);
    	 System.out.println("How many elements in the array?:");
    	 int elem= sc.nextInt();
    	 String name[]= new String[elem];
    	 //input array elements
    	 System.out.println("Enter the elements:");
    	 for(int i=0; i<elem; i++) {
    		 name[i]= sc.nextLine();
    	 }
    	 //1. run a loop to find individual string lengths and add them up
    	 //2. run a loop to append the strings and then find the lengths at once
    	 int len=0;
    	 for(int i=0; i<elem; i++) {
    		 len= len+ name[i].length();
    	 }System.out.println("The cumulative length of strings entered:"+ len);
    	 
    	 StringBuilder sb= new StringBuilder("");
    	 
    	 for(int i=0; i<elem; i++) {
    		 sb=sb.append(name[i]);
    	 }
    	 int len1=sb.length();
    	 System.out.println("The cumulative length of strings entered:" + len1);
 
     }
     public static void main2(String args[]) {
    	 //replace e with i
    	 Scanner sc =new Scanner(System.in);
    	 System.out.println("How many elements in your array?: ");
    	 int elem= sc.nextInt();
    	 //declaring array
    	 String name[]= new String[elem];
    	 System.out.println("Enter the string elements:");
    	 //input array elements
    	 for(int i =0; i < elem; i++ ) {
    		 name[i]= sc.next();
    	 }
    	 //accessing strings from array
    	 for(int i=0; i<elem; i++) {
    		 StringBuilder nimes= new StringBuilder("");
    		 //accessing chars from individual strings
    		 for(int j=0; j < name[i].length(); j++) {
    			 if(name[i].charAt(j)=='e') {
    				 nimes= nimes.append('i');
    			 }
    			 else {
    				 nimes= nimes.append(name[i].charAt(j));
    			 }
    		 }System.out.println(name[i] + " => " + nimes);
    	 }
     }
     //to print username for entered email-id
     public static void main(String args[]) {
    	 Scanner sc= new Scanner(System.in);
    	 System.out.println("Enter your email-ID:");
    	 String mail= sc.next();
    	 StringBuilder sb= new StringBuilder("");
    	 //accessing string elements
    	 for(int i=0; i<mail.length(); i++) {
    		 if(mail.charAt(i)=='@') {
    			 break;
    		 }
    		 else {
    			 sb= sb.append(mail.charAt(i));
    		 }
    	 }
    	 System.out.println("Username:" + sb);
     }
}
