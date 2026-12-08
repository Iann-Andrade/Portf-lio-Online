
package com.portifolio.dev_iann.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AssetController {

    @GetMapping("/css/{*path}")
    public ResponseEntity<Resource> css(@PathVariable String path) {
        return serve("css/" + cleanPath(path), MediaType.valueOf("text/css"));
    }

    @GetMapping("/js/{*path}")
    public ResponseEntity<Resource> js(@PathVariable String path) {
        return serve("js/" + cleanPath(path), MediaType.valueOf("application/javascript"));
    }

    @GetMapping("/img/{*path}")
    public ResponseEntity<Resource> img(@PathVariable String path) {
        String filePath = "img/" + cleanPath(path);

        Resource resource = new ClassPathResource(filePath);

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        MediaType mediaType = MediaTypeFactory
                .getMediaType(resource)
                .orElse(MediaType.APPLICATION_OCTET_STREAM);

        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(resource);
    }

    private ResponseEntity<Resource> serve(String path, MediaType type) {
        Resource resource = new ClassPathResource(path);

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(type)
                .body(resource);
    }

    private String cleanPath(String path) {
        String cleaned = path.startsWith("/") ? path.substring(1) : path;

        if (cleaned.contains("..") || cleaned.contains("\\")) {
            throw new IllegalArgumentException("Caminho inválido");
        }

        return cleaned;
    }
}
