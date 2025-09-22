import java.util.*;
public class moveAllNegativeElementsToSide {
    public static int j =0 ;
    public static void main(String[] args) {
        int [] arr = { 1,-2,3,4,-4,-6,7,-8 };
        arr = helperMethod( arr );
        for(int j = 0 ; j < arr.length  ; j ++ ){
            System.out.print( arr [ j ] + " ");
        }

    }
    // time complexity : O(n)
    // space complexity : O(n)

    public static int[] helperMethod( int[] arr){
        int [] newArr = new int[ arr.length ];
        for ( int i = 0  ; i < arr.length ; i ++ ){
            if(arr[i ]< 0 ){
                newArr[j]= arr[i];
                j++ ;
            }
        }
        for( int i =0 ;i < arr.length ; i ++ ){
            if(arr[i ] > 0 ){
                newArr[j]= arr[i];
                j++ ;
            }
        }
        return newArr ;
    }
}
