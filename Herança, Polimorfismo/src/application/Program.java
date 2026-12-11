package application;

import entities.Account;
import entities.BusinessAccount;
import entities.SavingsAccount;

public class Program {

	public static void main(String[] args) {
		
		Account acc = new Account(8912, "Gustavo", 2561302.12);
		
		BusinessAccount bus = new BusinessAccount(5645, "Henrique", 6192782.16, 546200.00);
		
		SavingsAccount sav = new SavingsAccount(5236, "Forte", 2561302.12, 100.00);
		
		// UPCASTING
		
		Account acc1 = bus;
		
		Account acc2 = new BusinessAccount(1003, "Anne", 0.0, 200.00);
		
		// DOWNCASTING
		
		BusinessAccount bus1 = (BusinessAccount)acc1;

	}

}
