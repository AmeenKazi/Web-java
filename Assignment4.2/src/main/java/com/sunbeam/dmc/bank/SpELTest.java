package com.sunbeam.dmc.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SpELTest {

	@Value("#{accountImpl.id}")
	private int accId;
	@Value("#{accountImpl.getType()}")
	private String accType;
	@Value("#{accountImpl.balance + 100}")
	private double accBalancePlus100;
	@Value("#{accountImpl}")
	private Account account;

	public void displayInfo() {
		System.out.println("Acc Id : " + accId);
		System.out.println("Acc Type : " + accType);
		System.out.println("Acc Balance + 100: " + accBalancePlus100);
		System.out.println("Acc Object : " + account.toString());
	}
}
