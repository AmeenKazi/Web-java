package com.sunbeam.dmc;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class TcpSender implements Sender{

	@Override
	public void send(double value) {
		System.out.println("TcpSender value is:" +value);
	}

}
