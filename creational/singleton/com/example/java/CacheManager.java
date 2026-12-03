package creational.singleton.com.example.java;

import java.util.concurrent.ConcurrentHashMap;

public enum CacheManager {
    
    CACHE_INSTANCE;

    private static final ConcurrentHashMap<String,String> cache=new ConcurrentHashMap<>();

    public String getValue(String key){
        return cache.get(key);
    }

    public void putValue(String key,String value){
        cache.put(key, value);
    }
}
