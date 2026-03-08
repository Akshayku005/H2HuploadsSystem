package com.h2hFile.Host2HostSystem.consumers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class OutputFileFailedConsumer {

    @KafkaListener(topics = "Failed-output-topic", groupId = "h2h-output-group")
    public void generateFailedOutput(String filePath) {

        try {
            File originalFile = new File(filePath);

            String outputContent = "Failed SUCCESS";

            String outputFileName = originalFile.getName();

            Files.write(Paths.get("D:\\intellij Projects\\H2hUploadProcessinSystem\\FailedFile\\" + outputFileName),
                    outputContent.getBytes());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}