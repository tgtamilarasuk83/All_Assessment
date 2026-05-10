package Assessment;
import java.util.ArrayList;
import java.util.Scanner;

/* Authour : Tamilarsu.K
 * Department : Cse 
 * date:18/2/26
 * program:  I teacher is collecting test scores from students for a final exam. The teacher enters 
the scores of each student one by one. The input stops when the teacher enters a 
negative number. The teacher wants to process the scores using a function based on 
certain conditions:  */

public class Markprocessing {
	
	public static void main(String args[]) {
		
		Scanner scanf = new Scanner(System.in);
		
		ArrayList<Integer> numbers = new ArrayList<>();
		ArrayList<Integer> Processednumbers = new ArrayList<>();
		
	
		System.out.println("Enter negative numbers to terminate the choice");
		
		
		while(true) {
			System.out.println("Enter the mark :");
			int num = scanf.nextInt();
			
			if(num <0) {
				System.out.println("Program is teriminated");
				break;
			}
			numbers.add(num);
			
			if (num % 8  == 0) {
				Processednumbers.add(2);
            }
            else if  (num % 9 == 0) {
            	Processednumbers.add(4);
            }
            else if ( num % 10 == 3) {
            	Processednumbers.add(3);
            }
            else if  ( num % 2 == 0) {
            	Processednumbers.add(0);
            }
            else {
            	Processednumbers.add(1);
            }		
			
		}
		
		System.out.println("you enter the negative number");
		
		//45 28 65 91 33 40 72 63 -1 
		/*• Replace the score with 0 if it is even. 
		• Replace the score with 1 if it is odd. 
		• Replace the score with 2 if it is divisible by 8. 
		• Replace the score with 3 if it ends with the digit 3. 
		• Replace the score with 4 if it is divisible by 9. */
		
		System.out.println("Original Marks : " + numbers);
        System.out.println("Processed Marks : " + Processednumbers);

        scanf.close();
		
	}

}






