package org.questions.Epam;

import static java.lang.IO.println;

public class MoveZeroRight {
    static void main() {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};
        int pos=0;
        for(int i:arr)
        {
            if(i>0)
            {
                arr[pos]=i;
                pos++;
            }
        }
        while(pos<arr.length)
        {
            arr[pos]=0;
            pos++;
        }
        for(int v:arr) {
            println(v);
        }
    }
}
