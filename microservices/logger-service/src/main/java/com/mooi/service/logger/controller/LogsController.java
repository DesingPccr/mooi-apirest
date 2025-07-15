package com.mooi.service.logger.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/logs")
public class LogsController {

//    private static final Path LOGS_BASE_PATH = Paths.get("logs"); // o absoluta si prefieres
    private static final Path LOGS_BASE_PATH = Paths.get("/app/logs");

    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/folders")
    public List<String> getLogFolders() throws IOException {
        return Files.list(LOGS_BASE_PATH)
                .filter(Files::isDirectory)
                .map(path -> path.getFileName().toString())
                .collect(Collectors.toList());
    }

    @GetMapping("/files/{folder}")
    public List<String> getLogFiles(@PathVariable String folder) throws IOException {
        Path folderPath = LOGS_BASE_PATH.resolve(folder);
        if (!Files.exists(folderPath) || !Files.isDirectory(folderPath)) {
            throw new FileNotFoundException("Folder not found: " + folder);
        }
        return Files.list(folderPath)
                .filter(Files::isRegularFile)
                .map(p -> p.getFileName().toString())
                .collect(Collectors.toList());
    }

    @GetMapping("/content/{folder}/{file}")
    public List<Map<String, Object>> getLogContent(@PathVariable String folder, @PathVariable String file) throws IOException {
        Path logFile = LOGS_BASE_PATH.resolve(folder).resolve(file);
        if (!Files.exists(logFile)) {
            throw new FileNotFoundException("Log file not found: " + file);
        }
        return Files.readAllLines(logFile).stream()
                .map(this::parseLogLine)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    private Map<String, Object> parseLogLine(String line) {
        try {
            return objectMapper.readValue(line, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            return null;
        }
    }


//    private Map<String, Object> parseLogLine(String line) {
//        try {
//            return objectMapper.readValue(line, Map.class);
//        } catch (Exception e) {
//            return null;
//        }
//    }
}
