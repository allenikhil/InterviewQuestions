package org.questions.Epam;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static java.lang.IO.println;

public class FilterPalindromeWords {
    static void main() {
        List<String> words = Arrays.asList(
                "madam", "java", "level", "spring", "radar", "hello"
        );

        List<String> palindroms=words.stream()
                .filter(w->w!=null && !w.isEmpty())
                .filter(w->new StringBuilder(w).reverse().toString().equalsIgnoreCase(w))
                .collect(Collectors.toList());
        println(palindroms);
    }
}
