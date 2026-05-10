package com.assessment;

import java.util.Scanner;

public class SubstringConcat {
    public static void main(String[] args) {

    	
    	
    	System.out.println("Enter a string ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        if (str.length() >= 2) {
            System.out.println(str.substring(0, 2));
            
            
        } else if (str.length() == 1) {
            System.out.println(str + "@");
            
            
        } else {
            System.out.println("@@");
            
        }

        sc.close();
    }
}
