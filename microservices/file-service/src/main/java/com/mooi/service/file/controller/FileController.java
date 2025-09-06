package com.mooi.service.file.controller;

import com.mooi.service.file.dto.ConfigFileCreateRequest;
import com.mooi.service.file.model.ConfigFile;
import com.mooi.service.file.repository.ConfigFileRepository;
import com.mooi.service.file.service.FileStorageService;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;

import java.io.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/media")
public class FileController {

    Logger logger = org.slf4j.LoggerFactory.getLogger(FileController.class);

    private final FileStorageService storage;
    private final ConfigFileRepository configFileRepository;

    @Value("${file.cdn.cacheSeconds:31536000}")
    private long cacheSeconds;

    public FileController(FileStorageService storage, ConfigFileRepository configFileRepository) {
        this.storage = storage;
        this.configFileRepository = configFileRepository;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> upload(
            @RequestPart("file") MultipartFile file,
            @RequestPart(value = "data", required = false) ConfigFileCreateRequest data,
            @RequestParam(value = "folder", required = false) String folder
    ) throws IOException {
        logger.info("Uploading file: name={}, size={}, contentType={}, folder={}, data={}",
                file != null ? file.getOriginalFilename() : null,
                file != null ? file.getSize() : null,
                file != null ? file.getContentType() : null,
                folder,
                data != null ? ("typeFileId=" + data.getTypeFileId() + ", businessesId=" + data.getBusinessesId() + ", usersId=" + data.getUsersId()) : "null");
        String id = storage.store(file, folder);
        logger.info("File stored successfully: id={}", id);

        // Registrar en DB si se envió DTO
        if (data != null) {
            if (data.getTypeFileId() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                        "error", "typeFileId es obligatorio"
                ));
            }
            String publicUrl = "/media/" + id + (folder != null && !folder.isBlank() ? ("?folder=" + folder) : "");
            ConfigFile entity = new ConfigFile();
            entity.setBusinessesId(data.getBusinessesId());
            entity.setUsersId(data.getUsersId());
            entity.setTypeFileId(data.getTypeFileId());
            entity.setImageUrl(publicUrl);
            configFileRepository.save(entity);
        }

        return ResponseEntity.ok(Map.of("id", id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resource> get(
            @PathVariable String id,
            @RequestParam(value = "folder", required = false) String folder,
            @RequestHeader(value = "Range", required = false) String rangeHeader
    ) throws IOException {
        logger.info("Request to GET file: id={}, folder={}, range={}", id, folder, rangeHeader);
        File file = storage.resolve(id, folder);
        if (!file.exists() || !file.isFile()) {
            logger.warn("File not found: id={}, folder={}", id, folder);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        long length = file.length();
        MediaType mediaType = storage.probeMediaType(file);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(mediaType);
        headers.setCacheControl(CacheControl.maxAge(java.time.Duration.ofSeconds(cacheSeconds)).cachePublic());
        headers.setLastModified(file.lastModified());
        String etag = '"' + Long.toHexString(file.lastModified()) + '-' + Long.toHexString(length) + '"';
        headers.setETag(etag);
        headers.set("Accept-Ranges", "bytes");

        // If no Range header, return full content
        if (rangeHeader == null || !rangeHeader.startsWith("bytes=")) {
            InputStreamResource resource = new InputStreamResource(new BufferedInputStream(new FileInputStream(file)));
            headers.setContentLength(length);
            logger.info("Serving full content: id={}, length={}, type={}", id, length, mediaType);
            return new ResponseEntity<>(resource, headers, HttpStatus.OK);
        }

        // Parse Range header (only first range supported)
        List<HttpRange> ranges = HttpRange.parseRanges(rangeHeader);
        if (ranges.isEmpty()) {
            InputStreamResource resource = new InputStreamResource(new BufferedInputStream(new FileInputStream(file)));
            headers.setContentLength(length);
            logger.warn("Invalid Range header, serving full content: id={}, range={}", id, rangeHeader);
            return new ResponseEntity<>(resource, headers, HttpStatus.OK);
        }

        HttpRange range = ranges.get(0);
        long start = range.getRangeStart(length);
        long end = range.getRangeEnd(length);
        long rangeLength = end - start + 1;

        headers.set("Content-Range", "bytes " + start + "-" + end + "/" + length);
        headers.setContentLength(rangeLength);

        InputStream inputStream = new FileInputStream(file);
        inputStream.skip(start);
        InputStream limited = new LimitedInputStream(inputStream, rangeLength);
        InputStreamResource resource = new InputStreamResource(new BufferedInputStream(limited));
        logger.info("Serving partial content: id={}, start={}, end={}, length={}, type={}", id, start, end, rangeLength, mediaType);
        return new ResponseEntity<>(resource, headers, HttpStatus.PARTIAL_CONTENT);
    }

    // Helper to limit InputStream to N bytes
    static class LimitedInputStream extends FilterInputStream {
        private long remaining;
        protected LimitedInputStream(InputStream in, long limit) {
            super(in);
            this.remaining = limit;
        }
        @Override
        public int read() throws IOException {
            if (remaining <= 0) return -1;
            int b = super.read();
            if (b != -1) remaining--;
            return b;
        }
        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            if (remaining <= 0) return -1;
            len = (int) Math.min(len, remaining);
            int read = super.read(b, off, len);
            if (read > 0) remaining -= read;
            return read;
        }
    }
}
