package creational.prototype;

import java.util.HashMap;
import java.util.Map;

public class PrototypeRegistry {
    
    private Map<String,Clonable> registry=new HashMap<>();

    public void register(String key,Clonable object){
        registry.put(key,object);
    }

    public Clonable getProto(String key){
       return registry.getOrDefault(key, null);
    }
}
