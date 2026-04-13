package apnacollege;
import java.util.*;
/*public class QueueB {

	public static class Queue{
		
		static Stack<Integer> s1= new Stack<>();
		static Stack<Integer> s2= new Stack<>();
		
		public static boolean isEmpty() {
			return s1.isEmpty() && s2.isEmpty();
		}
		
		public static void add(int data) {
			s1.push(data);
			
		}
		
		public static int remove() {
			
			//BASE CASE
			if(isEmpty()) {
				return -1;
			}
			
			while(!s1.isEmpty()) {
				s2.push(s1.pop());
			}
			
			return s2.pop();
		}
		
		public static int peek() {
			
			//BASE CASE
			if(isEmpty()) {
				return -1;
			}

			
			while(!s1.isEmpty()) {
				s2.push(s1.pop());
				
			}
			return s2.peek();
		}
		
	}
	public static void main(String[] args) {
		
		Queue q= new Queue();
		
		q.add(1);
		q.add(2);
		q.add(3);
		q.add(4);
		q.add(5);
		
		while(!q.isEmpty()) {
			
			System.out.println(q.peek());
			q.remove();
		}
	}
}

public class QueueB{
	
	public static class Queue{ 
		
		static Stack<Integer> input= new Stack<>();
		static Stack<Integer> output= new Stack<>();
		
		public static boolean isEmpty() {
			
			return input.isEmpty() && output.isEmpty();
		}
		
		public static void add(int data) {//-O(1)
			
			input.push(data);
		}
		
		public static int remove() { //-O(n)
			
			if(input.isEmpty() && output.isEmpty()) {
				System.out.println("Queue is empty");
				return -1;
			}
			
			else if(!input.isEmpty()) {
				
				while(!input.isEmpty()) {
					//Shift elements to output
					output.push(input.pop());
				}
			}
			
			return output.pop();
		}
		
		public static int peek() { //-O(n)
			
			if(input.isEmpty() && output.isEmpty()) {
				System.out.println("Queue is empty");
				return -1;
			}
			
			else if(!input.isEmpty()) {
				
				while(!input.isEmpty()) {
					//Shift elements to output
					output.push(input.pop());
				}
			}
			return output.peek();
		}
	}
	
	public static void main(String[] args) {
		
		Queue q= new Queue();
		
		q.add(1);
		q.add(2);
		q.add(3);
		q.add(4);
		q.add(5);
		
		while(!q.isEmpty()) {
			
			System.out.println(q.peek());
			q.remove();
		}
	}
}

public class QueueB{
	
	//BUILDING STACKS FROM QUEUE
	public static class StackB{
		
		static Queue<Integer> input= new LinkedList<>();
		static Queue<Integer> output= new LinkedList<>();
		
		public static boolean isEmpty() {
			 return output.isEmpty();
			 //every element that is pushed is automatically transferred to output
			 //#t.c. push() -> O(n)
		}
		
		public static void push(int data) {//-> O(n)
			input.add(data);
			
			while(!output.isEmpty()) {
				input.add(output.remove());
			}
			
			while(!input.isEmpty()) {
				output.add(input.remove());
			}
		}
		
		public static int pop() {//-> O(1)
			while(isEmpty()) {
				System.out.println("Empty stack");
				return -1;
			}
			
			return output.remove();
		}
		
		public static int peek() {//-> O(1)
			
			while(isEmpty()) {
				System.out.println("Empty stack");
				return -1;
			}
			return output.peek();
		}
	}
	
	public static void main(String[] args) {
		
		StackB s= new StackB();
		s.push(1);
		s.push(2);
		s.push(3);
		s.push(4);
		s.push(5);
		
		while(!s.isEmpty()) {
			
			System.out.println(s.peek());
			s.pop();
		}
	}
}

public class QueueB{
	
	public static class StackB{
		
		static Queue<Integer> input= new LinkedList<>();
		static Queue<Integer> output= new LinkedList<>();
		
		public static boolean isEmpty() {
			return input.isEmpty() && output.isEmpty();
		}
		
		public static void push(int data) {//->O(1)
			
			input.add(data);
			
		}
		
		public static int pop() {//-> O (n)
			
			while(isEmpty()) {
				System.out.println("Empty stack");
				return -1;
			}
			
		    int top=-1;
		    
			while(!input.isEmpty()) {
				
				top= input.remove();
				if(input.isEmpty()) {
					break;
				}
				
				//TRANSFER (N-1)ELEMENTS FROM I/P TO O/P
				output.add(top);
			}
			
			//TRANSFER ELEMENTS FROM O/P TO I/P
			while(!output.isEmpty()) {
				input.add(output.remove());
			}
			
			return top;
			
		}
		
		public static int peek() {//-> O (n)
			
			while(isEmpty()) {
				System.out.println("Empty stack");
				return -1;
			}
			
		    int top=-1;
		    
			while(!input.isEmpty()) {
				
				top= input.remove();
				
				//TRANSFER ELEMENTS FROM I/P TO O/P
				output.add(top);
			}
			
			//TRANSFER ELEMENTS FROM O/P TO I/P
			while(!output.isEmpty()) {
				input.add(output.remove());
			}
			
			return top;
			
		}
	}
	public static void main(String[] args) {
		
		StackB s= new StackB();
		
		s.push(1);
		s.push(2);
		s.push(3);
		s.push(4);
		s.push(5);
		
		while(!s.isEmpty()) {
			
			System.out.println(s.peek());
			s.pop();
		}
	}
}

public class QueueB{
	
	public static void printBinary(int n) {

		Stack<Integer> s= new Stack<>();
		
		int count =1;
		int i=1;
		
		while(i<= n) {
			
			do {
			    s.push(i%2);
			    i=i/2;
			   
			}while(i!= 0);
			
			while(!s.isEmpty()) {
				
				System.out.print(s.pop());
			}
			
			count++;
			i= count;
			System.out.println();
		}
	}
	public static void main(String[] args) {
		
		int n= 5;
		printBinary(n);
	}
}

public class QueueB{
	
	public static void printBinary(int n) {
		
		int count=1;
		int i= count;
		while(i<= n) {

			Deque<Integer> dq= new LinkedList<>();
			
			do {
				dq.addFirst(i%2);
				i=i/2;
			}while(i!= 0);
			
			count++;
			i= count;
			
			while(!dq.isEmpty()) {
				System.out.print(dq.removeFirst());
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		
		printBinary(5);
	}
}

public class QueueB{
	
	public static void printBinary(int n) {
		
		Queue<String> q= new LinkedList<>();
		q.add("1");
		
		while(n-- >0) {
			
			String str1= q.peek();
			System.out.println(str1);
			String str2= str1;
			
			q.remove();
			
			q.add(str1+ "0");
			q.add(str2+ "1");
		}
		
	}
	public static void main(String[] args) {
		
		printBinary(5);
	}
}

public class QueueB{
	
	public static void reverseSomeQ(Queue<Integer> q, int k) {
		
		Stack<Integer> sAux= new Stack<>();
		Queue<Integer> qAux= new LinkedList<>();
		
		int count=0;
		while(count< k) {
			sAux.push(q.remove());
			count++;
		}
		
		while(!q.isEmpty()) {
			qAux.add(q.remove());
		}
		
		while(!sAux.isEmpty()) {
			q.add(sAux.pop());
		}
		
		while(!qAux.isEmpty()) {
			q.add(qAux.remove());
		}
		
	}
	
	public static void main(String[] args) {
		
		Queue<Integer> q= new LinkedList<>();
		
		q.add(1);
		q.add(2);
		q.add(3);
		q.add(4);
		q.add(5);
		q.add(6);
		q.add(7);
		q.add(8);
		q.add(9);
		q.add(10);
		
		int k=4;
		reverseSomeQ(q, k);
		
		System.out.println(q);
	}
}*/

public class QueueB{
	
	public static void maxOfSubArray(int[] arr, int k) {
		
		Queue<Integer> q= new LinkedList<>();
		
		for(int i=0; i< arr.length; i++) {
			int max= Integer.MIN_VALUE;
			
			//INITIALISE QUEUE q
			if(q.size()==0) {
				while(q.size()< k) {
					q.add(arr[i++]); 
				    
				}
				//i=k -> i--, so that as to not miss an element from the array
				i--;
			}
			else {
				q.add(arr[i]);
			}
			
			//max=Math.max(max, q.peek());
			
			int count=0;
			while(count< k) {
				//rotate elements of Queue q. Bring each element at peek.
				q.add(q.remove());
				max=Math.max(max, q.peek());
				count++;
			}
			System.out.print(max+" ");
		
			q.remove();
			
		}
	}
	public static void main(String[] args) {
		
		int[] arr= {1, 2, 3, 1, 4, 5, 2, 3, 6};
		
		maxOfSubArray(arr, 3);
	}
}