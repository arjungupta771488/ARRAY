import java.util.*;

public class reverseAnArray {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9 };
        int [] arrNew = rec( arr  ) ;
        for( int j = 0 ; j < arr.length ; j ++){
            System.out.print( arr[ j ]+ " ");
        }

    }
//    Time Complexity: O(n)
//    Space Complexity: O(1)

    public static int[] rec(  int[] arr ){
        int start =0;
        int end = arr.length-1 ;
        while ( start < end ){
            int temp = arr[end ];
            arr [end] = arr[start];
            arr[start] = temp ;
            start += 1 ;
            end -= 1 ;
        }
        return arr;
    }
}
