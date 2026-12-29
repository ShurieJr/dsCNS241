package Sorting;

import java.util.Arrays;

public class SortingAlgo {
   static int size;
    //main method
    static void main() {
        int[] grades = {23 , 100 , 10 , 90 , 55};
        System.out.println("Before: " + Arrays.toString(grades));
        insertionSort(grades);
        System.out.println("After: " + Arrays.toString(grades));
    }

    //selection sort
    public static void selectionSort(int[] data){
        size = data.length;
        int min;
        for(int index=0; index < size-1; index++){
            min = index;
            for(int scan =index+1; scan<size; scan++){
                if(data[scan] < data[min])
                    min = scan;
            }
            //swap
            int temp = data[min];
            data[min] = data[index];
            data[index] = temp;
        }
    }

    //bubble sort
    public static void bubbleSort(int[] data){
        size = data.length;
        int temp;
        for(int index = size-1; index >= 0 ; index--){
            for(int scan = 0; scan < index; scan++){
                if (data[scan] > data[scan+1]){
                    //swap
                    temp = data[scan];
                    data[scan] = data[scan+1];
                    data[scan+1] = temp;
                }
            }

        }
    }

    //inertion sort
    public static void insertionSort(int[] data){
        size = data.length;
        int value , position;
        for(int index = 1; index < size; index++){
            value = data[index];
            position = index;
            while(position > 0 && value < data[position-1]){
                //shifting
                data[position] = data[position-1];
                position--;
            }
            data[position] = value;
        }
    }
}
