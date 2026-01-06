package com.bank;

public class App {

	public static void main(String[] args) {
		
		Account account = new Account("0123", "00", "user01");
		//account.MAX_LENGTH;

		boolean succeed = account.withdraw(23.4);
		if(!succeed) {
			System.out.println("Saldo insuficiente!1");
		}
		
		account.deposit(100);
		account.deposit(50);
		account.deposit(100);
		
		if(!account.withdraw(200)) {
			System.out.println("Saldo insuficinete!2");
		} //else {System.out.println("Saque realizado com sucesso!");}
		
		if(!account.withdraw(200)) {
			System.out.println("Saldo insuficinete!3");
		} //else {System.out.println("Saque realizado com sucesso!");		}
	
		
		System.out.println(account);
	}

}
