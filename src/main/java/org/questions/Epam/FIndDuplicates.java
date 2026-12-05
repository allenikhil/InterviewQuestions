package org.questions.Epam;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static java.lang.IO.println;

public class FIndDuplicates {
    static void main() {
        List<Integer> numbers = Arrays.asList(4, 2, 7, 4, 3, 2, 9, 2, 7);
        Set<Integer> seen=new HashSet<>();
        Set<Integer>  set=numbers.stream()
                .filter(v->!seen.add(v))
                .collect(Collectors.toSet());
        //for insertion order use Collectors.toCollection(LinkedHashSet::new)

        println(set);
    }
}
