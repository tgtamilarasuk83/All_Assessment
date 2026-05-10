package Assessment2;
import java.util.*;

/*
 * Author : Tamilarasu k
 * Department : CSE
 * Date : 6-3-16
 * program :CUSTOMER AND ACCOUNT (10 Marks)
 */


class Customer{
    private int id;
    private String name;
    private char gender;
    
   // constructor 
   Customer(int id,String name,char gender){
        this.id= id;
        this.name= name;
        this.gender =gender;
    }

    //getter methods 
     int getId(){
        return id;
    }

    String getName(){
        return name;
    }

    char getGender(){
        return gender;
    }

   
}


//Account class
class Account{
	
	// Account class Attributes 
    private int id;
    private Customer Customer;
    private double balance;

    
    
    // constructor for account with balance 
    public Account(int id,Customer customer,double balance){
        this.id=id;
        this.Customer=customer;
        this.balance=balance;
    }

    
    // Constructor for account with 0 balance
    public Account(int id,Customer customer){
        this.id=id;
        this.Customer=customer;
        this.balance=0.0;
    }

    
    // geter methods
     int getId(){
        return id;
    }

     Customer getCustomer() {
        return Customer;
    }

     double getBalance(){
        return balance;
    }
     
     
     
     //setter Setbalance
     void setBalance(double balance) {
        this.balance=balance;
    }

    String getCustomerName() {
        return Customer.getName();
    }

    
    // Deposit method for ammount deposite 
    void  deposit(double amount){
    	
        balance= balance+ amount;
        System.out.println("AMOUNT DEPOSITED SUCESSFULLY ! !");
        System.out.println("YOUR UPDATED BALANCE IS :" + balance);
    }

    
    
    
    
    // for withdrawl
    void  withdraw(double amount){
        if(amount>balance)
        {
            System.out.println("AMOUNT WITHDRAWN EXCEEDS THE CURRENT BALANCE ! ");
        }
        else
        {
            balance=balance-amount;
            System.out.println("AMOUNT WITHDRAWN SUCESSFULLY !!");
            System.out.println("YOUR BALANCE IS :" + balance);
        }
    }
    
    
    

    
}





public class CustomerAndAccountManagement {
	
	public static void main(String args[]) {

	    Scanner sc = new Scanner(System.in);
	    
	    
	    
	    //INITIAL VALUES TO WORK
	    System.out.println("ENTER CUSTOMER DETAILS FOR THE INITIAL ACCOUNT CREATION");

	    System.out.print(" Enter Customer ID:");
	    int customerids = sc.nextInt();
	    sc.nextLine(); 

	    System.out.print("Enter Customer Name:");
	    String customernames = sc.nextLine();

	    
	    // getting the gender as character
	    System.out.print("Enter Gender (M/F):");
	    char gender = sc.next().charAt(0);

	    
	    //object creation for customerclass 
	    Customer c = new Customer(customerids, customernames, gender);
	    
	    
	    
	    // getting accout details 
	    System.out.println("ENTER ACCOUNT DETAILS. ");

	    System.out.print("Enter Account ID:");
	    int id = sc.nextInt();

	    System.out.print("Enter Initial Balance:");
	    double balance = sc.nextDouble();

	    Account acc = new Account(id, c, balance);

	    
	    
	    
	    
	    
	    System.out.println("\nACCOUNT DETAILS");
	    System.out.println("Account Name is "+ acc.getCustomerName());
	    System.out.println();
	    
	    
	    
	    
	    
	    

	    int option;

	    do {
	        System.out.println("PLEASE SELECT ONE OPTION FROM BELOW");
	        System.out.println("1. WITHDRAW");
	        System.out.println("2. DEPOSIT");
	        System.out.println("3. CHECK BALANCE");
	        System.out.println("4. EXIT");
	        System.out.println();

	        System.out.print("ENTER YOUR OPTION TO CONTINUE: ");
	        option = sc.nextInt();

	        switch(option) {

	            case 1:
	                System.out.print("ENTER AMOUNT TO WITHDRAW:");
	                double w = sc.nextDouble();
	                acc.withdraw(w);
	                break;
	                

	            case 2:
	                System.out.print("ENTER AMOUNT TO DEPOSIT:");
	                double d = sc.nextDouble();
	                acc.deposit(d);
	                break;
	                

	            case 3:
	                System.out.println("CURRENT BALANCE: " + acc.getBalance());
	                break;

	                
	            case 4:
	                System.out.println("THANK YOU FOR BANKING WITH US!!");
	                break;

	                
	            default:
	                System.out.println("INVALID OPTION");
	                
	        }
	        
	        
	        
	        
	        
	        System.out.println();

	    } while(option != 4);

	    sc.close();
	}

}




