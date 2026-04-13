package apnacollege;
import java.util.*;
public class j92Darray{
	public static void main0(String args[]) {
		Scanner sc= new Scanner(System.in);
		int rows= sc.nextInt();
		int cols= sc.nextInt();
		int num[][]= new int[rows][cols];
		//input array elements from the user
		//outer loop to control rows
		for (int i=0; i< rows; i++) {
			//inner loop to control columns
			for(int j=0; j<cols; j++) {
				num[i][j]= sc.nextInt();
			}
		}
		//display 2D array
		//outer loop to control rows
		for(int i=0; i<rows;i++) {
			//inner loop to control columns
			for(int j=0; j<cols; j++) {
				System.out.print(num[i][j]+" " );
			}
			System.out.println();
		}
	}
	public static void main1(String args[]) {
		Scanner sc= new Scanner(System.in);
		//declaring array
		System.out.println("How many rows do you want? : ");
		int rows= sc.nextInt();
		System.out.println("How many columns do you want? : ");
		int cols= sc.nextInt();
		int num[][]= new int[rows][cols];
		//taking array elements as user input
		//outer loop control rows
		System.out.println("Enter the elements of the matrix");
		for(int i=0; i<rows; i++) {
			//inner loop controls columns
			for(int j=0; j<cols; j++) {
				num[i][j]= sc.nextInt();
			}
		}
		//input the element to be found, x, from the user
		System.out.println("Enter the element value whose indices are to be found: ");
		int x= sc.nextInt();
		//traversing over array to find x
		//outer loop to control rows
		for(int i=0; i<rows; i++) {
			//inner loop to control columns
			for(int j=0; j< cols; j++) {
				if (num[i][j]== x) {
					System.out.println("The indices of the required element: "+ i+","+" "+j);
				}
			}
		}
	}
	public static void main2(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the no. of rows:");
		int n= sc.nextInt();
		System.out.println("Enter the no. of colums:");
		int m= sc.nextInt();
		//declaring array
		int num[][]= new int[n][m];
		System.out.println("Enter array elements: ");
		//inputting array elements from the user
		for(int i=0; i<n; i++) {
			for(int j=0; j<m; j++) {
				num[i][j]=sc.nextInt();
			}
		}
		int start_rows=0;
		int end_rows=n-1;
		int start_cols=0;
		int end_cols=m-1;
		while(start_rows<=end_rows && end_cols>=start_cols) {
			//traversing right
			for(int i=start_cols; i<=end_cols;i++) {
				System.out.print(num[start_rows][i]+" ");
			}
			start_rows++;
			//traversing down
			for(int i=start_rows; i<=end_rows; i++) {
				System.out.print(num[i][end_cols] +" ");
			}
			end_cols--; 
			
			//traversing left
			for(int i=end_cols; i>=start_cols; i--) {
				System.out.print(num[end_rows][i]+" ");
			}
			
			end_rows--;
			//traversing up
			for(int i= end_rows; i>=start_rows; i--) {
				System.out.print(num[i][start_cols]+" ");
			}
			start_cols++;
		    }
		}
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("How many rows?: ");
		int rows= sc.nextInt();
		System.out.println("How many columns?: ");
		int cols= sc.nextInt();
		//declaring array
		int num[][]= new int[rows][cols];
		//input array elements from user
		//outer loop to control rows
		for(int i = 0; i<rows; i++) {
			for (int j=0; j<cols; j++) {
				num[i][j]=sc.nextInt();
			}
		}
		//transpose of array
		for(int j=0; j<cols; j++) {
			for(int i=0; i<rows; i++) {
				System.out.print(num[i][j]+ " ");
			}
			System.out.println();
		}
		
	}
}