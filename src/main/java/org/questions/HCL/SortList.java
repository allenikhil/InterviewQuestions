package org.questions.HCL;

import java.util.*;
import java.util.stream.Collectors;

public class SortList {
    static void main() {
        List<Integer> numbers =Arrays.asList(50, 10, 30, 20);

        Collections.sort(numbers);

        System.out.println(numbers);

        numbers.sort(Collections.reverseOrder());

        System.out.println(numbers);

        List<Integer> sorted= numbers.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(sorted);

        List<Integer> revSorted= numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(revSorted);
    }
}
