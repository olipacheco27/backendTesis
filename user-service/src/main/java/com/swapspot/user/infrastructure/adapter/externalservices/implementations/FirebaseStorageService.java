package com.swapspot.user.infrastructure.adapter.externalservices.implementations;

import com.google.cloud.storage.Bucket;
import com.google.firebase.cloud.StorageClient;
import com.swapspot.user.infrastructure.adapter.externalservices.interfaces.StorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class FirebaseStorageService implements StorageService {
    @Value("${firebase.profile-img-path}")
    String path;
    public String uploadImage(MultipartFile file) {
        try {
            byte[] compressedBytes = ImageHandler.compressImage(file, 800, 0.7f);

            // Generar nombre seguro y único
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = path + "pfp_" + timestamp + ".jpg";

            // Subir a Firebase
            Bucket bucket = StorageClient.getInstance().bucket();
            bucket.create(filename, compressedBytes, "image/jpeg");

            // Devolvés la URL pública:
            return String.format("https://firebasestorage.googleapis.com/v0/b/%s/o/%s?alt=media",
                    bucket.getName(),
                    URLEncoder.encode(filename, StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Error al subir la imagen a Firebase " + e.getMessage(), e);
        }
    }
}
