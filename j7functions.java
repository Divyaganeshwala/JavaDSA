package apnacollege;
import java.util.*;
public class j7functions{
	//newFunction to print name
	public static void printMyName(String name) {
		System.out.print(name);
		return;
	}
	public static void main1(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Please enter your name:");
		String name= sc.nextLine();
		printMyName(name);
		
	}
	//newFunction to calculate sum of two numbers
	public static int sumCalculate(int n1, int n2) {
		int sum1= n1+n2;
		return sum1;
	}
	public static void main2(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:");
		int n1= sc.nextInt();
		System.out.print("Enter a number:");
		int n2= sc.nextInt();
		int sum =sumCalculate(n1,n2);//calling function
		System.out.print("sum of both the numbers is :" + sum);
	}
	public static int productCalculate(int n1,int n2) {
		return n1*n2;
	}
	public static void main3(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a number:");
		int n1= sc.nextInt();
		System.out.print("Enter a number:");
		int n2= sc.nextInt();
		System.out.print("product of both numbers is : "+ productCalculate(n1,n2) );
	}
	//run this code and compare it with the one in notebook, please!
	public static int printFactorial(int n) {
		if(n<0) {
			System.out.print("INVALID INPUT");
			//ye case lena tha isliya notebook mein void return type wala function banaya hai
			//because agar neg number input aa jata hai a,toh yeh if condn ke anddar jata hai and phir return
			//nahi ho sakta main function mein since is function ka return type int hai and yaha toh kuch hi 
			//return nahin ho raha hai
			//chalo phir return 0 hi likhkar dekh lete hai...
			return 2;
		}
		else {
	      //for loop
		int factorial= 1;
		for(int i=n; i>=1; i--) {
			factorial=factorial*i;
		}
		return factorial;
		}
	}	
		public static void main4(String args[]) {
			System.out.print("Enter a number: ");
			Scanner sc =new Scanner(System.in);
			int n= sc.nextInt();
			System.out.print("The factorial of "+n+ " is: " + printFactorial(n));
		}

//SINCE THE ABOUVE CODE HAS SO MUCH AMBIGUITY, LETS WRITE ANOTHER CODE TO PRINT FACTORIAL
public static void printFactorial1(int n) {
	if(n<0) {
		System.out.println("INVALID INPUT");
		return;
	}
	else {
		int factorial=1;
		for(int i=n; i>=1; i--) {
			factorial=factorial*i;
		}
		System.out.println("The factorial of "+n+" is: "+ factorial);
		return;
	}
}
public static void main5(String args[]) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number: ");
	int n=sc.nextInt();
	printFactorial1(n);
}
public static void checkPrime(int n) {
	if(n==1) {
		System.out.println("1 is neither prime nor composite");
		return;
	}
	else {
	//loop
	for(int i=2; i<n; i++) {
		if(n%i==0) {
			System.out.println("NOT PRIME");
			break;
		}
		else if(i==n-1) {
			System.out.println("PRIME");
		}
	}
	return;
	}
	
}
public static void main6(String args[]) {
	System.out.println("Enter a number: ");
	Scanner sc= new Scanner(System.in);
	int n = sc.nextInt();
	checkPrime(n);
}
public static void checkEven(int n) {
	if(n%2==0) {
		System.out.println("EVEN");
	}
	else {
		System.out.println("ODD");
	}
	return;
}
public static void main7(String args[]) {
	System.out.println("Enter a number: ");
	Scanner sc= new Scanner(System.in);
	int n= sc.nextInt();
	checkEven(n);
}
public static void tableOfNumber(int n) {
	for(int i=1; i<=10; i++) {
		System.out.println(n+" * "+i+ " = "+ i*n );
		}
	return;
}
public static void main(String args[]) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number: ");
	int n= sc.nextInt();
	System.out.println("The table of the number is:");
	tableOfNumber(n);
}
}