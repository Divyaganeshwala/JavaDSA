package apnacollege;
import java.util.*;
public class j10strings {
	public static void main0(String args[]) {
		String name1="STEVE ROGERS";
		System.out.println(name1.length());
	}
	public static void main1(String args[]) {
		String name1="steve rogers";
		for(int i=0; i<name1.length(); i++) {
			System.out.println(name1.charAt(i));
		}
	}
	public static void main2(String args[]) {
		String name1= "mango";
		String name2= "Mango";
		System.out.print(name1.compareTo(name2));
	}
	public static void main3(String args[]) {
		String name1 = "Mahendra Singh Dhoni";
		
		System.out.println(name1.charAt(0)+ name1.charAt(9) +name1.substring(15,name1.length()));
		System.out.print(name1.charAt(0));
		System.out.print(name1.charAt(9) + name1.substring(15,name1.length()));
	}
	//little ambiguous 
	public static void main4(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number of elements in array?: ");
		int elem= sc.nextInt();
		//declaring array
		String names[]=new String[elem];
		System.out.println("Enter the names of your top "+ elem +" idols: ");
		//accepting array elements from the user
		for(int i=0; i<elem; i++) {
			names[i]= sc.nextLine();
		}
		int length=0;
		//calculating cumulative length of all array elements
		for(int i=0; i<elem; i++) {
			String a= names[i];
			length= length +a.length();
		}
		System.out.println(length);
	}
	public static void main5(String args[]) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number of elements in array?: ");
		int elem= sc.nextInt();
		//declaring array
		String names[]=new String[elem];
		System.out.println("Enter the names of your top "+ elem +" idols: ");
		//accepting array elements from the user
		for(int i=0; i<elem; i++) {
			names[i]= sc.next();
		}
		int length=0;
		//calculating cumulative length of all array elements
		for(int i=0; i<elem; i++) {
			String a= names[i];
			length= length +a.length();
		}
		System.out.println(length);
	}
	public static void main6(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("How many elements in the array?: ");
		int elem= sc.nextInt();
		//declaring array
		String replace[]= new String[elem];
		System.out.println("Enter the strings");
		//accepting user input for array elements
		for(int i=0; i<elem; i++) {
			replace[i]=sc.next();
		}
		
		//accessing array elements
		char rep='e';//e per double quotes lekar error bata raha hai?
		for(int i=0; i<elem; i++ ) {
			String result= replace[i];
			String original=result;
			for(int j=0; j< result.length(); j++) {
				char traverse= result.charAt(j);
				if(traverse==rep) {
				   result= result.substring(0,j)+'i'+result.substring(j+1);
				}
				if(j==result.length()-1 && result!=original) {
					   System.out.println(original+"=> RESULT: "+ result);
					   break;
				   }
				else if(j==result.length()-1 && result.charAt(result.length()-1)!=rep){
					System.out.println(original+"=> RESULT: "+ original);
				}
			}
		}
	}//better code for the above problem
	public static void main7(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("How many elements in the array?: ");
		int elem= sc.nextInt();
		//declaring array
		String name[]= new String[elem];
		//taking user input for array elements
		System.out.println("Enter the strings:");
		for(int i=0; i<elem; i++) {
			name[i]=sc.next();
		}
		//accessing array elements=>strings
		for(int i=0; i<elem; i++) {
			String original= name[i];
			//initializing String result
			String result= original;
			//accessing string characters
			for(int j=0; j<name[i].length();j++) {
				if(name[i].charAt(j)=='e'){//single quotes are used for literal char
				                           //double quotes are used for literal String
				//LHS and RHS both of which are being compared are of char type
				   
				   result=  result.substring(0,j)+'i'+ result.substring(j+1);
			    }
			}System.out.println(original+" => "+ result);	
	    }
	}
	public static void main8(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("How many elements in array?");
		int elem= sc.nextInt();
		//declaring array
		String names[]= new String[elem];
		System.out.println("Enter the array elements:");
		//accepting user input for array elements
		for(int i=0; i<elem; i++) {
		    names[i]=sc.next();
	    }
		//declaring an empty string
		String result="";
		for(int i=0; i<elem; i++) {
			
			
			for(int j=0; j< names[i].length(); j++) {
			    if(names[i].charAt(j)=='e') {
				   result=result+"i";
			    }
			    else {
				   result= result+ names[i].charAt(j);
			    }
		    }
			System.out.println(names[i]+ " => " + result);
	    }
	}
	public static void main9(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your email-ID: ");
		String mail=sc.next();
		//traversing the string
		for(int i=0; i<mail.length(); i++) {
			if(mail.charAt(i)=='@') {
				System.out.println("Username = "+ mail.substring(0,i));
				break;
			}
		}   
	}
	public static void main10(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your email-ID: ");
		String mail=sc.next();
		//traversing the string
		for(int i=0; i<mail.length(); i++) {
			if(mail.charAt(i)=='@') {
				System.out.println("Username = "+ mail.substring(0,i));
				break;
			}
			else if(i==mail.length()-1 & i!='@'){
				System.out.println("INVALID INPUT");
			}
		}   
	}
	//using boolean variable
	public static void main11(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your email id:");
		String mail= sc.next();
		int num=0;
		boolean aIsPresent = false;
		for(int i=0; i<mail.length(); i++) {
			if(mail.charAt(i)=='@') {
				aIsPresent=true;
				num=i;
				break;
			}
		}
		if(aIsPresent) {
			System.out.println("Username = "+ mail.substring(0,num));
		}
		else {
			System.out.println("INVALID INPUT");
		}
	}
	//using empty strings {are they mutable?, can you not write @ in java variable names?}
	public static void main12(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your email-ID:");
		String mail= sc.next();
		String username="";
		for(int i=0; i<mail.length(); i++) {
			if(mail.charAt(i)=='@') {
				break;
			}
			else {
				username += mail.charAt(i);
			}
		}
		System.out.println("Username: "+ username);
	}
	//i/p StringBuilder from user
	public static void main13(String args[]) {
		Scanner sc= new Scanner(System.in);
		StringBuilder sb;
		//input string from user
		//sb= sc.next(); =>gives=> Type mismatch:cannot convert from String to StringBuilder
		//there are 2 ways to INDIRECTLY get StringBuilder as input from user 
		//String str;

        //str = sc.nextLine();
        //StringBuilder strb  = new StringBuilder(str);
	
		//OR  
		//
		//StringBuilder strb  = new StringBuilder("");
		
        // strb.append( sc.nextLine());
        //System.out.println(strb);
		//You cannot fetch a StringBuilder object from the Standard Input
        StringBuilder strb  = new StringBuilder("");
		System.out.println("Enter string");
        strb.append( sc.nextLine());
        System.out.println("o/p 1:"+strb);
        
        //or
        
        String str1;
        System.out.println("Enter string");
        str1 = sc.nextLine();
        StringBuilder strb1  = new StringBuilder(str1);
        System.out.println(strb1);
	}
	//reverse of a string
	public static void main14(String args[]) {
		Scanner sc= new Scanner(System.in);
		//input string from a user
		System.out.println("Enter a string:");
		String str= sc.next();
		String reverse="";
		for(int i=str.length()-1; i>=0; i--) {
			reverse= reverse + str.charAt(i);
		}
		System.out.println("reverse: "+ reverse);
	}
	//find frequency of a character in a string
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in) ;
			System.out.println("Enter the string:");
			String str= sc.nextLine();
			System.out.println("Enter the character whose frequency is to be found:");
			char c= sc.next().charAt(0);
			int count=0;
			//traversing the string
			for(int i=0; i<str.length(); i++) {
				if(str.charAt(i)== c) {
					count += 1;
				}
			}
			System.out.println("The frequency of "+c+" in the given string is: "+count );
	}
	//
}
