package dsa;

import java.util.ArrayList;
import java.util.List;


public class LinearSearch {

    
    public interface KeyExtractor<T> {
        String getKey(T item);
    }

    
    public static <T> List<T> search(List<T> items, String searchTerm, KeyExtractor<T> extractor) {
        List<T> matches = new ArrayList<>();

        if (items == null || items.isEmpty()) return matches;
        if (searchTerm == null || searchTerm.trim().isEmpty()) return matches;

        String target = searchTerm.trim().toLowerCase();

        
        for (int i = 0; i < items.size(); i++) {
            T item = items.get(i);
            String key = extractor.getKey(item);
            if (key != null && key.toLowerCase().contains(target)) {
                matches.add(item);
            }
        }
        return matches;
    }
}
