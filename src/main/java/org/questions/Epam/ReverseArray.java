package org.questions.Epam;

import static java.lang.IO.println;

public class ReverseArray {
    static void main() {
        //char char[]={'J','A','V','A'};
        char[] chars = {'J', 'A', 'V', 'A'};
        char[] rev = reverseArray(chars);
        println("revers:" + new String(rev));
    }
    public static char[] reverseArray(char[] ch)
    {
        char temp;
        int i=0;
        int j=ch.length-1;
        while(i<j)
        {
            temp=ch[i];
            ch[i]=ch[j];
            ch[j]=temp;
            i++;
            j--;
        }
        return ch;
    }
}
