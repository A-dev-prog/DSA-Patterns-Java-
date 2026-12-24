package Arrays.Two_Pointers;

import java.util.Arrays;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        
        int [] num = {0,1,0,3,12};

        movesZeros(num);
        for (int i : num) {
            System.out.print(i + " ");
        }
    }

    public static void movesZeros(int [] num){

        int left = 0;

        for(int right = 0; right < num.length; right++){
            if(num[right] != 0){

                int temp = num[right];
                num[right] = num[left];
                num[left] = temp;

                left++;
            }
        }
    }
}
