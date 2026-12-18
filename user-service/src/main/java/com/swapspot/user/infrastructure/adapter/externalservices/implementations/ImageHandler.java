package com.swapspot.user.infrastructure.adapter.externalservices.implementations;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ImageHandler {
    public static byte[] compressImage(MultipartFile file, int maxSize, float quality){
        BufferedImage image = null;
        try {
            image = ImageIO.read(file.getInputStream());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Thumbnails.of(image)
                    .size(maxSize, maxSize)
                    .outputFormat("jpg")
                    .outputQuality(quality)
                    .toOutputStream(outputStream);
            byte[] compressedBytes = outputStream.toByteArray();
            return compressedBytes;
        } catch (IOException e) {
            throw new RuntimeException("Error al leer la imagen");
        }
    };
    public static void validateImage(MultipartFile file){
        // ️Validar el tipo
        List<String> allowedTypes = List.of("image/jpeg", "image/png", "image/webp");
        if (!allowedTypes.contains(file.getContentType())) {
            throw new IllegalArgumentException("Tipo de archivo no permitido. Sólo jpg, png o webp.");
        }

        // Verificar el tamaño
        BufferedImage bimg = null;
        try {
            bimg = ImageIO.read(file.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException("No se pudo leer la imagen.", e);
        }
        int width = bimg.getWidth();
        int height = bimg.getHeight();
        if(width != height){
            throw new IllegalArgumentException("La imagen debe tener relación de aspecto 1:1 (cuadrada).");
        }
    }
}
