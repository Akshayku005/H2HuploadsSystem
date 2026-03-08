package com.h2hFile.Host2HostSystem.duplicateCheck;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProcessedFileStore {

    private final Set<String> processedChecksums = ConcurrentHashMap.newKeySet();

    public boolean isAlreadyProcessed(String checksum) {
        return processedChecksums.contains(checksum);
    }

    public void markProcessed(String checksum) {
        processedChecksums.add(checksum);
    }
}