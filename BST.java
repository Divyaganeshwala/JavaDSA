package apnacollege;
import java.util.*;

public class BST {

	
	static class Node{
		
		int data;
		Node left;
		Node right;
		public Node(int data) {
			this.data= data;
			left= null;
			right= null;
			
		}
	}
/*
	public static void preOrder(Node root) {
		
		if(root== null) {
			return;
		}
		
		System.out.print(root.data+" ");
		preOrder(root.left);
		preOrder(root.right);
	}
	

	static class Info{
		
		boolean isBST;
		int size;
		int min;
		int max;
		
		public Info(boolean isBST, int size, int min, int max) {
			this.isBST= isBST;
			this.size= size;
			this.min=min;
			this.max= max;
			
		}
	}
	
	static Node rootBST= null;
	static int maxSizeBST= 0;
	
	public static Info largestBST(Node root) {
		
		if(root== null) {
			return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
		}
		
		//RELATE TO postOrder
		Info leftInfo= largestBST(root.left);
		Info rightInfo= largestBST(root.right);
		
		//postOrder's "post" properties update
		int size= leftInfo.size+ rightInfo.size+ 1;
		int min= Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
		int max= Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));
		
		
		if(root.data<= leftInfo.max || root.data>= rightInfo.min) {
			return new Info(false, size, min, max);
		}
		
		if(leftInfo.isBST && rightInfo.isBST) {
			
			rootBST= root;
			maxSizeBST= Math.max(maxSizeBST, size);
			
			return new Info(true, size, min, max);
		}
		
		return new Info(false, size, min, max);
	}
	
	public static void main(String[] args) {
		
		/*        50
		 *       /  \
		 *     30    60
		 *    / \    / \ 
		 *   5  20  45 70
		 *             / \
		 *            65 80
		 *
		
		Node root= new Node(50);
		root.left= new Node(30);
		root.left.left= new Node(5);
		root.left.right= new Node(20);
		root.right= new Node(60);
		root.right.left= new Node(45);
		root.right.right= new Node(70);
		root.right.right.left= new Node(65);
		root.right.right.right= new Node(80);
		
		largestBST(root);
		System.out.println("Size of largest BST = "+maxSizeBST);
		preOrder(rootBST);
	}

	static int sum= 0;
	
	public static int sumInRange(Node root, int left, int right) {
		
		if(root== null || root.data> right) {
			return sum;
		}
		
		//InOrder
		sumInRange(root.left, left, right);
		if(root.data>= left && root.data<= right) {
			sum+= root.data;
		}
		sumInRange(root.right, left, right);
		
		return sum;
	}
	*
	static int absDiff= Integer.MAX_VALUE;
	static Node ansNode= null;
	public static Node closestNode(Node root, Node k) {
		
		if(root== null) {
			return ansNode;
		}
		
		if(root.data== k.data) {
			absDiff= 0;
			ansNode= root;
			return ansNode;
		}
		
		if(absDiff> Math.abs(root.data-k.data)) {
		
			absDiff= Math.min(absDiff, Math.abs(root.data-k.data));
            ansNode=root;		
		}
		
		if(root.data> k.data) {
			System.out.print(root.data+" ->");
			closestNode(root.left, k);
		}
		
		if(root.data< k.data) {
			System.out.print(root.data+" ->");
			closestNode(root.right, k);
		}
	
		return ansNode;
	}
	
	public static void main(String[] args) {
		
		/*      10
		 *     /  \
		 *    5    11
		 *   / \    \
		 *  3   6    20
 		 *
		Node root= new Node(10);
		root.left= new Node(5);
		root.right= new Node(11);
		root.left.left= new Node(3);
		root.left.right= new Node(6);
		root.right.right= new Node(20);
		
		Node k= new Node(10);
		closestNode(root, k);
		
		System.out.println("null");
		System.out.println("closest Node= "+ ansNode.data);
		System.out.println("minimum absolute difference= "+ absDiff);
	}
}
*
	public static void inOrder(Node root) {
		
		if(root== null) {
			return;
		}
		
		inOrder(root.left);
		System.out.print(root.data+" ");
		inOrder(root.right);
		
	}
	static int prevSum= 0;
	public static void greaterSum(Node root) {
		
		if(root== null) {
			return;
		}
		
		//InOrder
		greaterSum(root.right);
		
		root.data+= prevSum;
		prevSum= root.data;
		
		greaterSum(root.left);
		
	}
	
	public static void main(String[] args) {
		
		/*           50
		 *         /    \
		 *        30    70
		 *       /  \  /  \
		 *      20  40 60  80
		 *      
		 *
		Node root= new Node(50);
		root.left= new Node(30);
		root.left.left= new Node(20);
		root.left.right= new Node(40);
		root.right= new Node(70);
		root.right.left= new Node(60);
		root.right.right= new Node(80);
		
		 /*           260
		  *           / \
		  *        330   150
		  *        / \   /  \
		  *      350 300 210 80
		  *
		
		inOrder(root);
		System.out.println();
		
		greaterSum(root);
		
		inOrder(root);
		System.out.println();
		
	}
	*/
	public static void inOrder(Node root) {
		
		if(root== null) {
			return;
		}
		
		inOrder(root.left);
		System.out.print(root.data+" ");
		inOrder(root.right);
		
	}
	
	static class Info{
		
		boolean isBST;
		int min;
		int max;
		int sum;
		
		public Info(boolean isBST, int min, int max, int sum) {
			this.isBST= isBST;
			this.min= min;
			this.max= max;
			this.sum= sum;
		}
	}
	
	static int maxSum= 0;
	static Node maxSumRoot= null;
	public static Info largestSum(Node root) {
		
		if(root== null) {
			return new Info(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
		}
		
		//postOrder
		Info leftInfo= largestSum(root.left);
		Info rightInfo= largestSum(root.right);
		
		int min= Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
		int max= Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));
		int sum= leftInfo.sum+ root.data+ rightInfo.sum;
		
		if(root.data<= leftInfo.max|| root.data>= rightInfo.min) {
			return new Info(false, min, max, sum);
		}
		
		if(leftInfo.isBST && rightInfo.isBST) {
			
			maxSum= Math.max(maxSum, sum);
			maxSumRoot= root;
			return new Info(true, min, max, sum);
		}
		
		return new Info(false, min, max, sum);
	}
	
	public static void main(String[] args) {
		
		/*      7
		 *     / \
		 *    12  2
		 *    /\   \
		 *   11 13  5
		 *   /     / \
		 *  2      1  38
 		 */
		
		Node root= new Node(7);
		root.left= new Node(12);
		root.left.left= new Node(11);
		root.left.left.left= new Node(2);
		root.left.right= new Node(13);
		root.right= new Node(2);
		root.right.right= new Node(5);
		root.right.right.left= new Node(1);
		root.right.right.right= new Node(38);
		
		inOrder(root);
		System.out.println();
		
		largestSum(root);
		
		System.out.println("LargestSum subtree= "+ maxSum);
		inOrder(maxSumRoot);
	}
}	
	