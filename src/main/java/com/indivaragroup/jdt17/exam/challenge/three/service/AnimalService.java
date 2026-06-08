package com.indivaragroup.jdt17.exam.challenge.three.service;

import com.indivaragroup.jdt17.exam.challenge.three.Animal;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AnimalService {
    private final Animal animal;

    public AnimalService(@Qualifier("cat") Animal animal) {
        this.animal = animal;
    }

    public void makeSound() {
        System.out.println(animal.sound());
    }

}
