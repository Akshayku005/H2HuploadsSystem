package com.h2hFile.Host2HostSystem.consumers;

import com.h2hFile.Host2HostSystem.duplicateCheck.ProcessedFileStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.kafka.core.KafkaTemplate;

import java.io.File;
import java.nio.file.Files;

import static org.mockito.Mockito.*;

class FileProcessorConsumerTest {

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @Mock
    private ProcessedFileStore processedFileStore;

    @InjectMocks
    private FileProcessorConsumer fileProcessorConsumer;

    private String testFilePath;

    @BeforeEach
    void setup() throws Exception {

        org.mockito.MockitoAnnotations.openMocks(this);

        File file = File.createTempFile("testFile", ".txt");
        Files.write(file.toPath(), "SUCCESS DATA".getBytes());

        testFilePath = file.getAbsolutePath();
    }

    @Test
    void testProcessFileSuccess() {

        fileProcessorConsumer.processFile(testFilePath);

        verify(kafkaTemplate, times(1))
                .send("output-topic", testFilePath);

     //   verify(processedFileStore, times(1))
        //        .markProcessed(anyString());
    }

    @Test
    void testProcessFileFailure() throws Exception {

        File file = File.createTempFile("testFile2", ".txt");
        Files.write(file.toPath(), "FAILED DATA".getBytes());

        String path = file.getAbsolutePath();

        fileProcessorConsumer.processFile(path);

        verify(kafkaTemplate, times(1))
                .send("Failed-output-topic", path);

        verify(processedFileStore, times(1))
                .markProcessed(anyString());
    }
}
