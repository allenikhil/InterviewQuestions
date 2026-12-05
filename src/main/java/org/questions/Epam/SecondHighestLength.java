package org.questions.Epam;

import java.util.*;
//import java.util.Comparator;
//import java.util.stream.Collectors;

import static java.lang.IO.println;

public class SecondHighestLength {
    static void main() {
        String sentence = "I love Java is powerful and programming is interesting";

        int secondHighest= Arrays.stream(sentence.trim().split("\\s+"))
                        .map(String::length)
                .distinct()
                                .sorted(Comparator.reverseOrder())
                                        .skip(1)
                                                .findFirst()
                                                        .orElse(-1);


        println("Second Highest Length is :"+secondHighest);


    }
}
