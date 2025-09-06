package com.mooi.service.file.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.Objects;

@Service
public class FileStorageService {

    private final Path basePath;

    public FileStorageService(@Value("${file.storage.path:/app/storage}") String basePath) throws IOException {
        this.basePath = Path.of(basePath);
        Files.createDirectories(this.basePath); 
    }

    public String store(MultipartFile file, String folder) throws IOException {
        String original = StringUtils.cleanPath(
            Objects.requireNonNullElse(file.getOriginalFilename(), "file")
        );
        // String original = StringUtils.cleanPath(file.getOriginalFilename() != null ? file.getOriginalFilename() : "file");
        String safeOriginal = original.replaceAll("[^a-zA-Z0-9._-]", "_");
        String id = UUID.randomUUID() + (safeOriginal.isEmpty() ? "" : ("-" + safeOriginal));
        Path targetDir = (folder != null && !folder.isBlank()) ? basePath.resolve(folder) : basePath;
        Files.createDirectories(targetDir);
        Path target = targetDir.resolve(id);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        return id;
    }

    public File resolve(String id, String folder) {
        Path targetDir = (folder != null && !folder.isBlank()) ? basePath.resolve(folder) : basePath;
        return targetDir.resolve(id).toFile();
    }

    public MediaType probeMediaType(File file) {
        try {
            String type = Files.probeContentType(file.toPath());
            if (type != null) {
                return MediaType.parseMediaType(type);
            }
        } catch (IOException ignored) {}
        return MediaType.APPLICATION_OCTET_STREAM;
    }
}
