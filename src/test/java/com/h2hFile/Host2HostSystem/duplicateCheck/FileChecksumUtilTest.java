package com.h2hFile.Host2HostSystem.duplicateCheck;

import org.junit.jupiter.api.Test;
import java.io.File;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

class FileChecksumUtilTest {

    @Test
    void testChecksumGeneration() throws Exception {

        File file = File.createTempFile("checksum", ".txt");
        Files.write(file.toPath(), "HELLO".getBytes());

        String checksum = FileChecksumUtil.generateChecksum(file.toPath());

        assertNotNull(checksum);
        assertFalse(checksum.isEmpty());
    }
}