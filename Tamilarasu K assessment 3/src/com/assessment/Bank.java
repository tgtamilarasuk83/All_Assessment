package com.assessment;
import java.util.Scanner;

abstract class BankTransactionException extends Exception{

    int ec;

    BankTransactionException(String msg,int ec){
        super(msg);
        this.ec=ec;
    }
}

class InsufficientFundsException extends BankTransactionException{

    InsufficientFundsException(int bal,int amt){
        super(" Insufficient Funds  .   Shortfall: "+(amt-bal),102);
    }
}

class InvalidAccountException extends BankTransactionException{

    InvalidAccountException(String id){
        super(" Invalid Account ID : "+id,101);
    }
}

class TransactionLimitException extends BankTransactionException{

    TransactionLimitException(int amt,int lim){
        super(" Transaction Limit Exceeded   .   Limit: "+ lim,103);
    }
}

public class Bank{

    public static void main(String[] args){

        Scanner scanf=new Scanner(System.in);

        System.out.println("Enter ID:");
        String id=scanf.next();

        System.out.println("Enter Balance:");
        int bal=scanf.nextInt();

        System.out.println("Enter Amount:");
        int amt=scanf.nextInt();

        System.out.println("Enter Limit:");
        int lim=scanf.nextInt();

        try{

            if(id==null||id.trim().isEmpty()){
                throw new InvalidAccountException(id);
            }

            if(amt>lim){
                throw new TransactionLimitException(amt,lim);
            }

            if(amt>bal){
                throw new InsufficientFundsException(bal,amt);
            }

            System.out.println("Transaction Successful");

        }catch(BankTransactionException e){

            System.out.println("Error: "+e.getMessage());
            System.out.println("Error Code: "+e.ec);

        }finally{
        	System.out.println("");
            System.out.println("Validation Complete");
        }

        scanf.close();
    }
}
