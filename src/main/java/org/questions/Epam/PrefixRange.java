package org.questions.Epam;

import java.util.ArrayList;
import java.util.List;

import static java.lang.IO.println;

public class PrefixRange {
    static void main() {

        int[] a = {1, 2, 3, 5, 6, 8, 9, 10, 15};
        List<String> out=new ArrayList<>();
        int i=0;
        while(i<a.length)
        {
            int start = a[i];
            while(i+1 < a.length && (long) a[i+1]-a[i]==1)
                i++;

            out.add(start == a[i]?String.valueOf(start):start +"->" +a[i]);
            i++;
        }

        println(out);
        //out.forEach(System.out::println);
    }
}
