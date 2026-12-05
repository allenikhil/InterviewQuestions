package org.questions.Epam;

import static java.lang.IO.println;

public class MergeArrays {
    static void main() {
        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6,8};
        int [] c=new int[a.length+b.length];
        int i=0,j=0,k=0;

        while(i<a.length && j<b.length)
        {
            c[k++]= (a[i] <= b[j])?a[i++]:b[j++];
           // result[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
        }

        while(i<a.length)
        {
            c[k++]= a[i++];
        }
        while(j<b.length)
        {
            c[k++]= b[j++];
        }
        for(int v:c)
        {
            println(v);
        }
    }
}
