package com.bank;

public class Account {
	//Attributes
	private String branchNumber;
	private String accountNumber;
	private String name;
	
	private double balance;
	private static final int MAX_LENGTH = 12;
	
	private Log logger;
	//Poderia ser: Log logger = new Log(); 
	
	//Constructor;
	public Account(String branchNumber, String accountNumber, String name){
		super();
		this.branchNumber = branchNumber;
		this.accountNumber = accountNumber;
		setName(name);
		logger = new Log(); //Inicia o logger;
	}
	
	//Setters
	public void setName(String name) {
		if (name.length() > MAX_LENGTH) {
			this.name = name.substring(0, MAX_LENGTH);
		}else {
			this.name = name;
		}
		System.out.println(this.name);
	}
	
	public boolean withdraw(double value) {
		
		if(balance < value) {
			logger.out("Seu saldo atual: " + balance);
			return false;
		} else {
			balance -= value;
			logger.out("Saque R$: " + value + " | Saldo disponível R$: " + balance);
			return true;
			}
	}
	
	public boolean deposit(double value){
		if (value <=0) {
			logger.out("Desculpe, o valor deve ser positivo");
			return false;
		} else {
			balance += value;
			logger.out("Depósito R$: " + value +" | Saldo disponível R$: " + balance);//antes do return
			return true;
		}
	}

	@Override
	public String toString() {
		return "[Número da Agência: " + branchNumber + ", Número da conta: " + accountNumber + ", Nome do cliente: " + name
				+ ", Saldo bancário: " + balance + "]";
	}
	
}
