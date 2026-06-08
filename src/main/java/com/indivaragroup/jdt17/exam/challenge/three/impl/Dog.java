package com.indivaragroup.jdt17.exam.challenge.three.impl;

import com.indivaragroup.jdt17.exam.challenge.three.Animal;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Dog implements Animal {

    @Override
    public String sound() {
        return "Woof";
    }
}
