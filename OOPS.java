package apnacollege;

import java.util.*;

public class OOPS{
	
	public static void main(String args[]) {
		
		//create an object sc of Scanner class
		Scanner sc= new Scanner(System.in);
		
		//Accept user input for First complex number
		System.out.println("ENTER FIRST COMPLEX NUMBER: ");
		System.out.print("Real part: ");
		int r1= sc.nextInt();
		
		System.out.print("Imaginary part: ");
		int i1= sc.nextInt();
		
		//Accept user input for Second complex number
		System.out.println("ENTER SECOND COMPLEX NUMBER: ");
		System.out.print("Real part: ");
		int r2= sc.nextInt();
		
		System.out.print("Imaginary part: ");
		int i2= sc.nextInt();		
		
		//initializing properties of class Complex through objects a and b
		Complex a= new Complex(r1, i1);
		Complex b= new Complex(r2, i2);
		
		//Invoke method add(Complex, Complex) of Class Complex by 
		//using ClassName itself
		//Static methods can be called by the class name
		//This is because they belong to a Class and 
		//not to any instance of the Class
		Complex sum= Complex.add(a, b);
		//Integer.toString() 
		//likewise we can call a method of a class by => Class.method();
		//Complex.add()
		

		//Invoke method add(Complex, Complex) of Class Complex by 
		//using ClassName itself
		Complex difference= Complex.subtract(a, b);
		
		//Print Sum and Difference of two complex numbers
		Complex.printResult(sum, difference); 
	}
}

class Complex{
	
	int real;
	int imag;
	
	Complex(int r, int i){
		
		real=r;
		imag=i;
		
	}
	
	static Complex add(Complex a, Complex b) {
	//This method has to be static else,
	//error occurs when the method is called:
	//Warning: cannot make a non static reference from a static context
		                //i.e., from (public static main(String args[]))
		
		//creating a new object of class Complex 
		return new Complex(a.real + b.real, a.imag + b.imag);
	}
	
	static Complex subtract(Complex a, Complex b) {
		
		//creating a new object of class Complex
		return new Complex(a.real- b.real, a.imag- b.imag);
		
	}
	
	static void printResult(Complex sum, Complex difference) {
		
		//print sum of complex numbers
		System.out.println("SUM: "+ sum.real+"+"+"("+sum.imag+")i2");
		
		//print difference of complex numbers
		System.out.println("DIFFERENCE: "+difference.real+"+"+"("+difference.imag+")i");
	}
	
	
	
}



