package org.questions.Epam;

import java.util.Arrays;
import java.util.stream.Collectors;

import static java.lang.IO.println;

public class SentenceToHashtag {
    static void main() {
        String sentence = "java programming interview preparation";

        String hashTag= Arrays.stream(sentence.trim().split("\\s+"))
                .filter(w->w!=null && !w.isEmpty())
                .map(w->Character.toUpperCase(w.charAt(0))
                        +w.substring(1).toLowerCase())
                .collect(Collectors.joining("","#",""));
        println(hashTag);
    }
}
