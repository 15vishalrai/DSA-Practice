package DSA_Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArraySplit {
    public static void main(String[] args) {
        int num[] = new int[]{-4, -2, 0, 3, 4, 6};
        List<Integer> Negative = new ArrayList<>();
        List<Integer> Positive = new ArrayList<>();
        int i = 0;
        int j=0;
        // taking negative out of the array
        while (i < num.length) {
            if (num[i] < 0) {
                Negative.add(num[i]);
            }
            i++;
        }
        //taking positives out of the array
        while (j < num.length) {
            if (num[j] >= 0) {
                Positive.add(num[j]);
            }
            j++;
        }
        //Squaring Negative elements of the array and reversing
        for (int k = 0; k < Negative.size(); k++) {
            int val = Negative.get(k);
            Negative.set(k, val * val);
        }
        Collections.reverse(Negative);

        //squaring positive array
        for(int l=0; l<Positive.size();l++){
            int val = Positive.get(l);
            Positive.set(l,val*val);
        }


        System.out.println(Negative);
        System.out.println(Positive);


    }
}
