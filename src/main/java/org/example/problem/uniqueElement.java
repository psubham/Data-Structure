package org.example.problem;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class uniqueElement implements irunner{
    @Override
    public void runner() {
        uniqueElement(new Integer[]{4,6,345,123,52, 4,6,6});
    }
    private void uniqueElement(Integer[] arr){
        Set<Integer> uniqueSet = new HashSet<>(List.of(arr));
        Integer[] uniqArr = uniqueSet.toArray(new Integer[0]);
        System.out.println(Arrays.asList(uniqArr));
    }
}
