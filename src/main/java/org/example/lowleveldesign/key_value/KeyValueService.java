package org.example.lowleveldesign.key_value;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/*
sourav@acceldata.io
Implement a Key-Value Store Service which should persist its state across restarts.


A Key-value Store is a service that enables a user to store a value linked to a key and it should also provide ways to retrieve that value using the key and also delete the value.


A Persistent store is something that retains its state across restarts.


So, here you will have to create a service that exposes REST Api’s to create, read, update and delete a key-value pair.
This service should be fast(Any key-value store should be fast.) and should retain back the state when restarted.

Expectations:


Implement the REST endpoint for the service.

Key can be any STRING and value can be arbitrary JSON.

Design of the storage.

Modularity, extensibility of the code.

Good to have - Basic unit test cases
Notes:

You are given 1.5 hours. So, focus on what is most important and implement those first and implement the good-to-have one's after that.

Any language or framework should be fine.

 */
public class KeyValueService{
    private ConcurrentHashMap<String, String> memto;
    static ReentrantLock lock= new ReentrantLock();
    private static volatile KeyValueService instance;
    private IStorageService fileService;
    private KeyValueService(IStorageService fileService) {
        this.memto = new ConcurrentHashMap<>();
        this.fileService = fileService;
        memto = fileService.loadFile();
    }

    public static KeyValueService getInstance(String storageType){
        if(instance == null){
            lock.lock();
            instance = new KeyValueService(StorageServiceFactory.getService(storageType));
            lock.unlock();
        }
        return instance;
    }

    public String get(String key){
        return memto.get(key);
    }

    public void put(String key, String value){
        if (key == null || value == null) return;
        memto.put(key, value);
        fileService.saveFile(memto);
    }

    public void remove(String key){
        if (key == null) return;
        if (memto.remove(key) != null) {
            fileService.saveFile(memto);
        }
    }
}
