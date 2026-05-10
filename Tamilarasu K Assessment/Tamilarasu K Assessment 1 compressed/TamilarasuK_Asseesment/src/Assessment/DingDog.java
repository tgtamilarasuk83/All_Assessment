package Assessment;


/* Authour : Tamilarsu.K
 * Department : Cse 
 * date:18/2/26
 * program: Given a start number and end number, you need to display the numbers inclusive but 
“ding” for every 5th number and “dong” for every 10th number..    */

import java.util.Scanner;

public class DingDog {
	
	public static void main(String args[])
	{
		Scanner scanf = new Scanner(System.in);
		
		
		System.out.print("Enter the lower bound: ");
		int lowerbound = scanf.nextInt();
		
		System.out.print("Enter the upper bound: ");
		int upperbound = scanf.nextInt();
		
		if(lowerbound > upperbound)
		{
			System.out.println("Provide valid input.");
			return;
		}
		
		for(int i=lowerbound; i<=upperbound; i++)
		{
			if(i%10 == 0)
			{
				System.out.print(" Dong ");
			}
			else if(i%5 == 0)
			{
				System.out.print(" ding ");
			}
			else
			{
				System.out.print(i+" ");
			}
		}
	}
}
