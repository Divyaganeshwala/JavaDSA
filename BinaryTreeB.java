package apnacollege;
import java.util.*;
/*
public class BinaryTreeB{
	
	static class Node{
		
		int data;
		Node left;
		Node right;
		
		public Node(int data) {
			this.data= data;
			this.left= null;
			this.right= null;
			
		}
	}
}	
/*	public static String inOrder(Node root) {
		
		if(root== null) {
			return "";
			
		}
		
		String s= "(";
		s= s+ inOrder(root.left);
		s= s+ root.data;
		s= s+ inOrder(root.right);
		s= s+ ")";
		

		System.out.println(s);
		
		//Can't write map.get(s)> 1 => the subtree would be printed
		//for every time it is repeated
		if(map.get(s)!= null && map.get(s)== 1) {
			System.out.print("Root- "+ root.data+ ", ");
			System.out.println("RepeatedSubtree- "+ s);
		}
		
		if(map.containsKey(s)) {
			map.put(s, map.get(s)+1);
		}else {
			map.put(s, 1);
		}
	    
		return s;
	}
	
	static HashMap<String, Integer> map= new HashMap<>();
	
	public static void printDuplicate(Node root) {
	   
		inOrder(root);
	}
	public static void main(String[] args) {
		
		/*         1
		 *        / \
		 *       4   3
		 *      /   / \
		 *     3   4   3
		 *        /      
		 *       3        
		 *
		Node root= new Node(1);
		root.left= new Node(4);
		root.right= new Node(3);
		root.left.left= new Node(3);
		//root.left.right= new Node(5);
		root.right.left= new Node(4);
		root.right.right= new Node(3);
		root.right.left.left= new Node(3);
		
		printDuplicate(root);
	}

	static int max= Integer.MIN_VALUE;
	
	public static int maxPathSum(Node root) {
		
		if(root== null) {
			return 0;
			
		}
		
		int leftSum= maxPathSum(root.left);
		int rightSum= maxPathSum(root.right);
		
		int totalPathSum= leftSum+ root.data+ rightSum;
		int leftPathSum= leftSum+ root.data;
		int rightPathSum= root.data+ rightSum;
		
		int result= Math.max(totalPathSum, Math.max(leftPathSum, rightPathSum));
		max= Math.max(max, result);
		
		return result;
	}
	
	public static void main(String[] args) {
		
		Node root= new Node(-10);
		root.left= new Node(9);
		root.right= new Node(20);
		root.right.left= new Node(15);
		root.right.right= new Node(7);
		
		maxPathSum(root);
		System.out.println(max);
		
	}
*/
	

