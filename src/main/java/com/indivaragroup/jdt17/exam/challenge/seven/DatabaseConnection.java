package com.indivaragroup.jdt17.exam.challenge.seven;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnection {

    @PostConstruct
    public void connect() {
        System.out.println("DATABASE CONNECTED");
    }

    @PreDestroy
    public void disconnect() {
        System.out.println("DATABASE DISCONNECTED");
    }
}
