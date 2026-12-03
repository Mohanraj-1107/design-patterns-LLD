package creational.singleton.com.example.java;

public class Main{
    public static void main(String[] args) {
        CacheManager handler=CacheManager.CACHE_INSTANCE;
        handler.putValue("key1", "value1");
        String value=handler.getValue("key1");
        System.out.print(value);
    }
}