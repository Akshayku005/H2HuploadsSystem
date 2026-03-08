package com.h2hFile.Host2HostSystem.consumers;

import com.h2hFile.Host2HostSystem.duplicateCheck.FileChecksumUtil;
import com.h2hFile.Host2HostSystem.duplicateCheck.ProcessedFileStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileProcessorConsumer {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @Autowired
    private ProcessedFileStore processedFileStore;
    @KafkaListener(topics = "file-upload-topic", groupId = "h2h-group")
    public void processFile(String filePath) {

        try {
            File file = new File(filePath);

            if (!file.exists()) return;

            String content = new String(Files.readAllBytes(file.toPath()));
            //Path path = file.toPath();
            // STEP 1: Generate checksum
            String checksum = FileChecksumUtil.generateChecksum(Path.of(filePath));
            System.out.println("checksum::  "+checksum);
//            // STEP 2: Check duplicate
//            if (processedFileStore.isAlreadyProcessed(checksum)) {
//                System.out.println("Duplicate file detected. Skipping...");
//                return;
//            }
            if (content.contains("SUCCESS")) {
                // send to next topic
                kafkaTemplate.send("output-topic", filePath);
            }else{

                kafkaTemplate.send("Failed-output-topic", filePath);
            }
            Path outputDirPath = Paths.get(filePath);
            // Move file to processed folder
            System.out.println(file.toPath()+ "  >> Move  >> D:\\intellij Projects\\H2hUploadProcessinSystem\\processed\\"+file.getName());

            if(file.exists()){
            Files.move(file.toPath(),
                    Paths.get("D:\\intellij Projects\\H2hUploadProcessinSystem\\processed\\" + file.getName()),
                    StandardCopyOption.REPLACE_EXISTING);
            System.out.println(">>>>>>>>>>>>>>>>>>> "+file.exists());

            }



            // STEP 3: Mark processed
            processedFileStore.markProcessed(checksum);
            System.out.println("File moved to processed ....");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}