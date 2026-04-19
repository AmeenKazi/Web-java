package com.sunbeam.dmc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Assigno3Application {

    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(Assigno3Application.class, args);

        TcpSender ts = ctx.getBean(TcpSender.class);
        HttpSender hs = ctx.getBean(HttpSender.class);
        UdpSender us = ctx.getBean(UdpSender.class);

        ts.send(10.5);
        hs.send(20.5);
        us.send(30.5);

      
        Sender sender = ctx.getBean(Sender.class);
        sender.send(100.0);
    }
}
