package arrays.pattern1;

public class P1 {
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        System.out.println(Solution1(array));
    }

    static int Solution1(int[] array){
        int sum = 0;
        for(int i = 0;i<array.length;i++){
            sum += array[i];
        }
        return  sum;
    }
}
