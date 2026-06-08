package com.indivaragroup.jdt17.exam.challenge.two;

import org.springframework.stereotype.Component;

@Component
public class GreetingServiceDI {
    private final MessageService messageService;

    public GreetingServiceDI(MessageService messageService) {
        this.messageService = messageService;
    }

    public void greet() {
        System.out.println(messageService.getMessage());
    }
}
