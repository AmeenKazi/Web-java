package com.sunbeam.dmc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Assigno41Application implements CommandLineRunner {

	@Autowired
	private ApplicationContext ctx;

	public static void main(String[] args) {
		SpringApplication.run(Assigno41Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Sender s = ctx.getBean(Sender.class); //Error:A component required a single bean, but 3 were found
		s.send(1000);

		TcpSender ts = ctx.getBean(TcpSender.class);
		ts.send(1000);

		HttpSender hs = ctx.getBean(HttpSender.class);
		hs.send(2000);

		UdpSender us = ctx.getBean(UdpSender.class);
		us.send(3000);
	}

}
