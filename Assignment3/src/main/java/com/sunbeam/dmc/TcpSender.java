package com.sunbeam.dmc;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class TcpSender implements Sender {

    @Override
    public void send(double value) {
        System.out.println("TCP Sender: " + value);
    }
}
