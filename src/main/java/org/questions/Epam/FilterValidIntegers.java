package org.questions.Epam;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static java.lang.IO.println;


public class FilterValidIntegers {
    static void main() {
        List<String> values = Arrays.asList(
                "123", "abc", "45", "-9", "12.5", "", null, "007", "12a"
        );

        List<Integer> list= values.stream()
                .filter(v->v!=null && !v.isEmpty())
                .filter(v->v.matches("-?\\d+"))
                .map(Integer::parseInt)
                .toList();

        println(list);

        List<Integer> vals=values.stream()
                .filter(v->v!=null && !v.isEmpty())
                .map(String::trim)
                .map(v->{
                    try
                    {
                        return Integer.valueOf(v);
                    }
                    catch(NumberFormatException e)
                    {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .toList();

        println(vals);

    }
}
