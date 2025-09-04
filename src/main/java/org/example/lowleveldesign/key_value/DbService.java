package org.example.lowleveldesign.key_value;

import java.util.concurrent.ConcurrentHashMap;

public class DbService implements IStorageService {
    @Override
    public ConcurrentHashMap<String, String> loadFile() {
        return null;
    }

    @Override
    public void saveFile(ConcurrentHashMap<String, String> memto) {

    }
}
