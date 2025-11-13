package com.swetlox_app.swetlox.service;

import com.swetlox_app.swetlox.allenum.MediaType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Primary
@ConditionalOnProperty(name = "cloudinary.mock", havingValue = "true", matchIfMissing = true)
@Slf4j
public class MockCloudService extends CloudService {
    
    private static final String UPLOAD_DIR = "uploads";
    
    public MockCloudService() {
        super(null);
        // Create uploads directory if it doesn't exist
        try {
            Files.createDirectories(Paths.get(UPLOAD_DIR));
        } catch (IOException e) {
            log.error("Failed to create upload directory", e);
        }
    }
    
    @Override
    public Map upload(MultipartFile file, MediaType mediaType) throws IOException {
        log.info("Using Mock Cloud Service for file upload");
        
        // Generate unique filename
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null && originalFilename.contains(".") 
            ? originalFilename.substring(originalFilename.lastIndexOf("."))
            : "";
        String filename = UUID.randomUUID().toString() + extension;
        
        // Save file locally
        Path filepath = Paths.get(UPLOAD_DIR, filename);
        Files.write(filepath, file.getBytes());
        
        // Return mock response similar to Cloudinary
        Map<String, Object> response = new HashMap<>();
        response.put("public_id", filename);
        response.put("version", System.currentTimeMillis());
        response.put("signature", UUID.randomUUID().toString());
        response.put("width", 1024);
        response.put("height", 768);
        response.put("format", extension.replace(".", ""));
        response.put("resource_type", mediaType.toString().toLowerCase());
        response.put("created_at", System.currentTimeMillis());
        response.put("bytes", file.getSize());
        response.put("type", "upload");
        response.put("url", "http://localhost:9000/swetlox/uploads/" + filename);
        response.put("secure_url", "https://localhost:9000/swetlox/uploads/" + filename);
        
        log.info("File saved locally: {}", filepath);
        return response;
    }
}
