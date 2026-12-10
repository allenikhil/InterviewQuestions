package org.questions.HCL;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import static java.lang.IO.println;


public class FirstLeastRepeatedCharacter {
    static void main() {
       // String s1 = "swiss";
        String s2 = "aabbcc";
        Character ch=findFirstLeastRepeatedCharacterWithoutJava8(s2);
        println("First Least Repeated Character Without Java8:"+ch);
        Optional<Character> ch1=findFirstLeastRepeatedCharacterWithJava8(s2);
        println("First Least Repeated Character With Java8:"+ch1.orElse(null));
    }
    public static Character findFirstLeastRepeatedCharacterWithoutJava8(String s)
    {
      Character result = null;
        Map<Character,Integer> map = new LinkedHashMap<>();
        for(Character c:s.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }

        int minFrequeny=Integer.MAX_VALUE;

       // println("Using Entery Set");

        for(Map.Entry<Character,Integer> entry:map.entrySet())
        {
            if(entry.getValue()<minFrequeny)
            {
                minFrequeny=entry.getValue();
                result=entry.getKey();
            }
        }

        return result;
    }
    public static Optional<Character> findFirstLeastRepeatedCharacterWithJava8(String s)
    {

        return s.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,
                        Collectors.counting()))
                        .entrySet()
                        .stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }
}
