package apnacollege;
import java.util.*;
public class imp_questions1{
	public static int avg(int n1, int n2, int n3) {
		return (n1+n2+n3)/3;
	}
	public static void main1(String args[]) {
		Scanner sc= new Scanner(System.in);
		int n1= sc.nextInt();
		int n2= sc.nextInt();
		int n3= sc.nextInt();
		System.out.println("The average of 3 number:"+ avg(n1,n2,n3));
	}
	public static void main2(String args[]) {
		System.out.println("Enter a number: ");
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		int sum=0;
		for(int i=1; i<=n; i=i+2) {
			sum=sum+i;
		}
		System.out.println(sum);
		
	}
	public static void greaterNumber(int n1, int n2) {
		if(n1==n2) {
			System.out.println("EQUAL NUMBERS");
			return;
		}
		else if(n1>n2) {
			System.out.println(n1+" is the greater number");
			return;
		}
		else {
			System.out.println(n2+" is the greater number");
			return;
		}
	}
	public static void main3(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number:");
		int n1= sc.nextInt();
		System.out.println("Enter another number:");
		int n2= sc.nextInt();
		greaterNumber(n1,n2);
	}
	public static double calculateCircumference(float radius) 
{
		return 2*3.14159*radius;
	}
	public static void main4(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a number: ");
		float radius= sc.nextInt();
		System.out.println("The circumference of the circle is : "+ calculateCircumference(radius) );
		
	}
	public static void votingEligibility(int age){
		if(age<0) {
			System.out.println("INVALID INPUT");
		}
	    else if (age>=18) {
			System.out.println("ELIGIBLE TO VOTE");
		}
		else {
			System.out.println("INELIGIBLE TO VOTE");
		}
		return;
	}
	public static void main5(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your age, please:");
		int age= sc.nextInt();
		votingEligibility(age);
	}
	//infinite loop using do while 
	public static void main6(String args[]) {
		int i=1;
		do {
			System.out.print("DWIGHT ");
		}while(i<5);
	}
	public static void main7(String args[]) {
		Scanner sc= new Scanner(System.in);
		int zero=0;
		int posi=0;
		int neg=0;
		int choice=1;// you have to initialise this outside do-while, if you dont ; then you will  
		do {                                             //do it on line 103 saying int choice=sc.nextInt();
			System.out.println("Enter a number:");      //but phir while(mein condn likhte waqt you cant:
			int num= sc.nextInt();                      //1] while(choice==1);
			if(num>0) {                                  //compiler will refuse to recognise choice since 
				posi++;                                  //it was first declared in the loop and loop ki  
			}                                            //scope loop tak simit hai.
			else if(num==0) {                          // 2] while(int choice==1);
				zero++;                                  // cant declare a variable inside the while
			}                                            // condition bracket.
			else {
				neg++;
			}
			System.out.println("Would you like to input anothe number?\n"+"PRESS '1' to CONTINUE\n"+ 
			"PRESS '0' to EXIT");
			choice= sc.nextInt();
		}while(choice==1);
		System.out.println("NUMBER OF POSITIVE NUMBERS ENTERED BY USER: "+posi );
		System.out.println("NUMBER OF ZEROES ENTERED BY USER: "+zero );
		System.out.println("NUMBER OF NEGATIVE NUMBERS ENTERED BY USER: "+neg );
		
	}
	public static int expo(int x, int n) {
		int a=x;//globally declare krdiya toh, change in x inside the loop does not affect the value of a 
		                                         //which remains equal to initial value of x, since the  
		//Math.pow(x,n);                         //scope of the variable x is limited to the loop.
	    x=1;
		for(int i=1; i<=n;i++) {
			x=x*a;
			
		}System.out.println(a);
		return x;
	}
	public static void main8(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number:");
		int x = sc.nextInt();
		System.out.println("Enter another number:");
		int n = sc.nextInt();
		System.out.println("x^n:"+ expo(n,x) ); //yaha per x,n ki position badalne se 
		                                        //o/p per bohot farakh padta hai
     
	}
	//GCD
	public static void main9(String args[]) {
		Scanner sc= new Scanner(System.in);
		int n1= sc.nextInt();
		int n2= sc.nextInt();
		
		if(n1>n2) {
			int n=n2;
		}
		else if (n2>n1) {
			int n=n1;
		}
		else {
			int n=n1;
		}
		
		//for (int i=n; i>1; i--) {    //SCOPE OF VARIABLES PURA EK ALAG SE TOPIC HAI
			                            //USE STUDY KARO
		}
	//}
	public static void main(String arg[]) {
		int x=-1;
		int y=1;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number of elements you want in \nfibonacci series:");
		int n= sc.nextInt();
		for(int i=1; i<=n; i++) {
			int sum= x+y;
			System.out.print(sum+" ");
			x=y;
			y=sum;
		}
	}
}
