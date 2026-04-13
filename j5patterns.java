package apnacollege;
public class j5patterns {
	public static void main1(String args[]) {
		
		for(int i=0;i<=4;i++) {
			for(int j=1; j<=5; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void main2(String args[]) {
		int m=4;
		int n=5;
		for(int i=1; i<=m; i++) {
			for(int j=1; j<=n; j++) {
				if(i==1||j==1||i==m||j==n) {
				  System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}System.out.println();
			
		}
	}
	public static void main3(String args[]) {
		int n=4;
		for(int i =1; i<=n;i++) {
			for(int j=1; j<=i;j++) {
				System.out.print("*");
			}System.out.println();
		}
	}
	public static void main4(String args[]) {
		int  m=4;
		for (int i=m; i>=1; i--) {
			for (int j=1; j<=i;j++) {
				System.out.print("*");
				
			}
			System.out.println();
		}
	}
	public static void main5(String args[]) {
		int m= 4;
		//outer loop
		for(int i=1; i<=m; i++) {
			//inner loop-> space print
			for(int j=1; j<= (m-i); j++) {
				System.out.print(" ");
			}
			//inner loop-> star print
			for(int j=1; j<=i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void main6(String args[]) {
		int n= 5;
		for(int i=1; i<= n; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}System.out.println();
		}
	}
	public static void main7(String args[]) {
		int n=5;
		for(int i=1; i<=n; i++) {
			for (int j=1; j<= n-i+1; j++) {
				System.out.print(j + " ");
			}System.out.println();
		}
	}
	public static void main8(String args[]) {
		int n=5;
		int count=1;
		for(int i=1; i<=n; i++) {
			for(int j=1; j<=i; j++){
				System.out.print(count+" ");
				count++;
			}System.out.println();
		}
	}
	public static void main9(String args[]) {
		int n=5;
		for(int i=1; i<=n; i++) {
			for(int j=1; j<=i; j++) {
				if((i+j)%2==0) {
					System.out.print("1 ");
				}
				else {
					System.out.print("0 ");
				}
			}System.out.println();
		}
	}
	public static void main10(String args[]) {
		int n=5;
		//outer loop
		for(int i=1; i<=n; i++) {
			//inner loop to print spaces
			for(int j=1; j<=n-i; j++) {
				System.out.print(" ");
			}
			//inner loop to print stars
			for(int j=1; j<=n; j++) {
				System.out.print("*");
			}System.out.println();
		}
	}
	public static void main11(String args[]) {
		int n=5;
		//outer loop 
		for(int i=1; i<=n; i++) {
			//inner loop to print spaces
			for(int j=1; j<=(n-i); j++) {
				System.out.print(" ");
			}
			//inner loop to print stars
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}System.out.println();
		}
	}
	public static void main(String args[]) {
		int n=5;
		//outer loop
		for(int i=1; i<=n; i++) {
			//inner loop to print spaces
			for(int j=1; j<=(n-i); j++) {
				System.out.print(" ");
			}
			//inner loop to print left side pyramid numbers
			for(int j=i;j>=1; j-- ) {
				System.out.print(j);
			}
			if(i>=2) {
			//inner loop to print right side pyramid numbers
			   for(int j=2; j<=i;j++ ) {
				   System.out.print(j);
			   }
			}System.out.println();
		}
	}
}
