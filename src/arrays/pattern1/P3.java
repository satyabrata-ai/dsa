package arrays.pattern1;

public class P3 {
    public static void main(String[] args) {

        int [] array = {1, 5, 3, 7, 2};
        int x = 3;
        System.out.println(Solution(array,x));

    }

    static int Solution(int[] array, int x){
        int i = 0;
        for (int value:array) {
            if(value>x){
                i++;
            }
        }
        return i;

    }
}
