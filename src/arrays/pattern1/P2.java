package arrays.pattern1;

public class P2 {
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        int[] array2 = {-1,-2,-3,-4,-5};
        System.out.println(Solution1(array2));
    }

    static int Solution1(int[] array){
        int max = array[0];
        for (int i :array) {
            if(i>max){
                max = i;
            }
        }
        return max;
    }
}
