package org.example.lowleveldesign.key_value;

public class StorageServiceFactory {
    public static IStorageService getService(String storageType) {
        switch (storageType.toLowerCase()) {
            case "database":
                return new DbService();
            default:
                return new PropertyFileService(); // Default to properties file
        }
    }
}
