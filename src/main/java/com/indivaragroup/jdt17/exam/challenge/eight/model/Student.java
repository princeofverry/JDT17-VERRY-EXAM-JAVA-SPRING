package com.indivaragroup.jdt17.exam.challenge.eight.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
    Generates a no-args constructor. Will generate an error message
    if such a constructor cannot be written due to the existence of
    final fields.
 */
@NoArgsConstructor
/*
    Generates an all-args constructor. An all-args constructor requires
    one argument for every field in the class.
 */
@AllArgsConstructor
@Data
public class Student {
    private Long id;
    private String name;
}
