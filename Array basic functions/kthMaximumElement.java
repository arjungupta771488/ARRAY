import java.lang.reflect.Array;
import java.util.*;

public class kthMaximumElement {
    public static void main(String[] args) {
        int[] arr = { 9,8,7,6,5,4,3,2,1};
        int kthMAX = kthMaximumValue( arr, 3 );
        System.out.println( kthMAX );

    }
//    Time Complexity: O(n log n)
//    Space Complexity: O(1)
    public static int kthMaximumValue( int [] arr , int k ){
        Arrays.sort(arr );
        return arr[arr.length - k  ];

    }

}
