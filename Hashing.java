package apnacollege;
import java.util.*;

public class Hashing {
	/*
	public static void main(String[] args) {
		
		int arr1[]= {7,3,9};
		int arr2[]= {6,3,9,2,9,4};
		
		HashSet<Integer> set= new HashSet<>();
		
		for(int i=0; i< arr1.length; i++) {
			set.add(arr1[i]);
			
		}
		for(int i=0; i< arr2.length; i++) {
			set.add(arr2[i]);
			
		}
		System.out.print("Union= ");
		
		for(int elem: set) {
			System.out.print(elem+" ");
		}
		System.out.println();
		
		set.clear();
		for(int i=0; i< arr1.length; i++) {
			
			set.add(arr1[i]);
		}
		
		System.out.print("Intersection= ");
		for(int i=0; i< arr2.length; i++) {
			
			if(set.contains(arr2[i])) {
				System.out.print(arr2[i]+" ");
				set.remove(arr2[i]);
			}
		}
	}
 
	
	public static int[] twoSum(int[] nums, int target) {
		
		HashMap<Integer, Integer> map= new HashMap<>();
		//HashMap<complement1, idx>
		
		for(int i=0; i< nums.length; i++) {
			
			int complement1= nums[i];
			int complement2= target- complement1;
			
			if(map.containsKey(complement2)) {
				
				return new int[] {i, map.get(complement2)};
			}
			
			//add arr element in map to match with
			//future element if forms a pair
			map.put(complement1, i);
		}
		//if no match is found
		return new int[] {-1, -1};
	}
	
	public static void main(String[] args) {
		
		int nums[]= {2, 7, 11, 15};
		int target= 9;
		
		int[] result= twoSum(nums, target);
		
		System.out.println("Indices of complements: "+result[0]+", "+ result[1]);
	
*/
	public static StringBuilder frequencySort(String s) {
		
		HashMap<Character, Integer> map= new HashMap<>();
		
		for(int i=0; i< s.length(); i++) {
			
			char c= s.charAt(i);
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
	    //Sorting
	    ArrayList<Character> keySet= new ArrayList( map.keySet());
		Collections.sort(keySet, (key1, key2) -> (map.get(key2)-map.get(key1)));
		
		//Build string
		
		StringBuilder sb= new StringBuilder();
		
		for(Character key: keySet) {
			
			for(int i=0; i< map.get(key); i++) {
				sb.append(key);
			}
		}
		return sb;
	}
	
	public static void main(String[] args) {
		
		System.out.println(frequencySort("tree"));
	}
}
