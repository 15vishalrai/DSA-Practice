package DSA_Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SquareSortedArray {
    public static void main(String[] args) {
        int[] num = new int[]{-4, -2, 0, 3, 4, 6};
        int i=0;
        int j=0;

        List<Integer>Positive = new ArrayList<>();
        List<Integer>Negative = new ArrayList<>();



        while(i<num.length){
            if(num[i]<0){
                Negative.add(num[i]);
                i++;
            }
            else {
                Positive.add(num[i]);
                i++;
            }
        }
        //Separated Arrays
        System.out.println(Positive);
        System.out.println(Negative);

        //check if Negative array is empty then just do the square as the array is sorted(given)
        if(Negative.isEmpty()){
            for(int k=0;k<Positive.size();k++){
                int val = Positive.get(k);
                Positive.set(k,val*val);

            }

        }
        //check if the Positive array is empty then just do the square as the array is sorted(given)
        else if (Positive.isEmpty()){
            for(int l=0;l<Negative.size();l++){
                int val = Negative.get(l);
                Negative.set(l,val*val);

            }
            Collections.reverse(Negative);
        }

        else {

            //if mix of them is present then..
            for (int n = 0; n < Negative.size(); n++) {
                int val = Negative.get(n);
                Negative.set(n, val * val);

            }
            Collections.reverse(Negative);

            for (int p = 0; p < Positive.size(); p++) {
                int val = Positive.get(p);
                Positive.set(p, val * val);
            }

            System.out.println(Negative);
            System.out.println(Positive);


            int p=0;
            int n=0;
            int r=0;
            int [] result = new int[Positive.size()+Negative.size()];
            while(p<Positive.size() && n<Negative.size()){
                if(Negative.get(n) <= Positive.get(p)){
                   result[r] = Negative.get(n);
                   r++;
                   n++;
                }
                else{
                    result[r] = Positive.get(p);
                    r++;
                    p++;
                }
            }
            //covering the left out element if any in positive array
            while(p<Positive.size()){
                result[r] = Positive.get(p);
                p++;
                r++;
            }
            // covering the left out element if any in negative array
            while(n<Negative.size()){
                result[r] = Negative.get(n);
                r++;
                n++;
            }

            System.out.println(Arrays.toString(result));

        }




    }
}
