package dsa;

import java.util.List;


public class QuickSort {

    
    public static <T> void sort(List<T> items, Comparer<T> comparer) {
        quickSort(items, 0, items.size() - 1, comparer);
    }

    private static <T> void quickSort(List<T> items, int low, int high, Comparer<T> comparer) {
        if (low < high) {
            int pivotIndex = partition(items, low, high, comparer);
            quickSort(items, low, pivotIndex - 1, comparer);
            quickSort(items, pivotIndex + 1, high, comparer);
        }
    }

    
    private static <T> int partition(List<T> items, int low, int high, Comparer<T> comparer) {
        T pivot = items.get(high);
        int boundary = low - 1; 

        for (int j = low; j < high; j++) {
            if (comparer.compare(items.get(j), pivot) < 0) {
                boundary++;
                T temp = items.get(boundary);
                items.set(boundary, items.get(j));
                items.set(j, temp);
            }
        }

        
        T temp = items.get(boundary + 1);
        items.set(boundary + 1, items.get(high));
        items.set(high, temp);

        return boundary + 1;
    }
}
