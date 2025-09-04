package org.example.lowleveldesign.key_value;

import java.io.*;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public class PropertyFileService implements IStorageService {
    //todo make it configurable
    private String keyValueFile = "keyValue.properties";
    private ConcurrentHashMap<String, String> memto;
    public PropertyFileService() {
        this.memto = new ConcurrentHashMap<>();
    }

    @Override
    public ConcurrentHashMap<String, String> loadFile() {
        Properties properties= new Properties();
        try(InputStream fileInputStream = new FileInputStream(keyValueFile)) {
            properties.load(fileInputStream);
            properties.forEach((key, value)->memto.put((String)key, (String)value));
        } catch (FileNotFoundException e) {
            System.err.println("Warning: File not found, starting with an empty store.");
        } catch (IOException e) {
            throw new UncheckedIOException("Error reading file: " + keyValueFile, e);
        }
        return memto;
    }

    @Override
    public void saveFile(ConcurrentHashMap<String, String> memto) {
        Properties properties = new Properties();
        properties.putAll(memto);
        try (OutputStream output = new FileOutputStream(keyValueFile)) {
            properties.store(output, "Key-Value Store");
        } catch (IOException e) {
            throw new UncheckedIOException("Error saving file: " + keyValueFile, e);
        }
    }
}
