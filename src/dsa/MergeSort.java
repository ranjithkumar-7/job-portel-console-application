package dsa;

import java.util.ArrayList;
import java.util.List;


public class MergeSort {

    
    public static <T> void sort(List<T> items, Comparer<T> comparer) {
        if (items.size() <= 1) return;
        List<T> buffer = new ArrayList<>(items); 
        divide(items, buffer, 0, items.size() - 1, comparer);
    }

    
    private static <T> void divide(List<T> items, List<T> buffer, int left, int right, Comparer<T> comparer) {
        if (left >= right) return; 

        int mid = (left + right) / 2;
        divide(items, buffer, left, mid, comparer);
        divide(items, buffer, mid + 1, right, comparer);
        merge(items, buffer, left, mid, right, comparer);
    }

    
    private static <T> void merge(List<T> items, List<T> buffer, int left, int mid, int right, Comparer<T> comparer) {
        
        for (int i = left; i <= right; i++) {
            buffer.set(i, items.get(i));
        }

        int leftPointer = left;
        int rightPointer = mid + 1;
        int writePointer = left;

        
        while (leftPointer <= mid && rightPointer <= right) {
            if (comparer.compare(buffer.get(leftPointer), buffer.get(rightPointer)) <= 0) {
                items.set(writePointer++, buffer.get(leftPointer++));
            } else {
                items.set(writePointer++, buffer.get(rightPointer++));
            }
        }
        
        while (leftPointer <= mid) items.set(writePointer++, buffer.get(leftPointer++));
        while (rightPointer <= right) items.set(writePointer++, buffer.get(rightPointer++));
    }
}
