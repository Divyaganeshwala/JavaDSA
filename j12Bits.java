package apnacollege;
import java.util.*;
public class j12Bits{
	public static void main0(String args[]){
		
		//get bit
		int n=5;
		int pos=3;
		int bitmask= 1<<pos;
		if((bitmask & n )==0) {
			System.out.println("BIT AT 3RD POSITION IS ZERO");
			
		}
		else {
			System.out.println("BIT AT 3RD POSITION IS ONE");
		}
	       
	}
	public static void main1(String arg[]) {
		//set bit
		int n=5;
		int pos=1;
		int bitmask= 1<< pos;
		int newnum= n | bitmask;
		System.out.println(newnum);
		
	}
	public static void main2(String args[]) {
		//clear bit
		int n= 5;
		int pos= 2;
		int bitmask= ~(1<<pos);
		System.out.println(n & bitmask);
	}
	public static void main3(String args[]) {
		//update bit at position 2 to 1
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n= sc.nextInt();
		//1.clear bit
		int bitmask= ~(1<<2);
		int clearnum= (n & bitmask);
		//2.set bit to 1
		bitmask= ~bitmask;
		int setnum= n|bitmask;
		System.out.println(setnum);
	}
	//power of 2?
	public static void main4(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("ENTER A NUMBER:");
		int num= sc.nextInt();
		int bitmask= num-1;
		if((num & bitmask)==0) {
			System.out.println(num+" is a power of 2");
		}
		else {
			System.out.println(num + " is not a power of 2");
		}
	}
	//toggle a bit at position pos in a number n
	public static void main5(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("ENTER A NUMBER: ");
		int num= sc.nextInt();
		System.out.println("ENTER THE POSITION OF THE BIT WOULD YOU LIKE TO TOGGLE?: ");
		int pos= sc.nextInt();
		//GET BIT
		int bitmask1= 1<<pos; 
		if((bitmask1 & num) ==0) {
			System.out.println("BIT AT "+pos +" POSITION IS: 0");
			//TOGGLE BIT
			int newnum1= num|bitmask1;
			System.out.print("NEW NUMBER POST TOGGLE: "+newnum1);
		}
		else {
			//THE BIT AT THE GIVEN POSITION IS 1
			System.out.println("THE BIT AT "+pos+" POSITION IS: 1");
			//TOGGLE BIT
			int bitmask2= ~bitmask1;
			int newnum2= bitmask2 & num;
	        System.out.println("NEW NUMBER POST TOGGLE: "+newnum2);
		}
	}
	//TO GET THE NUMBER OF 1s IN BINARY REPRESENTATION OF A NUMBER
	public static void main6(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("ENTER A NUMBER: ");
		int num = sc.nextInt();
		int count=0;
		int bitmask=1;
		for(int i=0; bitmask!=0; i++) {
			bitmask=num>>i;
		    if((bitmask&1)!=0) {
		    	count++;
		    } 
		}System.out.println("Number of 1s in  the binary representation of the number:\n"+ count);
	}
	public static void main7(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.print("ENTER NUMBER:");
		int num=sc.nextInt();
		int count=0;
		while(num!=0) {
			if((num&1)==1) {
				count++;
			}
			num=(num>>1);
		}
		System.out.println("THE NUMBER OF 1s IN THE BINARY REPRESENTATION OF THE NUMBER: "+ count);
	}
	//CONVERT DECIMAL TO BINARY
	public static void main8(String args[]) {
		Scanner sc=new Scanner(System.in);
		//input decimal number
		System.out.print("ENTER A NUMBER:");
		int num=sc.nextInt();
		decimalToBinary(num);
	}
	public static void decimalToBinary(int num) {
		int bitMask=1;
		StringBuilder sb=new StringBuilder("");
		//accessing binary digits 
		while(num!=0) {
			if((bitMask&num)==1) {
				sb.append("1");
			}
			else {
				sb.append("0");
			}
			num=(num>>1);
		}
		//reverse the string
		int ind=(sb.length()-1);
		for(int i=0;i<=ind/2;i++) {//writing <=is imp here ,if you just write <; it gives wrong ans for i/p:2.
			char x=sb.charAt(i);
			char y=sb.charAt(ind-i);
			sb.setCharAt(i,y);
			sb.setCharAt(ind-i,x);
		}
		System.out.println("THE BINARY REPRESENTATION OF THE NUMBER:"+sb);
	}
	//CONVERT BINARY TO DECIMAL
	public static void main9(String args[]) {
		Scanner sc= new Scanner(System.in);
		//input binary number
		System.out.print("ENTER\nBINARY NUMBER:");
		String s= sc.next();
		binaryToDecimal(s);
	}
	public static void binaryToDecimal(String s) {
		//accessing binary number digits(chars:))
		StringBuilder num= new StringBuilder(s);
		int sum=0;
		int decnum=0;
		int n=num.length()-1;
		for(int i=n;i>=0;i--) {
			if(num.charAt(i)=='1') {
				sum=1*(int)Math.pow(2,n-i);//Math.pow() returns a double by design
				                           //if i say int sum, 
				                          //then warning:cannot convert from double to int
				                          //if you need it to be int sum only do explicit cast:
				                          //int sum=1*(int)Math.pow(2,i);
				}
			else if(num.charAt(i)=='0') {
				sum=0;
			}
			else {
				System.out.println("INVALID INPUT.\nPlease Enter only a binary number.");
				System.exit(1);//exit(0) : Generally used to indicate successful termination.
				               //exit(1) or exit(-1) or any other non-zero value
				               //– Generally indicates unsuccessful termination.
			}
			decnum=decnum+sum;	
		}
		System.out.println("DECIMAL NUMBER:"+decnum);
	}
}