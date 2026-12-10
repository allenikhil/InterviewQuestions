package org.questions.HCL;

import java.util.LinkedHashMap;
import java.util.Map;

import static java.lang.IO.println;

public class DuplicateCharacters {
    static void main() {
        String s="nikhil";
        Map<Character,Integer> map=new LinkedHashMap<>();

        for(char c:s.toCharArray())
        {
            map.put(c, map.getOrDefault(c,0) +1);
        }

        println("Using Entery Set");
        for(Map.Entry<Character,Integer> entry:map.entrySet())
        {
            if(entry.getValue() > 1)
            {
                println(entry.getKey());
            }
        }
        println("Using For Each");

        map.forEach((key, value) -> {

            if (value > 1) {
                System.out.println(key);
            }
        });

    }
}
