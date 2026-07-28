package dsa;

import java.util.ArrayList;
import java.util.List;


public class BinarySearch {

    
    public interface KeyExtractor<T> {
        String getKey(T item);
    }

    
    public static <T> T search(List<T> items, String searchKey, KeyExtractor<T> extractor) {
        if (items == null || items.isEmpty()) return null;
        if (searchKey == null || searchKey.trim().isEmpty()) return null;

        List<T> sortedByKey = new ArrayList<>(items);
        prepareSortedCopy(sortedByKey, extractor);

        String target = searchKey.trim();
        int low = 0;
        int high = sortedByKey.size() - 1;

        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            String midKey = extractor.getKey(sortedByKey.get(mid));
            int comparison = midKey.compareToIgnoreCase(target);

            if (comparison == 0) {
                return sortedByKey.get(mid);
            } else if (comparison < 0) {
                low = mid + 1;   
            } else {
                high = mid - 1;  
            }
        }
        return null; 
    }

    
    private static <T> void prepareSortedCopy(List<T> items, KeyExtractor<T> extractor) {
        for (int i = 1; i < items.size(); i++) {
            T current = items.get(i);
            String currentKey = extractor.getKey(current);
            int j = i - 1;
            while (j >= 0 && extractor.getKey(items.get(j)).compareToIgnoreCase(currentKey) > 0) {
                items.set(j + 1, items.get(j));
                j--;
            }
            items.set(j + 1, current);
        }
    }
}
