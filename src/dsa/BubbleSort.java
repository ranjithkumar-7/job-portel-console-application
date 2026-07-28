package dsa;

import java.util.List;


public class BubbleSort {

    
    public static <T> void sort(List<T> items, Comparer<T> comparer) {
        int n = items.size();
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swappedThisPass = false;

            
            
            for (int j = 0; j < n - 1 - pass; j++) {
                T current = items.get(j);
                T next = items.get(j + 1);

                if (comparer.compare(current, next) > 0) {
                    
                    items.set(j, next);
                    items.set(j + 1, current);
                    swappedThisPass = true;
                }
            }

            
            
            if (!swappedThisPass) break;
        }
    }
}
