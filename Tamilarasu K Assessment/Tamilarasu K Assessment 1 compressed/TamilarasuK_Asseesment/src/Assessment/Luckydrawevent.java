package Assessment;

import java.util.Scanner;


/* Authour : Tamilarsu.K
 * Department : Cse 
 * date:118/2/26
 * program:  In Lucky draw event, a group of peoples participate, each participant is given a 4-digit 
random token starting from 1000 to 9999. Lucky draw is taken, a first prize of amount 
of 10000 is given for the token number whose sum of digits equal to 7, second prize 
amount of 5000 is given for the token number whose sum of digits is equal to 5, third 
prize amount of 3000 is given for the token number whose sum of digits is equal to 3.
 */



public class Luckydrawevent {
	
	
	// find the sum of the tokens.
	static int digitSum( int num) {
		
		 int sum = 0;

	      while (num >0) {
	          sum += num % 10;
	          num /= 10;
	      }

	      return sum;
		
	}

	public static void main(String args[]) {
		
		Scanner scanf = new Scanner(System.in);
		
		int array[] = new int[10];
		
		int count = 10;// while loop runs only 10 times to get valid 10 inputs
		int i= 0;
		
		
		System.out.println("Enter the Token number starting from 1000 to 9999");
		// Allowing only 10 Tokens in the array
		while (count > 0) {
			
			

            System.out.print("Enter Token number : ");
            int num = scanf.nextInt();

            if (num < 1000  ||  num > 9999) {
                System.out.println("Invalid Token So Enter number between 1000 and 9999");
                continue;
            }

            array[i] = num;
            i++;
            count--;
        }
		
		
		
		
		
		
		
		
		// find the  Prize is to token
		
		for (int token : array) {
			
			int sum = token;

            // Convert into single digit
            while (sum >= 10) {
                sum = digitSum(sum);
            }

            if (sum == 7) {
                System.out.println(token + " First Prize : 10000");
            } 
            else if (sum == 5) {
                System.out.println(token + " Second Prize : 5000");
            } 
            else if (sum == 3) { 
                System.out.println(token + "  Third Prize : 3000");
            }
           
        	}
		scanf.close();
			
		}
		
		
		
	}

	
	









