package com.indivaragroup.jdt17.exam.challenge.one.service;

//import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class GreetingService {

//    @Bean
    public String sayHello() {
        return "Hello Spring";
    }

}
