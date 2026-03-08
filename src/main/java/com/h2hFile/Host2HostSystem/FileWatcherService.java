package com.h2hFile.Host2HostSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class FileWatcherService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    final int pick_time= 30000;
    private final String INPUT_DIR = "D:\\intellij Projects\\H2hUploadProcessinSystem\\h2hInput";

    @Scheduled(fixedDelay = pick_time)
    public void checkForFiles() throws IOException {

        File folder = new File(INPUT_DIR);
        File[] files = folder.listFiles();

        if (files == null) return;

        for (File file : files) {
            System.out.println("Hello man "+file.getAbsolutePath());
            kafkaTemplate.send("file-upload-topic", file.getAbsolutePath());
            System.out.println("Hello man ");
        }
        System.out.println("Pushed filesssssss Akshay");
    }
}