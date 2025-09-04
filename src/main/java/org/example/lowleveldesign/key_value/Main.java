package org.example.lowleveldesign.key_value;

public class Main {
    public static void main(String[] args) {
        KeyValueService keyValueService =  KeyValueService.getInstance("properties"); //-> After review comment chnage it
        keyValueService.put("test", "test2");
        keyValueService.put("hello", "world");
        keyValueService.remove("test");
        keyValueService.remove("test");
      //  keyValueService.put("hello", null);
        System.out.print(keyValueService.get("test"));


    }
}