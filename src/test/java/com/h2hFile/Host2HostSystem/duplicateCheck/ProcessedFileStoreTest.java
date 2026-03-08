package com.h2hFile.Host2HostSystem.duplicateCheck;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProcessedFileStoreTest {

    @Test
    void testMarkProcessed() {

        ProcessedFileStore store = new ProcessedFileStore();

        String checksum = "abc123";

        store.markProcessed(checksum);

        assertTrue(store.isAlreadyProcessed(checksum));
    }
}