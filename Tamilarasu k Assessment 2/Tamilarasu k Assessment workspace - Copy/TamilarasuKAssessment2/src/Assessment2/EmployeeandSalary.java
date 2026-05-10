package Assessment2;

/*
 * Author : Tamilarasu k
 * Department : CSE
 * Date : 6-3-16
 * program :3. Employee and Salary (5 Marks) 
 */
import java.util.Scanner;

class Employee {

    int employeeId;
    String name;
    String designation;
    double salary;

    Employee(int employee, String name, String designation, double salary) {
    	
        this.employeeId = employee;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }
    
    
    //Displays the basic information of the employee, including name and job 
    //designation. 
    public void displayInfo() {
    	
    	
    	System.out.println();
        System.out.println("Employee Details");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    // increase Salary for percentage only 
    public double increaseSalary(double percentage) {
    	
        double increment = (salary * percentage) / 100;
        salary += increment;
        return salary;
    }

    
    
    //  // increase Salary for percentage and bonus
    public double increaseSalary(double percentage, double bonus) {
    	
        double increment = (salary * percentage) / 100;
        salary = salary + increment + bonus;
        return salary;
    }
}

public class EmployeeandSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        Employee employeee = null;
        int choice = 0;

        while (choice != 5) {

        	System.out.println("\n===== Employee Management System =====");
        	System.out.println("1. Create a New Employee");
        	System.out.println("2. View Employee Details");
        	System.out.println("3. Increase Salary (by Percentage)");
        	System.out.println("4. Increase Salary (by Percentage + Bonus)");
        	
        	System.out.println("5. Exit the Program");
  
        	
        	
        	
        	System.out.println();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Designation: ");
                    String desig = sc.next();

                    System.out.print("Enter Initial Salary: ");
                    double salary = sc.nextDouble();

                    employeee = new Employee(id, name, desig, salary);                  
                    System.out.println("Employee Created Successfully");
                    
                    employeee.displayInfo();
                    
                    break;

                case 2:

                    if (employeee != null) {
                    	employeee.displayInfo();
                        
                        
                    } else {
                        System.out.println("Please create employee first.");
                    }
                    
                    break;

                case 3:

                    if (employeee != null) {
                        System.out.print("Enter percentage increase: ");
                        double per = sc.nextDouble();

                        employeee.increaseSalary(per);
                        System.out.println("Salary updated successfully.");
                        employeee.displayInfo();
                    } else {
                        System.out.println("Please create employee first.");
                    }
                    break;

                case 4:

                    if (employeee != null) {
                        System.out.print("Enter percentage increase:");
                        double percentage = sc.nextDouble();

                        System.out.print("Enter bonus amount: ");
                        double bonous = sc.nextDouble();

                        employeee.increaseSalary(percentage, bonous);
                        
                        System.out.println("Salary updated successfully.");
                        
                        employeee.displayInfo();
                    } 
                    
                    else {
                    	
                        System.out.println("You need to be a  employee first so Create a Employee");
                    }
                    break;

                case 5:
                	
                    System.out.println("THANK YOU..");
                    break;

                default:
                	
                	
                    System.out.println("ENTER THE VALID CHOICE");
            }
        }

        sc.close();
    }
}