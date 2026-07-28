package dsa;

import java.util.List;


public class InsertionSort {

    
    public static <T> void sort(List<T> items, Comparer<T> comparer) {
        int n = items.size();

        for (int i = 1; i < n; i++) {
            T current = items.get(i);
            int j = i - 1;

            
            while (j >= 0 && comparer.compare(items.get(j), current) > 0) {
                items.set(j + 1, items.get(j));
                j--;
            }
            
            items.set(j + 1, current);
        }
    }
}
