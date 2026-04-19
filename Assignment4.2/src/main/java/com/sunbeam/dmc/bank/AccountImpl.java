package com.sunbeam.dmc.bank;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AccountImpl implements Account {

	private int id;
	private String type;
	private double balance;

	@Autowired
	@Qualifier("cl")
	private Logger logger;

	public AccountImpl() {

	}

	public AccountImpl(int id, String type, double balance) {
		super();
		this.id = id;
		this.type = type;
		this.balance = balance;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "AccountImpl [id=" + id + ", type=" + type + ", balance=" + balance + "]";
	}

	@Override
	public void deposit(double amount) {
		this.balance = this.balance + amount;
		if (logger != null)
			logger.log("Deposit amount Rs. " + amount + " in account " + this.id + " & new balance is Rs. "
					+ this.balance);
	}

	@Override
	public void withdraw(double amount) {
		this.balance = this.balance - amount;
		if (logger != null)
			logger.log("Withdraw amount Rs. " + amount + " in account " + this.id + " & new balance is Rs. "
					+ this.balance);
	}

	@Override
	public Logger getLogger() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setLogger(Logger logger) {
		// TODO Auto-generated method stub

	}

}
