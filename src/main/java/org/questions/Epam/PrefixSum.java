package org.questions.Epam;

import static java.lang.IO.println;

public class PrefixSum {
    static void main() {
        int[] arr = {2, 4, 6, 8, 10};
        int [] result=new int[arr.length];
        int prefixSum=0;
        for(int i=0;i<arr.length;i++)
        {
            prefixSum+=arr[i];
            result[i]=prefixSum;
        }
        for(int v:result)
        {
            println(v);
        }
    }
}
