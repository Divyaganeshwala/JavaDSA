package apnacollege;
import java.util.*;
/*public class StackB{
	
	public static String simplifyPath( String path) {
		
		Stack<Character> s= new Stack<>();
		
		int i= path.length()-1;
		while(i>= 0) {
		
			if((path.charAt(i)!= '/' &&
				+ path.charAt(i) !='.' ) && s.isEmpty()) {
				
				s.push(path.charAt(i));	
			}
			
			else if(!s.isEmpty()) {
				
				//No=> '//' No=> '.'
				if((path.charAt(i)== '/' && s.peek()!='/')|| 
				   (path.charAt(i)!='.' && path.charAt(i)!='/')){
					
					s.push(path.charAt(i));
				}
			}
			
			i--;
		}
		
		//print simplified path
		path="";
		while(!s.isEmpty()) {
			path+= s.pop();
		}
		return path;
	}
	
	public static void main(String[] args) {
		
		String path="/..aa//abc/./..v../";
		System.out.println(simplifyPath(path));
	}
}

//Java program to decode a string recursively
//encoded as count followed substring

import java.util.Stack;

class Test
{
	// Returns decoded string for 'str'
	static String decode(String str)
	{
		Stack<Integer> integerstack = new Stack<>();
		Stack<Character> stringstack = new Stack<>();
		String temp = "", result = "";
	
		// Traversing the string
		for (int i = 0; i < str.length(); i++)
		{
			int count = 0;
	
			// If number, convert it into number
			// and push it into integerstack.
			if (Character.isDigit(str.charAt(i)))
			{
				while (Character.isDigit(str.charAt(i)))
				{
					count = count * 10 + str.charAt(i) - '0';
					i++;
				}
	
				i--;
				integerstack.push(count);
			}
	
			// If closing bracket ']', pop element until
			// '[' opening bracket is not found in the
			// character stack.
			else if (str.charAt(i) == ']')
			{
				temp = "";
				count = 0;
	
				if (!integerstack.isEmpty())
				{
					count = integerstack.peek();
					integerstack.pop();
				}
	
				while (!stringstack.isEmpty() && stringstack.peek()!='[' )
				{
					temp = stringstack.peek() + temp;
					stringstack.pop();
				}
	
				if (!stringstack.empty() && stringstack.peek() == '[')
					stringstack.pop();
	
				// Repeating the popped string 'temo' count
				// number of times.
				for (int j = 0; j < count; j++)
					result = result + temp;
	
				// Push it in the character stack.
				for (int j = 0; j < result.length(); j++)
					stringstack.push(result.charAt(j));
	
				result = "";
			}
	
			// If '[' opening bracket, push it into character stack.
			else if (str.charAt(i) == '[')
			{
				if (Character.isDigit(str.charAt(i-1)))
					stringstack.push(str.charAt(i));
	
				else
				{
					stringstack.push(str.charAt(i));
					integerstack.push(1);
				}
			}
	
			else
				stringstack.push(str.charAt(i));
		}
	
		// Pop all the element, make a string and return.
		while (!stringstack.isEmpty())
		{
			result = stringstack.peek() + result;
			stringstack.pop();
		}
	
		return result;
	}

	// Driver method
	public static void main(String args[])
	{
		String str = "3[b2[ca]]";
		System.out.println(decode(str));
	}
}*/
/*public class StackB{
	
	public static void deCode(String str) {
		
		Stack<Integer> intStack= new Stack<>();
		Stack<Character> charStack= new Stack<>();
		
		int i=0;

			while(i< str.length()-1){
				
				//Push digits into intStack stack
				if(Character.isDigit(str.charAt(i))) {

					int count=0;
					
					//Convert characters to int type digits
					while(Character.isDigit(str.charAt(i))) {
						
						count= count*10+ str.charAt(i)- '0';
						//The - '0' conversion subtracts the ASCII value 
						//of the character '0' from the character value
						//, which results in an integer value that represents 
						//the character's numerical value.
						i++;
					}
					intStack.push(count);
					
				}	
				
				//Push characters into charStack
				if(!Character.isDigit(str.charAt(i)) && str.charAt(i)!=']'){
					
					charStack.push(str.charAt(i)); 
					i++;
					
				}
				if (str.charAt(i)== ']') {
					//i= closing bracket, so=>
					i++;
					
				}
				
			}
			
			String temp= "";
			String result="";
			
			while(!charStack.isEmpty()) {
				result="";
				
	            //temp = string after opening bracket 
			    while(charStack.peek()!='[') {
				    temp= (charStack.peek())+ temp;
				    
				    charStack.pop();
			    }
			    //pop opening bracket
			    charStack.pop();
			
			    int count=0;
			    //repeat temp 'n' number of times 
		        while(count< intStack.peek()) {
		    	    result= temp+ result;
		    	    count++;
		    	    
		        }
		        temp=result;
		        
		        intStack.pop();
		    }
		    System.out.println(result);
	     }
	
	
	
	public static void main(String[] args) {
		
		deCode("2[abc3[d]]");
	}
}
//TRAP WATER
// Java implementation of the approach
class GFG {
  
    // Function to return the maximum
    // water that can be stored
    public static int maxWater(int[] height)
    {
        // Stores the indices of the bars
        Stack<Integer> stack = new Stack<>();
  
        // size of the array
        int n = height.length;
  
        // Stores the final result
        int ans = 0;
  
        // Loop through the each bar
        for (int i = 0; i < n; i++) {
  
            // Remove bars from the stack
            // until the condition holds
            while ((!stack.isEmpty())
                   && (height[stack.peek()] < height[i])) {
  
                // store the height of the top
                // and pop it.
                int pop_height = height[stack.peek()];
                stack.pop();
  
                // If the stack does not have any
                // bars or the popped bar
                // has no left boundary
                if (stack.isEmpty())
                    break;
  
                // Get the distance between the
                // left and right boundary of
                // popped bar
                int distance = i - stack.peek() - 1;
  
                // Calculate the min. height
                int min_height
                    = Math.min(height[stack.peek()],
                               height[i])
                      - pop_height;
  
                ans += distance * min_height;
            }
  
            // If the stack is either empty or
            // height of the current bar is less than
            // or equal to the top bar of stack
            stack.push(i);
        }
  
        return ans;
    }
    // Driver code
    public static void main(String[] args)
    {
        int arr[] = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        System.out.print(maxWater(arr));
    }
}*/

public class StackB{
	
	public static int rainWaterTrap(int height[]) {
		
		int heightLen= height.length; 
		int area=0;
		
		Stack<Integer> heightIdxStack= new Stack<>();
		
		for(int currIdx=0; currIdx< heightLen; currIdx++) {
			
			//to find the rightBound
			//push currheight into stack, if(currheight > topHeight)
			
			while(!heightIdxStack.isEmpty()&& height[currIdx]> height[heightIdxStack.peek()]) {
				
				int valleyIdx= heightIdxStack.pop();
			    // If the stack does not have any bars or the popped bar
                // has no left boundary
                if (heightIdxStack.isEmpty()) {
                    break;
                }
                
				int leftBoundIdx= heightIdxStack.peek();
				
				int minBoundHeight= Math.min(height[leftBoundIdx], height[currIdx] );
				int trappedWaterHeight= minBoundHeight- height[valleyIdx];
				
				int distance= currIdx- leftBoundIdx- 1;
				
				area+= trappedWaterHeight* distance; 
			}
			heightIdxStack.push(currIdx);
			
		}
		
		return area;
	}
	
	public static void main(String args[]) {
		
		int[] height= {7,0,4,2,5,0,6,4,0,5};
		System.out.println(rainWaterTrap( height));
	}
}