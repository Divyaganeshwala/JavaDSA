
package apnacollege;
/*
import java.util.*;
public class Priority {

	public static int slotsFillTime(int k, int n, int arr[]) {
		
		boolean isFilled[]= new boolean[n+1];
		Queue<Integer> q= new LinkedList<>();
		
		//ENTER ALREADY FILLED SLOTS
		for(int i=0; i< arr.length; i++) {
			int val= arr[i];
			
			isFilled[val]= true;
			q.add(val);
		}
		
		int time= 0;
		
		while(!q.isEmpty()) {
			
			int Qsize= q.size();
			for(int i=0; i< Qsize; i++) {
				
				int currSlot= q.remove();
				int prevSlot= currSlot- 1;
				int nextSlot= currSlot+ 1;
				
				//prev slot not filled
				if(prevSlot >= 1 && !isFilled[prevSlot]) {
					
					q.add(prevSlot);
					isFilled[prevSlot]= true;
				}
				if(nextSlot <=n && !isFilled[nextSlot]) {
					
					q.add(nextSlot);
					isFilled[nextSlot]= true;
				}
			}
			System.out.println(q);
			time++;
		}
		
		//one extra unit time to completely empty the Queue
		return time- 1;
	}
	public static void main(String[] args) {
		
		int k= 2;
		int n= 6;
		int[] arr= {2, 6};
		
		System.out.println(slotsFillTime(k, n, arr));
	}
}
*/
/*
import java.util.*;
public class Priority{
	
	static class Node implements Comparable<Node>{
		
		int data;
		Node next;
		public Node(int data) {
			this.data= data;
			this.next= null;
		}
		
		public int compareTo(Node n2) {
			return this.data- n2.data;
		}
	}
	
	public static void printLL(Node head) {
		
		Node currNode= head;
		while(currNode!= null) {
			System.out.print(currNode.data+"->");
            currNode= currNode.next;		
		}
		System.out.println("null");
		
	}
	public static void mergeKLL(Node heads[]) {
		
		PriorityQueue<Node> pq= new PriorityQueue<>();
		
		for(int i=0; i< heads.length; i++) {
			
			Node currNode= heads[i];
			while(currNode!= null) {
			
				pq.add(currNode);
				currNode= currNode.next;
			}
		}
		
		Node head= pq.peek();
		Node newNode= pq.remove();
		
		while(newNode!= null) {
			
			newNode.next= pq.peek();
			
			//if condition needed: because 
			//pq.remove cannot return null
			if(newNode.next== null) {
				break;
			}
			
			//pq.remove cannot return null
			newNode= pq.remove();
		}
		
		printLL(head);
	}
	public static void main(String[] args) {
		
		Node head1= new Node(1);
		head1.next= new Node(3);
		head1.next.next= new Node(7);
		
		Node head2= new Node(2);
		head2.next= new Node(4);
		head2.next.next= new Node(8);
		
		Node head3= new Node(9);
		head3.next= new Node(10);
		head3.next.next= new Node(11);
		
		Node[] heads= {head1, head2, head3};
		
		mergeKLL(heads);
	}
}

/*
import java.util.*;
public class Priority{
	
	static class Cell implements Comparable<Cell>{
		
		int i;
		int j;
		int costVal;
		boolean visited;
		
		public Cell(int i, int j, int costVal) {
			this.i= i;
			this.j= j;
			this.costVal= costVal;
		}
		
		public int compareTo(Cell c2) {
			return this.costVal- c2.costVal;
		}
	}
	
	static int cost= 0;
	public static void minCost(int grid[][]) {
		
		PriorityQueue<Cell> pq= new PriorityQueue<>();
		
		//2D Array of cells
		Cell[][] gridCell= new Cell[grid.length][grid[0].length];
		
		for(int i=0; i< grid.length; i++) {
			for(int j=0; j< grid[0].length; j++) {
				
				gridCell[i][j]= new Cell(i, j, grid[i][j]);
			}
		}
		
		Cell currCell= gridCell[0][0];
		currCell.visited= true;
		cost+= gridCell[0][0].costVal;
		
		int row=0;
		int col=0;
		
		Cell endCell= gridCell[gridCell.length-1][gridCell[0].length-1];
		
		while(currCell!= endCell) {
			
			//moveLeft
			if (col-1 >= 0){
				Cell leftCell= gridCell[row][col-1] ;
				
				if(!leftCell.visited) {
					pq.add(leftCell);
				}
			}
			
			//moveRight
			if(col+1 < gridCell[0].length) {
				Cell rightCell= gridCell[row][col+ 1];
				
				if(!rightCell.visited) {
					pq.add(rightCell);
				}
			}
			
			//moveDown
			if(row+1 < gridCell.length) {
				Cell downCell= gridCell[row+1][col];
				if(!downCell.visited) {
					pq.add(downCell);
				}
			}
			
			//moveUp
			if(row-1 >= 0) {
				Cell upCell= gridCell[row-1][col];
				
				if(!upCell.visited) {
					pq.add(upCell);
				}
			}
			
			currCell= pq.remove();
			currCell.visited= true;
			
			cost+= currCell.costVal;
			
			row= currCell.i;
			col= currCell.j;
		}
		
		System.out.println(cost);
	}
	
	public static void main(String[] args) {
		
		int grid[][]={ { 31, 100, 65, 12, 18 },
			{ 10, 13, 47, 157, 6 },
			{ 100, 113, 174, 11, 33 },
			{ 88, 124, 41, 20, 140 },
			{ 99, 32, 111, 40, 20 } };
		
		minCost(grid);
	}
}

*/
import java.util.*;
public class Priority{
	
	public static int halfSumArr(int[] arr) {
		
		double sum= 0;
		PriorityQueue<Double> pq= new PriorityQueue<>(Collections.reverseOrder());
		
		//Store arr[i] in pq
		//Calculate sum
		for(int i= 0; i< arr.length; i++) {
			
			pq.add((double)arr[i]);
			sum+= (double) arr[i];
		}
		
		double halfSum= sum/2;
		int operations= 0;
		
		while(sum> halfSum) {
			
			double element= pq.remove();
			sum-=element;
			
			element/= 2;
			
			sum+= element;
			pq.add(element);
			
			operations++;

		}
		
		return operations;
	}
	public static void main(String[] args) {
		
		int[] arr= {5, 19, 8, 1};
		System.out.println( halfSumArr(arr));
	}
}	
	