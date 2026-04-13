package apnacollege;
import java.util.*;

public class Trie {
/*	
	static class Node{
		
		Node children[]= new Node[26];
		boolean eow= false;
		
		public Node() {
			
			for(int i=0; i< children.length; i++) {
				
				children[i]= null;
			}
		}
	}
	public static Node root= new Node();
	
	public static void insert(String word) {
		
		Node currNode= root;
		
		for(int i=0; i< word.length(); i++) {
			int idx= word.charAt(i)- 'a';
			
			if(currNode.children[idx]== null) {
				//create new Node
				currNode.children[idx]= new Node();
			}
			
			currNode= currNode.children[idx];
		}
	}
	
	public static int count=0;
	public static int countNodes(Node root) {
		
		if(root== null) {
			return count;
		}
		
		for(int i=0; i< root.children.length; i++) {
			
			if(root.children[i]!= null) {
				count++;
				countNodes(root.children[i]);
			}
		}
		
		return count;
	}
	public static void main(String[] args) {
		
		String str= "ababa";
		
		//suffix-> insert in trie
		for(int i=0; i<str.length(); i++) {
			String suffix= str.substring(i);
			insert(suffix);
		}
		
		System.out.println(countNodes(root)+1);
	}
*/
	static class Node{
		
		ArrayList<String> anagramListData;
		Node[] children;
		boolean eow;
		
		public Node(){
			
			anagramListData= new ArrayList<>();
			children= new Node[26];
			eow= false;
		}
	}
	
	public static Node root= new Node();
	public static ArrayList<ArrayList<String>> ans= new ArrayList<>();
	
	//Method to sortString
	public static char[] sortWord(String word) {
		
		char wordCharArr[]= word.toCharArray();
		Arrays.sort(wordCharArr);
		return wordCharArr;
	}
	
	public static void insert(String word) {
		
		char wordCharArr[]= sortWord(word);
		
		Node currNode= root;
		for(int i=0; i< wordCharArr.length; i++) {
			
			int idx= wordCharArr[i]- 'a';
			if(currNode.children[idx]== null) {
				currNode.children[idx]= new Node();
			}
			currNode= currNode.children[idx];
		}
		currNode.eow= true;
		currNode.anagramListData.add( word);
		System.out.println(currNode.anagramListData);
	}
	
	public static void searchAnagramListData(Node root) {
	
		//traverse Trie
		for(int i=0; i< root.children.length; i++) {
			
			if(root.children[i] != null ) {
				
				if(root.children[i].eow== true) {
					ans.add(root.children[i].anagramListData );
				}
				
				searchAnagramListData(root.children[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		
		String[] words= {"eat","tea","tan","ate","nat","bat"};
		
		for(int i=0; i<words.length; i++) {
			insert(words[i]);
			
		}
		searchAnagramListData(root);
		System.out.println(ans);
	}
}
