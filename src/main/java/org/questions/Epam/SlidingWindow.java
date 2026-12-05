package org.questions.Epam;

import static java.lang.IO.println;

public class SlidingWindow {
    static void main() {
        //Calculate the sum of the current element and up to the previous k-1 elements
        int[] arr = {2, 4, 6, 8, 10, 12};
        int k = 3;
        int [] result=new int[arr.length];
        int windowSum=0;
        for(int j=0;j<arr.length;j++) {
            windowSum +=arr[j];
            if(j>=k)
            {
                windowSum -=arr[j-k];
            }
            result[j]=windowSum;

        }


        for(int r:result)
        {
            println(r);
        }
    }
}
