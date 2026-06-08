package com.indivaragroup.jdt17.exam.challenge.three.impl;

import com.indivaragroup.jdt17.exam.challenge.three.Animal;
import org.springframework.stereotype.Component;

@Component
public class Cat implements Animal {

    @Override
    public String sound() {
        return "Meow";
    }
}
