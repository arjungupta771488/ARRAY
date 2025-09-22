import java.util.*;
public class countOfOccurenceOfEachElementOfAnArray {
    public static int count =0 ;
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 4, 5, 6, 4, 5, 6, 7, 4};
        int count = 0;
        countOfEachElement(arr);

    }
//    time complexity
//    Average Case: O(n)
//    Worst Case: O(n²) (due to potential HashMap collision overload)
    public static void countOfEachElement( int[] arr  ){
        HashMap< Integer , Integer > map = new HashMap<>();
        for ( int i = 0  ; i < arr.length; i ++  ){
            if ( map.containsKey( arr[i ])){
                int count = map.get( arr[i ] );
                map.put( arr[i ], count + 1);
            }else {
                map.put( arr[i ], 1 );
            }
        }
       for ( Map.Entry<Integer, Integer > e : map.entrySet()) {
           System.out.println( e.getKey()+ " : "+ e.getValue());
       }
    }
}
