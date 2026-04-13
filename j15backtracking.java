package apnacollege;
import java.util.*;
public class j15backtracking{
	
	static List<List<String>> allBoards= new ArrayList<>();
	
	public static boolean queenIsSafe(int row, int col, char board[][]) {
		
		//horizontal check
		for(int j=0; j<board[0].length; j++) {
			if(board[row][j]=='Q') {
				return false;
			}
		}
		
		//vertical check
		for(int i=0; i<board.length; i++) {
			if(board[i][col]=='Q') {
				return false;
			}
		}
		
		//upperRight diagonal check
		for(int i=row, j=col; i>=0 && j< board.length; i--, j++) {
			if(board[i][j]=='Q') {
				return false;
			}
		}
		
		//upperLeft diagonal check
		for( int i= row, j=col; i>=0 && j>=0; i--, j--) {
			if(board[i][j]=='Q') {
				return false;
			}
		}
		
		//lowerLeft diagonal check
		for(int i=row, j=col; i<board.length &&j>=0; i++, j--) {
			if(board[i][j]=='Q') {
				return false;
			}
		}
		
		//lowerRight diagonal check
		for(int i=row, j=col; i< board.length && j<board[0].length; i++, j++ ) {
			if(board[i][j]=='Q') {
				return false;
			}
		}
		return true;
	}
	
	public static void boardToAllBoards( char board[][]){
		
		List<String> newBoard= new ArrayList<>(); 
		
		//Traverse over the 2D array
		for(int i=0; i< board.length; i++ ) {
			
			String rows= "";
			
			for(int j=0 ; j < board[0].length; j++ ) {
				
				if(board[i][j]=='Q') {
					
					rows+="Q";
					
				}
				
				else {
					
					rows+=".";
				}
				
			}
			
			newBoard.add(rows);
		}
		
		allBoards.add(newBoard);
		System.out.println(newBoard);
	}
	
	//Function where recursion is happening
	public static void traverseBoard(char board[][], int n, int col ) {
		
		//BASE CASE
		if(col== board[0].length) {
			
			//Convert each row of 2D array board to List<String> 
			//and store in List<List<String>> allBoards 
			boardToAllBoards(board);
			return;
		}
		for(int row=0; row< board.length; row++) {
			
			//for(int cols=0; cols< board[0].length;cols++) { 
			  //instead of this inner for loop we use recursion and call the function
			  //after the code inside inner for loop is written
			
			
			
			if(queenIsSafe(row, col, board)) {
				
				board[row][col]='Q';
				//when cell found in a col, control moves onto next col
				traverseBoard(board, n, col+1);
				//if from deeper level i.e., in the next function call no safe cell is found,
				// => positioning of Queen in previous level i.e., this current level here is wrong
				// => replace the 'Q' in the current cell of THIS level with '.'
				//and iterate to next row in col corresponding to THIS level
				//and place Queen there and again move on to deeper level
				board[row][col]='.';
			}
			//if queenIsNotSafe it will iterate to next row in same col to check if
			//QueenIsSafe
			
		}
	}
	
	public static void solveNQueens(int n) {
		
		char board[][]= new char[n][n];
		
		traverseBoard(board, n, 0);//zero for traversing using nested for loops
		
		return ;
	}
	
	
	public static void main0(String args[]) {
		
		int boardSize=4;
		
		solveNQueens(boardSize);
		
		System.out.println(allBoards);
	}
	
	    //i/p={1,2,3}
	
		//o/p=all permutations of the set in a set
		
		static List<List<Integer>> allPerm= new ArrayList<>();
		
		public static void printPerm(int arr[], List<Integer> newPerm) {
			
			//BASE CASE
			
			if(newPerm.size()==arr.length){
				
				allPerm.add(new ArrayList<>(newPerm));
				
				return;
				
			}
			
			for(int i=0; i< arr.length; i++) {
				
				if(newPerm.contains(arr[i])) {
					
					continue; //Element already exists, skip the below statements
					          //and move on to next iteration
					
				}
				
				newPerm.add(arr[i]);
				
				printPerm(arr, newPerm);//check during first recall only what will happen 
				                        //in backtracking 
				                        //then take appropriate step
				newPerm.remove(newPerm.size()-1);
				
			}
		}
		public static void main1(String args[]) {
			
			int arr[]= {1, 2, 3};
			
			List<Integer> newPerm= new ArrayList<>();
			
			printPerm(arr, newPerm);
			
			System.out.println(allPerm);
		}
		
		public static void main2(String args[]) {
			
			List<Integer> L1= new ArrayList<>();
			
			aboutArrayList( L1);
			
		}
		
		public static void aboutArrayList( List<Integer> L1) {
			
			System.out.println("aboutArrayList:");
			
			List<List<Integer>> L2= new ArrayList<>();	
			
			for(int i=0; i< 3; i++) {
				
				L1.add(i);
				L2.add(L1);
				
				System.out.println(L2);
			}
			System.out.println(L2);
		}
	public static void main3(String args[]) {
			
			List<Integer> L1= new ArrayList<>();
			
			aboutNewArrayList( L1);
			
		}
		
		public static void aboutNewArrayList( List<Integer> L1) {
			
			System.out.println("aboutNewArrayList:");
			
			List<List<Integer>> L2= new ArrayList<>();
			
			for(int i=0; i< 3; i++) {
				
				L1.add(i);
				L2.add(new ArrayList<>(L1));
				
				System.out.println(L2);
			}
			System.out.println(L2);
		}
		
		public static boolean knightIsSafe(char chessBoard[][], int col, int row) {
			
			//upperRight diagonal check
			for(int i=row, j=col; i>=0 && j< chessBoard[0].length; i--, j++) {
				if(chessBoard[i][j]=='K') {
					return false;
				}
			}
			
			//upperLeft diagonal check
			for(int i=row, j=col; i>=0 && j>=0; i-- ,j--) {
				if(chessBoard[i][j]=='K') {
					return false;
				}
			}
					
			//lowerLeft diagonal check
			for(int i=row, j=col; i<chessBoard.length && j>=0; i++ ,j--) {
				if(chessBoard[i][j]=='K') {
					return false;
				}
			}
					
			//lowerRight diagonal check
			for(int i=row, j=col; i<chessBoard.length && j<chessBoard[0].length; i++, j++) {
				if(chessBoard[i][j]=='K') {
					return false;
				}
			}
					
			return true;
		}
		
		static List<List<String>> allBoard= new ArrayList<>(); 
		
		public static void saveBoard(char chessBoard[][]) {
			
			List<String> newBoard= new ArrayList<>();
			
			for(int i=0; i< chessBoard.length; i++) {
				
				String rows= "";
				
				for(int j=0; j< chessBoard[0].length; j++) {
					
					if(chessBoard[i][j]=='K') {
						rows+='K';
					}
					else {
						rows+='.';
					}
				}
				
				newBoard.add(rows);
			}
			
			allBoard.add(newBoard);
		}
		
		public static void traverseBoard(char chessBoard[][], int j) {
			
			//BASE CASE
			
			if(j==chessBoard[0].length) {
				
				saveBoard(chessBoard);
				
				return;
			}
			
			for(int i=0; i<chessBoard.length; i++) {
				
			    if(knightIsSafe(chessBoard, j, i)){
				
				      chessBoard[i][j]='K';
				
			       	  traverseBoard( chessBoard, j+1);
			       	  
			       	  chessBoard[i][j]='.';
			    } 
		    }    
		}
		
		//solveNKnights
		public static void main(String args[]) {
			
			int n=4;
			
			char chessBoard[][]= new char[n][n];
			
			traverseBoard(chessBoard, 0);
			
			System.out.println(allBoard);
		}
		
		public static boolean isValid(char board[][], int row, int col, int num) {
			
			for(int i=0; i< board.length; i++) {
				
				//row check
				if(board[row][i]==(char)(num+'0')) {
					return false;
				}
				
				//col check
				if(board[i][col]==(char)(num+'0')) {
					return false;
				}
				
			}	
			

			//finding the 3X3 grid, where the current cell is located => (row/3), (col/3)
			//and coordinates of the starting cell of the current grid => (row/3)*3, (col/3)*3
				
			int startRow= (row/3)*3; //startRow= row- row%3
			int startCol= (col/3)*3; //startCol= col- col%3
				
			//traversing over the grid
			
			for(int i=startRow; i< startRow+3; i++) {
				
				for(int j=startCol; j< startCol+3; j++) {
						
				    if(board[i][j]==(char)(num+'0')) {
				    	
					   return false;
				    }
		        }
			}
			
			return true;
		}
		
		public static boolean solveSudoku( char board[][], int row, int col) {
			
			//BASE CASE
			if(row==board.length) {
				
				return true;
				
			}
			
			//update rows and cols for next iteration_via recursion
			
			int nrow= 0;
			int ncol= 0;
			
			//declaring and initializing nrow and ncol outside if condition
			//scope of variable limited to condititon if it is initialised inside it
			
			if(col!=board[0].length-1) {
				ncol=col+1;
				nrow=row;
			}
			
			else {
				ncol=0;
				nrow=row+1;
			}
			
		    //Traversing array
			if(board[row][col]!='.') {
				
				if(solveSudoku(board, nrow, ncol)) { 
					//Going deeper and deeper, when base case is reached
					//i.e., all the cells of the array have been traversed and filled
					//up concurring w/ the rules of sudoku
					//true value will be returned =>
					//sudoku solution has been found
					//so, true will keep on being returned to upper levels
					//and we will also return true to the main function 
					return true;
					
				}
			}
			
			else {
				
				//fill up the numbers
				
				for(int i=1; i<=9; i++) {
					
					if(isValid(board, row, col, i)) {
						
						board[row][col]=(char)(i+'0');
						
						if(solveSudoku(board, nrow, ncol)) {
							
							//function called to move onto next cell
							//Going deeper and deeper, when base case is reached
							//i.e., all the cells of the array have been traversed and filled
							//up concurring w/ the rules of sudoku
							//true value will be returned =>
							//sudoku solution has been found
							//so, true will keep on being returned to upper levels
							//and we will also return true to the main function 
							return true;
							
						}
						else {
							
							//when going down to deeper levels, if 
							//isValid returns true, resp i is stored at the resp cell.
							//that i will be stored at the resp cell
							//and solveSudoku is called and we go down a level deeper
							//i.e., onto the next cell. If char at this cell is not already a 
							//hard coded number, then we enter for loop. for i=0 to 9
							//if isValid returns a false value for each i =>
							//control will go out of the for loop and return a false value =>
							//it was wrong of us to store the number which we did at the 
							//previous cell
							
							//Hence, backtrack : we go one level back up to:
							
							//board[row][col]=(char)(i+'0');
							
							//if(solveSudoku(board, nrow, ncol)) {
							//where solveSudoku was called and since this if condition 
							//has become false, we directly enter else condition
							//where we store '.' at the place of wrongly stored number
							//and move onto the next iteration (next i) for the same level
							//and check if it is valid to store further on i's at the resp
							//cells and the process repeats..
							board[row][col]='.';
						}
					}
					
				}
			}
			return false;//when no solution is found for a particular cell
			             // or for the sudoku altogether
		}
		
		static char board[][]=
			    {{'5','3','.','.','7','.','.','.','.'},
				 {'6','.','.','1','9','5','.','.','.'},
				 {'.','9','8','.','.','.','.','6','.'},
				 {'8','.','.','.','6','.','.','.','3'},
				 {'4','.','.','8','.','3','.','.','1'},
				 {'7','.','.','.','2','.','.','.','6'},
				 {'.','6','.','.','.','.','2','8','.'},
				 {'.','.','.','4','1','9','.','.','5'},
				 {'.','.','.','.','8','.','.','7','9'}};
		
		public static void main5(String args[]) {
			
			solveSudoku(board ,0 ,0);
			
			for(int i=0; i< board.length; i++) {
				
				for(int j=0; j<board[0].length; j++) {
			
					System.out.print(board[i][j]+" ");
				}
				System.out.println();
			}
		}
}


