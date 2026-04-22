package org.example;

import org.w3c.dom.ls.LSOutput;

import javax.xml.namespace.QName;
import java.util.Arrays;

public class MergeMain {
    public static void main(String[] args) {
        int[] nabbers = {0, 1, 220, 50, 11, 8, 7};
        System.out.println("до: " + Arrays.toString(nabbers));
        //   mergeNambers(nabbers);
        //   System.out.println("после : " + Arrays.toString(nabbers));
        sortBauble(nabbers);
        System.out.println("после : " + Arrays.toString(nabbers));
    }

    public static void sortBauble(int[] nambers) {
        boolean res = false;
        while (!res) {
            res = true;
            for (int j = 0; j < nambers.length; j++) {
                int ii = nambers[j];
                for (int i = j + 1; i < nambers.length; i++) {
                    if (ii > nambers[i]) {
                        int x = nambers[i];
                        nambers[i] = ii;
                        nambers[i - 1] = x;
                        res = false;
                    }
                }

            }
        }
    }

    public static void mergeNambers(int[] namb) {
        if (namb.length <= 1) {
            return;
        }
        int meridian = namb.length / 2;
        int[] left = new int[meridian];
        int[] right = new int[namb.length - meridian];
        int nNamb = 0;

        for (int i = 0; i < left.length; i++) {
            left[i] = namb[nNamb];
            nNamb++;
        }

        for (int i = 0; i < right.length; i++) {
            right[i] = namb[nNamb];
            nNamb++;
        }

        //  System.out.println(Arrays.toString(left));
        //  System.out.println(Arrays.toString(right));

        mergeNambers(left);
        mergeNambers(right);

        sortNambers(namb, left, right);
        //   System.out.println(Arrays.toString(namb));
    }

    public static void sortNambers(int[] result, int[] left, int[] right) {
        int l = 0;
        int r = 0;
        int res = 0;

        while (left.length > l && right.length > r) {
            if (left[l] <= right[r]) {
                result[res] = left[l];
                res++;
                l++;
                System.out.println(Arrays.toString(result));
            } else {
                result[res] = right[r];
                res++;
                r++;
                System.out.println(Arrays.toString(result));
            }
        }

        while (l >= left.length && res < result.length) {
            result[res] = right[r];
            res++;
            r++;

        }
        while (r >= right.length && res < result.length) {
            result[res] = left[l];
            res++;
            l++;

        }

    }
}
