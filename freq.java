package DSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class freq {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,6};

        Map<Integer,Long> mp = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(n->n,Collectors.counting()));

    }
}
