package Assessment;

import java.util.*;

public class SecureAssetsPrivate {
	
	public static void main(String args[]) {
		
		int array[][] = new int[3][3];
		int pin[] = new int[4];
		
		Scanner scanf = new Scanner(System.in);
		|
		// storing the value in the array 
		for(int i=0; i<3;i++) {
			System.out.println("Enter the first number");
			int num = scanf.nextInt();
			int temp = num;
			
			for(int j=0; j<array[i].length;j++) {
				
				int value =0;
				while(temp !=0) {
					value =value%10;
					temp = temp /10;
					
					
				}
				
				array[i][j]=value;
				
			}
			
			
		}
		
		
	}

}
