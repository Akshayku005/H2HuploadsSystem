package com.h2hFile.Host2HostSystem.duplicateCheck;

import java.security.MessageDigest;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileChecksumUtil {

    public static String generateChecksum(Path path) throws Exception {
        byte[] fileBytes = Files.readAllBytes(path);

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(fileBytes);

        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}