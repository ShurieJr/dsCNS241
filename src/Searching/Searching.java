package Searching;

import java.util.Arrays;

public class Searching <T>{

    //Binary search
    public static <T extends Comparable<T>> boolean binarySearch(T[] data , T target){
        int low = 0;
        int high = data.length -1;
        boolean found = false;
        while(low <= high && !found){
          int mid = (low +high) / 2;
          if(target.compareTo(data[mid]) == 0){
              found = true;
          }
          else if(target.compareTo(data[mid]) > 0){
              low = mid + 1;
          }
          else{
              high = mid-1;
          }
        }
        return found;
    }

    //main method
    static void main() {
        Integer[] marks = {1 , 10 , 34 , 40 , 100};
        //Arrays.sort(marks);
        boolean result = binarySearch(marks , 34);
        System.out.println(result);
    }
}
