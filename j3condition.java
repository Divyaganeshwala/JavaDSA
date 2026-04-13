package apnacollege;
import java.util.*;
public class j3condition {

	public static void main1(String[] args) {
		System.out.print("Enter your age: ");
		Scanner sc= new Scanner(System.in);
		int age= sc.nextInt();
		if(age >= 18 ) {
			System.out.print("You are an adult");
		}
		else {
			System.out.print("You are a minor");
		}

	}
	public static void main2(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num= sc.nextInt();
		int rem= num%2;
		if(rem==0) {
			System.out.print("EVEN number");
		}
		else {
			System.out.print("ODD number");
		}
	}
	public static void main4(String args[]) {
		System.out.print("enter number a:");
		Scanner sc= new Scanner(System.in);
		int a= sc.nextInt();
		System.out.print("Enter number b:");
		int b= sc.nextInt();
		if(a==b) {
			System.out.print("equal");
		}
		else{
			if(a>b) {
			   System.out.print("a is greater");
		    }
			else {
				System.out.print("a is lesser");
			}
	    }

    }public static void main5(String args[]) {
    	Scanner sc=new Scanner(System.in);
    	int a= sc.nextInt();
    	int b= sc.nextInt();
    	if(a==b) {
    		System.out.print("EQUAL");
    	}
    	else if(a>b) {
    		System.out.print("a is greater");
    	}
    	else {
    		System.out.print("a is lesser");
    	}
    }//WHEN CURLY BRACES DONT MATTER!!!
    public static void main6(String args[]) {
    	if(4%3==0) 
    	System.out.print("CHRIS\n");
    	System.out.print("evans");
    }
    public static void main7(String args[]) {
    	
    	Scanner sc= new Scanner(System.in);
    	System.out.print("enter a button:");
    	char button= sc.next().charAt(0);
    	switch(button) {
    	case 'a':System.out.print("hello");
    	break;
    	case 'b':System.out.print("namaste");
    	break;
    	case 'c':System.out.print("bonjour");
    	break;
    	default: System.out.print("Invalid button");
    	}
    }
    public static void main8(String args[]) {
    	Scanner sc= new Scanner(System.in);
    	System.out.print("Enter a number a:");
    	int a =sc.nextInt();
    	System.out.print("Enter a number b:");
    	int b= sc.nextInt();
    	System.out.print("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division\n5. Modulo"
    			+"\nEnter a number to perform respective operation on a & b:");
    	int num= sc.nextInt();
    	switch(num){
    	case 1: System.out.print(a+b);
    	break;
    	case 2:System.out.print(a-b);
    	break;
    	case 3:System.out.print(a*b);
    	break;
    	case 4:System.out.print(a/b);
    	break;
    	case 5:System.out.print(a%b);
    	break;
    	default:System.out.print("Invalid button");
    	}
    	
    }public static void main9(String args[]) {
    	Scanner sc = new Scanner(System.in);
    	System.out.print("Enter the position of month whose name you wish to know:");
    	int num= sc.nextInt();
    	switch(num) {
    	case 1: System.out.print("jan");
    	break;
    	case 2: System.out.print("feb");
    	break;
    	
    	}
    }
    
    
	
}



