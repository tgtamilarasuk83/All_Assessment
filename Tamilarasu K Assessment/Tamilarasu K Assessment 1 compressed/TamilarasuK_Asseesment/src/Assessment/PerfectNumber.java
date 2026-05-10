package Assessment;


/* Authour : Tamilarsu.K
 * Department : Cse 
 * date:18/2/26
 * program: A mathematician wants to check whether a given positive number is a "Perfect 
Number" or not. They input a positive integer, and the program determines if the 
number equals the sum of its proper divisors (factors excluding the number itself). 
The mathematician receives a message indicating whether the number is perfect or 
not.    */


import java.util.*;
public class PerfectNumber {
	public static void main(String args[])
	{
		Scanner scanf = new Scanner(System.in);
		
		
		// getting inputs 
		System.out.print("Enter the number to find it perfect: ");
		int val = scanf.nextInt();
		
		int sum = 0;
		
		// checking the number 
		for(int i=1; i<val; i++)
		{
			if(val % i == 0) 
			{ sum += i;}
			
		}
		if(sum == val)
		{
			System.out.println("The given number is a  perfect");
		}
		else
		{
			System.out.println("The given number is not perfect");
		}
	}
}
