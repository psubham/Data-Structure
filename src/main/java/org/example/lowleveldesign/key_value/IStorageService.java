package org.example.lowleveldesign.key_value;

import java.util.concurrent.ConcurrentHashMap;

public interface IStorageService {
    ConcurrentHashMap<String, String> loadFile();
    void saveFile(ConcurrentHashMap<String, String> memto);
}

