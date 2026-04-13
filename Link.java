package apnacollege;
import java.util.*;
/*package apnacollege;
 * 
import java.util.*;

public class LinkedList {
	
	public static class Node{
		
		int data;
		Node next;
		
		public Node(int data) {
			this.data= data;
			this.next= null;
		}
	}
	
	public static Node head;
	public static Node tail;
	public static int size;
	
	//No need for the method to be static 
	//We'll access the method using LL object
	public void addFirst(int data) {
		
		//step1: create new node
		Node newNode= new Node(data);
		size++;
		
		//if LL is a null LL
		if(head== null) {
			
			head= tail= newNode;
			return;
		}
		
		//step2: newNode's next refers to head
		newNode.next= head;
		
		//step3: head= newNode
		head= newNode;
	}
	
	public void addLast(int data) {
		
		//step1: create new node (newNode)
		Node newNode= new Node(data);
		size++;
		
		//BASE CASE: if LL is a null LL
		if(head== null) {
			
			head= tail= newNode;
			return;
		}
		
		//step2: tail's next refers to newNode
		tail.next= newNode;
		
		//step3: tail= newNode
		tail= newNode;
	}
	
	public void print() {
		
		Node temp= head;
		
		while(temp!= null) {
			
			System.out.print(temp.data+"->");
			temp= temp.next;
		}
		System.out.println("null");
	}
	
	public void add(int idx, int data) {
		
		if(idx== 0) {
			addFirst(data);
			return;
		}
		
		//create a new node
		Node newNode= new Node(data);
		size++;
		
	    Node temp= head;
	    int i= 0;
	    
	    while(i< idx-1) {
	    	
	    	temp= temp.next;
	    	i++;
	    }
	    
	    //i= idx-1 => temp-> previous
	    newNode.next= temp.next;
	    temp.next= newNode;
	    
	}
	
	public int removeFirst() {
		
		if(size==0) {
			System.out.println("LL is empty");
			return Integer.MIN_VALUE;
		}
		else if(size==1) {
			
			int val= head.data;
			head= tail= null;
			size=0;
			return val;
		}
		int val= head.data;
		head= head.next;
		size--;
		return val;
	}
	
	public int removeLast(){
		
		if(size== 0) {
			
			System.out.println("LL is empty");
			return Integer.MIN_VALUE;
		}
		else if(size== 1) {
			
			int value= head.data;
			head= tail= null;
			size=0;
			return value;
		}
		
		Node prev= head;
		for(int i=0; i< size-2; i++) {
			prev= prev.next;
		}
		//prev= 2nd last node
		
		int val= prev.next.data; //OR int val= tail.data;
		prev.next= null;
		tail= prev;
		size--;
		return val;
	}
	
	public int itrSearch(int key) {
		
		Node temp= head;
		int i=0;
		
		while(temp!= null) {
			
			//Key found
			if(temp.data== key) {
				return i;
			}
			
			temp= temp.next;
			i++;
		}
		
		//Key not found
		return -1;
	}
	
	public int helper(int key, Node head, int idx) {
		
		if(head== null) {
			return -1;
		}
		
		if(head.data== key) {
			return idx;
		}
		
		return helper(key, head.next, idx+1);
		
		
	}
	public int recSearch(int key) {
		
		return helper(key, head, 0);
	}
	
	public void reverse() {
		
		Node prev= null;
		Node curr= tail= head;
		Node next;
		
		while( curr!= null) {
			
			next= curr.next;
			
			//REVERSE
			curr.next= prev;
			
			prev= curr;
			curr= next;
		}
		
		head= prev;
	}
	
	public void deleteNthfromEnd(int n) {
		
		//calculate llsize
		int llsize=0;
		Node temp= head;
		
		while(temp!= null) {
			
			temp= temp.next;
			llsize++;
		}
		
		if(n== llsize) {
			//removeFirst
			head= head.next;
			return;
		}
		
		int prevPos= size-n;
		Node prev= head;
		int i=1;
		
		while(i< prevPos) {
			
			prev= prev.next;
			i++;
		}
		
		//prev= prev
		//i= prevPos
		
		prev.next= prev.next.next;
		return;
	}
	
	public void llArrayList() {
		
		ArrayList<Integer> arrl= new ArrayList<>();
		
		Node temp= head;
		
		while(temp!= null) {
			
			arrl.add(temp.data);
			temp= temp.next;
		}
		System.out.println(arrl);
		
		int n= arrl.size();
		int mid= n/2;
		
		for(int i=0; i< mid; i++) {
			
			if(arrl.get(i)!= arrl.get(n-1-i)) {
				System.out.println("Not a pallindrome");
				return;
			}
			else if(i== arrl.get(n-1)) {
				System.out.println("Pallindrome");
				return;
			}
		}
		
	}
	
	public Node findMid() {
		
		//slow- fast
		
		Node slow= head;
		Node fast= head;
		
		while(fast!=null && fast.next!= null) {
			slow=slow.next;
			fast= fast.next.next;
			
		}
		
		Node mid= slow;
		return mid;
	}
	
	public boolean pallindrome() {
		
		//BASE CASE
		if(head== null || head.next== null) {
			return true;
		}
		
		//REVERSE 2ND HALF
		
		Node prev= null;
		Node curr= findMid();
		
		while(curr.next!= null) {
			
			Node next= curr.next;
			
			//REVERSE
			curr= prev;
			
			prev= curr;
			curr= next;
		}
		
		//traverse and check if equal
		Node right= curr;
		Node left= head;
		while(right != null) {
			
			if(right.data!= left.data) {
				
				return false;
			}
			
			right= right.next;
			left= left.next;
			
		}
		return true;
	}
	
	public static boolean isCycle() {
		
		Node slow= head;
		Node fast= head;
		
		while( fast!= null && fast.next!= null){
			
			slow= slow.next;
			fast= fast.next.next;
			
			if(slow== fast) {
				//CYCLE EXISTS
				return true;
			}
		}
		
		return false;
	}
	
	public static void removeCycle() {
		
		//DETECT CYCLE
		Node slow= head;
		Node fast= head;
		
		boolean cycle= false;
		
		while(fast != null && fast.next != null) {
			
			slow= slow.next;
			fast= fast.next.next;
			
			if(slow== fast) {
				cycle= true;
				break;
			}
		}
		
		if(cycle== false) {
			//loop does not exist
			return;
		}
		
		//FIND LAST NODE
		slow = head;
		Node prev= null;
		
		while(slow!= fast) {
			
			prev= fast;
			slow= slow.next;
			fast= fast.next;
			
		}
	
		prev.next= null;
	}
	
	public static void main(String[] args) {
		
		LinkedList ll= new LinkedList();
		head= new Node(1);
		Node temp= new Node(2);
		head.next= temp;
		temp.next= new Node(3);
		temp.next.next= new Node(4);
		temp.next.next.next= new Node(5);
		
		temp.next.next.next.next= temp;
		
		//ll.print();
		System.out.println(isCycle());
		removeCycle();
		ll.print();
		
	}

}*/

/*import java.util.LinkedList;
//import java.util.*;

public class Link{
	
	public static void main(String[] args) {
		
		//create
		LinkedList<Integer> ll= new LinkedList<>();
		
		//add
		ll.addLast(1);
		ll.addLast(2);
		ll.addFirst(0);
		
		System.out.println(ll);
		
		ll.removeLast();
		ll.removeFirst();
		System.out.println(ll);
	}
}*/

/*public class Link{
	
	public static class Node{
		
		int data;
		Node next;
		Node prev;
		
		public Node(int data) {
			
			this.data= data;
			this.next= null;
			this.prev= null;
		}
	}
	
	public static Node head;
	public static Node tail;
	public static int size;
	
	public void print() {
		
		Node temp= head;
		
		System.out.println();
		System.out.print("null->");
		while(temp!= null) {
			System.out.print(temp.data+"<->");
			temp=temp.next;
		}
		System.out.print("null");
		
	}
	
	public void addFirst(int data) {
		
		//create new node
		Node newNode= new Node(data);
		size++;
		
		if(head==null) {
			head=tail= newNode;
			return;
		}
		
		head.prev= newNode;
		newNode.next= head;
		head= newNode;
	}
	
	public int removeFirst() {
		
		if(head== null) {
			return Integer.MIN_VALUE;
		}
		
		if(head.next== null) {
			int val= head.data;
			size=0;
			head= tail= null;
			return val;
		}
		
		int val= head.data;
		head= head.next;
		head.prev= null;
		size--;
		return val;
		
	}
	
	public void addLast(int data) {
		
		Node newNode= new Node(data);
		size++;
		
		if(head== null) {
			head= tail= newNode;
		}
		
		
		tail.next= newNode;
		newNode.prev= tail;
		tail= newNode;
	}
	
	public int removeLast() {
		
		if(head== null) {
			
			return Integer.MIN_VALUE;
		}
		
		if(size==1) {
			int val= head.data;
			size--;
			head= tail= null;
			return val;
		}
		
		int val= tail.data;
		tail= tail.prev;
		tail.next= null;
		size--;
		return val;
	}
	
	public static void main(String args[]) {
		
		Link dll= new Link();
		dll.addLast(1);
		dll.addLast(2);
		dll.addLast(3);
		dll.addLast(4);
		dll.addLast(5);
		dll.addFirst(0);
		
		dll.print();
		
		dll.removeFirst();
		dll.removeLast();
		
		dll.print();
	}
	
}*/
/*public class Link{
	
	public static class Node{
		
		int data;
		Node next;
		
		public Node(int data) {
			
			this.data= data;
			this.next= null;
		}
	}
	
	public static Node last;
	public static int size;
	
	public void addToEmpty(int data) {
		
		if(last== null) {
			
			Node newNode= new Node(data);
			size++;
			last= newNode;
			last.next= last;
			
		}
		else {
			System.out.println("LL is not empty");
		}
		
	}
	
	public void addEnd(int data) {
		
		if(last== null) {
			addToEmpty(data);
			return;
		}

		Node newNode= new Node(data); 
		size++;	
			
		newNode.next= last.next;
		last.next= newNode;
		last= newNode;
		
	}
	
	public void addFront(int data) {
		
		if(last== null) {
			addToEmpty(data);
			return;
		}
		
		Node newNode= new Node(data);
		size++;
			
		newNode.next= last.next;
		last.next= newNode;
		
	}
	
	public void addAfter(int key, int data) {
		
		if(last== null) {
			System.out.println("LL is empty");
			return;
		}
		
		//traverse LL
		Node temp= last;
		Node endNode= last;
		Node newNode= new Node(data);
		size++;
		
		
		while(temp.next!= endNode) {
			
			if(temp.data== key) {
			
				newNode.next= temp.next;
				temp.next= newNode;
				
				if(temp==last) {
					last= newNode;
				}
				
				return;
			}
			
			temp= temp.next;
		}
		System.out.println("The given key does not exist in LL");
	}
	
	public void deleteNode(int data) {
		
		if(last== null) {
			System.out.println("LL is empty");
			return;
		}
		Node temp= null;
		
		Node prev= last;
		Node curr= last.next;
		Node next;
		
		while(temp!= last) {
			
			
			next= curr.next;
			
			if(curr.data== data) {
				
				prev.next=curr.next;
				curr.next= null;
				
				if(curr== last) {
					last= prev;
					
				}
				size--;
				return;
			}
			
			curr= next;
			temp= prev= curr;
		}
		System.out.println("The key does not exist in LL");
	}
	
	public void print() {
		
		Node temp= null;
		Node prev= last;
		Node curr= prev.next;
		
		while(temp!= last) {
			
			System.out.print(curr.data+"<->");
			
			temp=prev= curr;
			curr= prev.next;
		}
		System.out.print(prev.next.data);
		System.out.println();
	}
	
	public static void main(String args[]) {
		
		Link ll= new Link();
		
		ll.addToEmpty(1);
		ll.print();
		
		ll.addEnd(2);
		ll.print();
		
		ll.addFront(0);
		ll.print();
		
		ll.addAfter(2, 3);
		ll.print();
		
		ll.addEnd(4);
		ll.print();
		
		ll.deleteNode(0);
		ll.print();
		
		System.out.println(size);
	}
}*/
/*public class Link{
	
	public static class Node{
		
		int data;
		Node next;
		
		public Node(int data) {
			this.data= data;
			this.next= null;
		}
	}
	
	public static Node head;
	public static Node tail;
	
	public Node getIntersection(Node head1, Node head2) {
		
		
		while(head1!=null) {
			
			Node temp= head2;

			while(temp!= null) {
				
				if(temp== head1) { 
					
					return head1;
				}
				
				temp= temp.next;
			}
			head1= head1.next;	
		}
		return null;
		
	}
	public static void main(String args[]) {
		
		Link ll= new Link();
		
		Node head1= new Node(1) ;
		head1.next= new Node(2);
		head1.next.next= new Node(3);
		head1.next.next.next= new Node(4);
		head1.next.next.next.next= new Node(6);
		head1.next.next.next.next.next= new Node(7);
		
		Node head2= new Node(4);
		head2.next= new Node(5);
		head2.next.next= head1.next.next.next.next;
		
		System.out.println(ll.getIntersection(head1, head2).data);
		
		
	}
	
}*/

/*public class Link{
	
	public static class Node{
		
		int data;
		Node next;
		
		public Node(int data) {
			this.data= data;
			this.next= null;
			
		}
	}
	public static Node head;
	public static Node tail;
	
	public void deleteNodes(int m, int n) {
		
		if(head==null || head.next== null) {
			System.out.println("null");
		}
		
		Node temp= head;
		
		for(int i=1; i<m; i++) {
			temp= temp.next;
			
		}
		//temp= mth node
		
		//Store value of temp.next in Node next
		Node next= temp.next;
		
		//delete n nodes after mth node
		for(int i=1; i<n; i++) {
			next=next.next;
			
		}
		//next= (m+n)th element
		
		temp.next= next.next;
	}
	
	public void print() {
		
		Node temp= head;
		
		while(temp!= null) {
			
			System.out.print(temp.data+"->");
			temp= temp.next;
		}
		System.out.println("null");
	}
	
	public static void main(String[] args) {
		
		Link ll= new Link();
		
		head= new Node(1);
		head.next= new Node(2);
		head.next.next= new Node(3);
		head.next.next.next= new Node(4);
		head.next.next.next.next= new Node(5);
		
		ll.print();
		
		//After 2 nodes, delete 2 nodes
		ll.deleteNodes(2,2);
		
		ll.print();
	}
}*/
/*
public class Link{
	
	public static class Node{
		
		int data;
		Node next;
		
		public Node(int data) {
			
			this.data= data;
			this.next= null;
		}
	}
	public static Node head;
	public static Node tail;
	
	public void swap(int m, int n) {
		
		//Locate mth Node
		Node mNode= head;
		
		for(int i=1; i<m-1; i++) {
			mNode= mNode.next;
			
		}
		//mNode= (m-1)th Node
		Node mPrev= mNode;
		Node mCurr= mNode.next;
		Node mNext= mNode.next.next;
		
		//Locate nth Node
		Node nNode= head;
		
		for(int i=1; i<n-1; i++) {
			nNode= nNode.next;
		}
		//nNode= (n-1)th Node
		Node nPrev= nNode;
		Node nCurr= nNode.next;
		Node nNext= nNode.next.next;
		
		mPrev.next= nCurr;
		nCurr.next= mNext;
		
		nPrev.next= mCurr;
		mCurr.next= nNext;
	}
	
	public void print() {
		
		Node temp= head;
		
		while(temp!= null) {
			System.out.print( temp.data+"->");
			temp=temp.next;
		}
		System.out.println("null");
	}
	
	public static void main(String[] args) {
		
		Link ll= new Link();
		
		head= new Node(1);
		head.next= new Node(2);
		head.next.next= new Node(3);
		head.next.next.next= new Node(4);
		head.next.next.next.next= new Node(5);
		
		ll.print();
		ll.swap(2, 5);
		ll.print();
	}
	
}*/

public class Link{
	
	public static class Node{
		
		int data;
		Node next;
		public Node(int data) {
			
			this.data= data;
			this.next= null;
		}
	}
	
	public static Node head;
	public static Node tail;
	
	public void evenOdd() {
		
		Node temp= head;
		Node preve= null;
		Node curre= null;
		Node prevo= null;
		Node curro= null;
		Node heado= null;
		
		while(temp!=null) {
			
			if(temp.data%2==0) {
			    if(preve== null) {
				
				    preve= temp;
				    head= preve;
			    }
			    else{
			    	
			        curre= temp;
			        preve.next= curre;
			        preve= curre;
			    }
			}
			else {
			    if(prevo== null) {
				
				    prevo= temp;
				    heado= prevo;
			    }
			    else{
			        curro= temp;
			        prevo.next= curro;
			        prevo= curro;
			    }
		    }
			temp= temp.next;
		}	
		preve.next= heado;
	}
	
	public void print() {
		
		Node temp= head;
		while(temp!= null) {
			
			System.out.print(temp.data+"->");
			temp= temp.next;
		}
		System.out.println("null");
	}
	
	public static void main(String[] args) {
		
		Link ll= new Link();
		
		head= new Node(1);
		head.next= new Node(2);
		head.next.next= new Node(3);
		head.next.next.next= new Node(4);
		head.next.next.next.next= new Node(5);
		
		ll.print();
		ll.evenOdd();
	    ll.print();
	}
}