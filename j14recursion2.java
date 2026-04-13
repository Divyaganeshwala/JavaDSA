package apnacollege;
import java.util.*;
public class j14recursion2{
	
	//towerOfHanoi
	public static void towerOfHanoi(int n,String src,String helper,String dest){
		
		//BASE CASE
		if(n==1) {
			System.out.println("Transfer "+n+" from "+src+" to "+dest);
			return;
		}
		
		//transfer n-1 disks from src to helper using dest as 'helper'
		towerOfHanoi(n-1,src,dest,helper);
		
		//transfer nth disk from src to dest 
		System.out.println("Transfer "+n+" from "+src+" to "+ dest);
		
		//transfer n-1 disks from helper to dest using src as 'helper'
		towerOfHanoi(n-1,helper,src,dest);
		
	}
	public static void main0(String args[]) {
		int n=3;
		towerOfHanoi(n,"S","H","D");
	}
	
	//reverse of a string
	public static void revStr0(String str,int idx) {
		
		//BASE CASE
		if(idx==-1) {
			return;
		}
		
		//print characters from index : n to 0
		System.out.print(str.charAt(idx));
		revStr0(str,idx-1);
		
	}
	public static void main1(String args[]) {
		
		String str="Yudhisthira";
		int idx=str.length()-1;
		
		revStr0(str,idx);
	}
	
	//reverse a string : true recursion
	public static String revStr1(String str, String newStr, int idx) {
		
		//BASE CASE
		if(idx==-1) {
			return newStr;
		}
		
		char currChar=str.charAt(idx);
		newStr=newStr+currChar;
		
		String result=revStr1(str, newStr, idx-1);
		
		return result;
		
	}
	public static void main2(String args[]) {
		
		String str="Madhav";
		String newStr="";
		int idx=str.length()-1;
		
		System.out.println(revStr1(str, newStr, idx));
	}
	
	//reverse a string 
	public static String revStr2(String str) {
		
		//BASE CASE
		if(str.length()==1) {
			return str;
		} 
		
		char currChar=str.charAt(0);
		
		String newStr= revStr2(str.substring(1));
		
		return newStr + currChar;
		
	}
	public static void main3(String args[]) {
		
		System.out.println(revStr2("Govind"));
	}
	
	//reverse a string
	 static String newStr=""; 
	 public static void revStr3(String str) {
		 
		 //BASE CASE
		 if(str.length()==0) {
			 System.out.println(newStr);
			 return;
		 }
		 
		 
		 char currChar=str.charAt(0);
		 
		 newStr=currChar+newStr;
		 
		 revStr3(str.substring(1));
		 
	 }
	 public static void main4(String args[]) {
		 
		 revStr3("Gopal");
		 
	 }
	 //find 1st and last occurrences of a character in the string
	 static int first=-1, last=-1;
	 public static void getIndices(String str, char c, int idx) {
		 
		 //BASE CASE
		 if(idx==str.length()) {
			 System.out.println("First occurrence of "+c+" at index: "+first);
			 System.out.println("Last occurrence of "+c+" at index: "+last);
			 return;
			 
		 }
		 
		 if(str.charAt(idx)==c) {
			 
			 if(first==-1) {
				 first=idx;
			 }
			 
			 last=idx;
		 }
		 
		 getIndices(str,c,idx+1);
	 }
	 public static void main5(String args[]) {
		 
		 getIndices("Yudhisthira",'i',0);
		 
	 }
	 
	 //check if the array is sorted
	 public static boolean isSorted(int arr[], int idx) {
		 
		 //BASE CASE
		 if(idx==arr.length) {
			 return true;
		 }
		 
		 if(arr[idx-1]>arr[idx]) {
			 return false;
		 }
		 
		 return isSorted(arr, idx+1);
	 }
	 
	 public static void main6(String args[]) {
		 
		 int arr[]= {7,8,3,1,2};
		 
		 System.out.println("THE ARRAY IS SORTED. : "+isSorted(arr,1));
	 }
	 
	 //MOVE ALL Xs to the end
	 public static void moveAllXs(String str, char c, int idx, int count) {
		 
		 //BASE CONDITION
		 if(idx==str.length()) {
			 
			 //print Xs
			 for(int i=0; i<count; i++) {
				 System.out.print(c);
			 }
			 return;
			 
		 }
		 
		 if(str.charAt(idx)==c) {
			 count++;
		 }
		 
		 else {
			 System.out.print(str.charAt(idx));
		 }
		 
		 moveAllXs(str,c,idx+1,count);
	 }
	 
	 public static void main7(String args[]) {
		 
		 String str="Yudhisthira";
		 
		 moveAllXs(str,'h',0,0);
		 
	 }
	 
	//MOVE ALL Xs to the end and store the resultant string in a new string
	 public static String moveIt(String str,char c,int idx,int count) {
		 
		 //BASE CASE
		 if(idx==str.length()) {
			 String newEnd="";
			 for(int i=0;i<count;i++) {
				 newEnd+=c;
			 }
			 return newEnd;
		 }
		 
		 char currChar=str.charAt(idx);
		 
		 if(currChar==c) {
			 count++;
			 String newStr=moveIt(str,c,idx+1,count);
			 return newStr;
		 }
		 
		 else {
			 String newStr= moveIt(str,c,idx+1,count);
			 return currChar+newStr;
		 }
		 
	 }
	 public static void main8(String args[]) {
		 
		 String str="Yudhisthira";
		 
		 System.out.println(moveIt(str,'h',0,0));
	 }
	 
	 //remove all duplicates from the string
	 static boolean arr[]=new boolean[26];
	 public static void removeDupli(String str, int idx) {
		 
		 //BASE CASE
		 if(idx==str.length()) {
			 return;
		 }
		
		 char currChar=str.charAt(idx);
		
		 if(arr[currChar-'a']==false) {
			 arr[currChar-'a']=true;
			 System.out.print(currChar);
		 }
		 
		 removeDupli(str,idx+1);
	 }
	 public static void main9(String args[]) {
		 String str="uneineooidoi";//math wont work if you put in a capital letter
		 removeDupli(str,0);
	 }
	 
	//remove all duplicates from the string and store the resultant string in a new string
	 static boolean arr1[]=new boolean[26];
	 static String newStr1="";
	 public static String removeDupli1(String str, int idx) {
		 
		 //BASE CASE
		 if(idx==str.length()) {
			 return newStr1;
		 }
		 
		 char currChar=str.charAt(idx);
		 
		 if(arr1[currChar-'a']==false) {
			 arr1[currChar-'a']=true;
			 String newStr1= removeDupli1(str,idx+1);
			 return currChar+newStr1;
		 }
		 
		 else {
			 removeDupli1(str,idx+1);
		     return newStr1;
		 }
	 }
	 
	 public static void main10(String args[]) {
		 
		 String str="dioendoeii";
		 
		 System.out.println(removeDupli1(str,0));
	 }
	 
	 static boolean arr2[]=new boolean[26];
	 public static String removeDupli2(String str,int idx) {
		
		//BASE CASE
		if(idx==str.length()) {
			return "";
		}
		
		char currChar=str.charAt(idx);
		 
		if(arr2[currChar-'a']==false) {
			 arr2[currChar-'a']=true;
			 return currChar + removeDupli2(str,idx+1);
		 }
		 
		 else {
			 return removeDupli2(str,idx+1);
		 }
		
	 }
	 public static void main11(String args[]) {
		 
		 String str="erqrwqrww";
		
		 System.out.println(removeDupli2(str,0));
	 }
	 
	 //print sub sequences
	 public static void subSequence(String str, int idx, String newStr) {
		 
		 //BASE CASE
		 if(idx==str.length()) {
			 System.out.println(newStr);
			 return;
		 }
		 
		 char currChar=str.charAt(idx);
		 
		//to be
		 subSequence(str, idx+1, newStr + currChar );
		 
		 //not to be
		 subSequence(str, idx+1, newStr);
	 }
	 
	 public static void main12(String args[]) {
		 
		 String str="abc";
		 
		 subSequence(str, 0, "");
	 }
	 
	 //print unique sequences
	 public static void uniqueSubSequences(String str, int idx, String newStr, HashSet<String> set){
		 
		 //BASE CASE
		 if(idx==str.length()) {
			 if(set.contains(newStr)) {
				 return;
			 }
			 else {
				 set.add(newStr);
				 System.out.println(newStr);
				 return;
			 }
		 }
		 
		 char currChar= str.charAt(idx);
		 
		 //to be
		 uniqueSubSequences(str, idx+1, newStr+currChar, set);
		 
		 //not to be
		 uniqueSubSequences(str, idx+1, newStr, set);
	 }
	 
	 public static void main13(String args[]) {
		 
		 String str="aaa";
		 HashSet<String> set=new HashSet<>();
		 
		 uniqueSubSequences(str, 0, "", set);
	 }
	 
	 static String keypad[]= {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
	
	 public static void combo(String strNum, int idxNum, String newCombi) {
		 
		 //BASE CASE
		 if(idxNum==strNum.length()) {
			 System.out.println(newCombi);
			 return;
		 }
		 
		 //access a number(char type) from strNum string
		 char keypadIdx= strNum.charAt(idxNum);
		 
		 //access string corresponding to keypadIdx from keypad through keypadIdx
		 String strLetters=keypad[keypadIdx-'0'];
		 
		 for(int i=0; i<strLetters.length(); i++) {
			 combo(strNum, idxNum+1, newCombi+ strLetters.charAt(i));
		 }
		 
	 }
	 
	 public static void main(String args[]) {
		 
		 String strNum="23";
		 
		 combo(strNum, 0, "");
		 
	 }
}



