package exo1;

public class TestBankAccount {
	
	    public static void main(String[] args) {

	       
	        BankAccount acc = new BankAccount("Sofia", 1000);

	      
	        acc.deposit(500);

	        
	        acc.withdraw(300);

	     
	        acc.setOwnerName("Sara");
	        acc.setBalance(2000);

	     
	        System.out.println(acc.toString());
	    }
	}

