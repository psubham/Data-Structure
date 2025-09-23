package org.example.problem;

import java.util.Arrays;
import java.util.Comparator;

public class evenOddSort implements irunner{


    @Override
    public void runner() {
        int[] arr = new int[]{2,5,3,7,6,22,8};
        sortEvenOdd(arr);
    }

    private void sortEvenOdd(int[] arr){
        Integer[] boxed = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) boxed[i] = arr[i];
        Arrays.sort(boxed,
                Comparator.comparingInt((Integer x) -> x & 1));
//        Arrays.sort(boxed, new EvenOddAscComparator());
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(boxed));
    }

    class EvenOddAscComparator implements Comparator<Integer> {
        @Override
        public int compare(Integer a, Integer b) {
            int pa = a & 1, pb = b & 1;
            if (pa != pb) return Integer.compare(pa, pb);
            return 0;
        }
    }
}
