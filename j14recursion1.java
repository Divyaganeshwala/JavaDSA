package apnacollege;
import java.util.*;
public class j14recursion1{
	//print numbers from n to 1
	public static void printNum(int n) {
		//base case OR base condition
		if(n==0) {
			return;
		}
		System.out.println(n);
		printNum(n-1);
	}
	public static void main0(String args[]) {
		int n=5;
		printNum(n);
	}
	//print numbers from 1 to 5
	public static void printNum1(int n) {
		//base condition
		if(n==6) {
			return;
		}
		System.out.println(n);
		printNum1(n+1);
		
	}
	public static void main1(String args[]) {
		int n=1;
		printNum1(n);
	}
	//sum of n natural numbers
	public static void calcSum(int n,int i,int sum) {
		if(i==n) {
			sum=sum+i;
			System.out.println(sum);
			return;
			 //dont forget to return otherwise memory stack overflow ho jayega
		}
		sum=sum+i;
		calcSum(n,i+1,sum);
	}
	public static void main2(String args[]) {
		int n=5;
		int i=1;
		int sum=0;
		calcSum(n,i,sum);
	}
	//sum of n natural numbers : my way
	public static void calcSum_MW(int n,int sum) {
		//when int function return type is taken instead of void , you write return sum inside
		//if condition => Compiler gives warning:function must return int type value
		//#you need to have return int outside if as well, since it is uncertain to the compiler 
		//if the function will ever go inside if condition
		if(n==0) {//if i would've taken n==0 condition, there would have been 
			      //one more level of function in the memory stack      
			
			System.out.println(sum);
			return;
		}
		sum+=n;
		calcSum_MW(n-1,sum);
		System.out.println(n);
	}
	public static void main3(String args[]) {
		int n=4;
		int sum=0;
		calcSum_MW(n,sum);
	}
	//sum of n natural numbers
	public static int calcSum1(int n) {
		if(n==1) {
			return 1;
		}
		int sumPrev=calcSum1(n-1);
		int sum=n+sumPrev;
		return sum;
	}
	public static void main10(String args[]) {
		int n=4;
		int result=calcSum1(n);
		System.out.println(result);
	}
	//print fibonacci series
	public static void printFib0(int n,int x,int y) {
		if(n==0) {
			return;
		}
		int sum=x+y;
		System.out.print(sum+" ");
		printFib0(n-1,y,sum);
	}
	public static void main4(String args[]) {
		int n=8;
		int x=0;
		int y=1;
		System.out.print(x+" "+y+" ");
		printFib0(n-2,x,y);
	}
	//print fibonacci series more efficiently
	public static void printFib1(int n,int x,int y) {
		if(n==0) {
			return;
		}
		System.out.print(x+" ");
		printFib1(n-1,y,x+y);
	}
	public static void main5(String args[]) {
		int n=8;
		int x=0;
		int y=1;
		printFib1(n,x,y);
	}
	//print fibonacci series MyWay
	public static void printFib_MW(int n,int x,int y) {
		if(n==1) {
			int sum=x+y;
			System.out.print(sum+" ");
			return;
		}
		int sum=x+y;
		System.out.print(sum+" ");
		printFib_MW(n-1,y,sum);
	}
	public static void main6(String args[]) {
		int n=8;
		int x=-1;
		int y=1;
		printFib_MW(n,x,y);
	}
	//print fibonacci series with help of for loop
	public static void main7(String args[]){
		int n=8;
		int x=-1;
		int y=1;
		int sum=x+y;
		for(int i=0;i<n;i++) {
			System.out.print(sum+" ");
			x=y;
			y=sum;
			sum=x+y;
		}
	}
	//print factorial
	public static int calcFact(int n) {
		if(n==0) {
			return 1;
		}
		int factPrev=calcFact(n-1);
		int fact=n*factPrev;
		return fact;
	}
	public static void main8(String args[]) {
		int n=5;
		int result=calcFact(n);
		System.out.println(result);
	}
	//print factorial
	public static void calcFact1(int n,int fact) {
		if(n==0) {
			System.out.println(fact);
			return ;
		}
		fact=fact*n;
		calcFact1(n-1,fact);
	}
	public static void main9(String args[]) {
		int n=5;
		int fact=1;
		calcFact1(n,fact);
	}
//calculate x^n : stack height be n
	public static int calcExpo(int x,int n) {
		if(n==0) {//can't take if(n==0 || n==1):swayam stack figure se vichaar kijiye 
			      //you would've gotten 16 instead of 32 if so..
			return 1;
		}
		if(x==0) {//if you don't write this,code will get executed
			      //but it will take much runtime in recursion
			return 0;
		}
		int expoPrev=calcExpo(x,n-1);
		int expo=x*expoPrev;
		return expo;
	}
	public static void main11(String args[]) {
		int x=2;
		int n=5;
		int result=calcExpo(x,n);
		System.out.print(result);
	}
	public static int calcPower(int x,int n) {
		if(n==0) {
			return 1;
		}
		if(x==0) {
			return 0;
		}
		if(n%2==0) {
			int pow_even=calcPower(x,n/2)*calcPower(x,n/2);
			return pow_even;
		}
		else {
			int pow_odd=calcPower(x,n/2)*calcPower(x,n/2)*x;
			return pow_odd;
		}
	}
	public static void main(String args[]) {
		int x=2;
		int n=5;
		System.out.println(calcPower(x,n));
	}
}

