package multithreading.concurrent_collections;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMapDemo {

}

class ConcurrentCache {
    private static Map<String, String> cacheMap = new ConcurrentHashMap();

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {

            final int threadNumber = i;
            new Thread(() -> {
                String key = "Key " + threadNumber;
                for (int j = 0; j < 3; j++) {
                    String value = getCachedValue(key);
                    System.out.println("Thread: " + Thread.currentThread().getName() + " : key: " + key + " : value: " + value);
                }
            }).start();
        }
    }

    private static String getCachedValue(final String key) {
        String value = cacheMap.get(key);
        if (value == null) {
            value = compute(key);
            cacheMap.put(key, value);
        }
        return value;
    }

    private static String compute(String key) {
        System.out.println("key not present in cache for key: " + key + " computing.. ");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "value for " + key;
    }
}


/*
        Concurrent Map Implementations
            - ConcurrentHashMap
            - ConcurrentSkipListMap
            - ConcurrentLinkedHashMap
            - ConcurrentNavigableMap

        Internal implementation of Concurrent Map
            - Adding an element to concurrent hash map
                - Hashing and determining segment
                - acquiring lock
                - insertion in segment
                - releasing lock

            - Fetching an element to concurrent hash map
                - Hashing and determining segment
                - acquiring lock
                - searching in segment
                - releasing lock

 */