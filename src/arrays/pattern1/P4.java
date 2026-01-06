package arrays.pattern1;

import java.util.Arrays;

public class P4 {
    public static void main(String[] args) {
        int[] array = {1,2,3,4};
        Arrays.stream(Solution(array)).forEach(System.out::println);


    }

    static int[] Solution(int[] array){
        int sum = 0;
        int [] result = new int[array.length];
        for (int i=0; i<array.length;i++) {
            sum = sum + array[i];
            result[i] = sum;
        }

        return  result;
    }
}
