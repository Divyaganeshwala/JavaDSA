package apnacollege;

public class j6advpatterns {
public static void main1(String args[]) {
	int n=4;
	//upper half
	for(int i=1; i<=n;i++) {
		//first part stars
		for(int j=1; j<=i; j++) {
			System.out.print("*");
		}
		//spaces
		int spaces= 2*(n-i);
		for(int j=1;j<=spaces;j++ ) {
			System.out.print(" ");
		}
		//second part stars
		for(int j =1; j<=i; j++) {
			System.out.print("*");
		}System.out.println();
	}
	//lower half
		for(int i=n; i>=1;i--) {
			//first part stars
			for(int j=1; j<=i; j++) {
				System.out.print("*");
			}
			//spaces
			int spaces= 2*(n-i);
			for(int j=1;j<=spaces;j++ ) {
				System.out.print(" ");
			}
			//second part stars
			for(int j =1; j<=i; j++) {
				System.out.print("*");
			}System.out.println();
        }
}
public static void main2(String args[]) {
	int n=4;
	//upper half
	for(int i=1; i<=n; i++) {
		//spaces
		int spaces= n-i;
		for(int j=1; j<=spaces; j++) {
			System.out.print(" ");
		}
		//first half stars
		for(int j=1; j<=i; j++) {
			System.out.print("*");
		}
		//second half stars
		for(int j=1;j<i;j++) {
			System.out.print("*");
		}System.out.println();
	}
	//lower half
	for(int i=n; i>=1; i--) {
		//spaces
		int spaces= n-i;
		for(int j=1; j<=spaces; j++) {
			System.out.print(" ");
		}
		//first half stars
		for(int j=1; j<=i; j++) {
			System.out.print("*");
		}
		//second half stars
		for(int j=1;j<=i-1;j++) {
			System.out.print("*");
		}System.out.println();
	}
}
public static void main3(String args[]) {
	int n= 4;
	//upper half
	for(int i=1; i<=n; i++) {
		//spaces
		int spaces= n-i;
		for(int j=1; j<=spaces; j++ ) {
			System.out.print(" ");
		}
		//stars
		for(int j=1; j<=2*i-1; j++) {
			System.out.print("*");
		}System.out.println();
	}
	//lower half
		for(int i=n; i>=1; i--) {
			//spaces
			int spaces= n-i;
			for(int j=1; j<=spaces; j++ ) {
				System.out.print(" ");
			}
			//stars
			for(int j=1; j<=2*i-1; j++) {
				System.out.print("*");
			}System.out.println();
		}
}
public static void main4(String args[]) {
	int n=5;
	//outer loop
	for(int i=1; i<=n; i++) {
		//spaces
		int spaces=n-i;
		for(int j=1; j<=spaces; j++) {
			System.out.print(" ");
		}
		//1st half numbers
		for(int j=i; j>=1; j-- ) {
			System.out.print(j);
		}
		//2nd half numbers
		for(int j=1; j<=i; j++) {
			System.out.print(j);
		}System.out.println();
	}
}
public static void main5(String args[]) {
	int n=10;
	for(int i=1; i<=n;i++) {
		for(int j=1; j<=n; j++) {
			if(j==1||i==j||i+j==n+1||j==n) {
				System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
		}System.out.println();
	}
}
public static void main6(String args[]) {
	int n=5;
	//outer loop
	for(int i=1; i<=n; i++) {
		//spaces
		for(int j=1;j<=n-i;j++) {
			System.out.print(" ");
		}
		//printing the hollow pattern
		for(int j=1; j<=n;j++) {
			if(i==1||j==1||i==n||j==n) {
				System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
		}System.out.println();
	}
}
public static void main7(String args[]) {
	int n=5;
	//outer loop
	for(int i=1; i<=n; i++) {
		//spaces
		for(int j=1; j<=n-i; j++) {
			System.out.print(" ");
		}
		//printing values
		for(int j=1; j<=i; j++) {
			System.out.print(j+" ");
		}System.out.println();
	}
}
public static void main8(String args[]){
	int n=4;
	//outer loop
	for(int i=1; i<=n; i++) {
		//printing spaces
		for(int j=1; j<= i-1; j++) {
			System.out.print(" ");
		}
		//printing values
		for(int j=i; j<=n; j++ ) {
			System.out.print(i+" ");
		}System.out.println();	
		}
}
public static void main9(String args[]) {
	int n=4;
	int k=1;
	for(int i=n; i>=1; i--) {
		//printing spaces
		for(int j=1; j<=n-i; j++) {
			System.out.print(" ");
		}
		//printing values
		for(int j=1; j<=i; j++) {
			System.out.print(k+" ");
		}k++;
		System.out.println();
	}
}
}

