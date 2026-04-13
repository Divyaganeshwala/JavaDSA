package apnacollege;
import java.util.*;
public class j4loops{
	public static void main1(String args[]) {
		System.out.print("table of 100");
		for(int i=1; i<11; i++) {
			System.out.println(100*i);
		}
	}
	public static void main2(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a number:");
		int n= sc.nextInt();
		System.out.println("List of all even numbers upto n:");
		for (int i=0;i<=n;i++) {
			if(i%2==0) {
				System.out.println(i);
			}
			
		}
	}
	//infinite loop
	public static void main3(String args[]) {
		int i =1;
		for(; i<=6;i++) {
			System.out.println(i);
		}
		System.out.print(i);


		
	}
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("ENTER A NUMBER:");
		int num= sc.nextInt();
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				System.out.println(num+" is NOT PRIME");
				break;
			}
			if(i==num-1) {
				System.out.println(num+" is PRIME");
			}
		}
		
	}
}