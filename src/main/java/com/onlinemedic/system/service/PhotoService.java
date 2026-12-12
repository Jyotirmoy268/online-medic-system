package com.onlinemedic.system.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class PhotoService {

    @Value("${app.upload.dir}")
    private String uploadDir;


    public String savePhoto(MultipartFile file)
            throws IOException {

        if (file.isEmpty()) {
            throw new IOException("Please select a photo!");
        }

        if (file.getSize() > 2 * 1024 * 1024) {
            throw new IOException("Photo must be under 2 MB!");
        }

        String type = file.getContentType();

        if (!"image/jpeg".equals(type)
                && !"image/png".equals(type)) {

            throw new IOException("Only JPG and PNG are allowed!");
        }

        BufferedImage image =
                ImageIO.read(file.getInputStream());

        if (image == null) {
            throw new IOException("Invalid image!");
        }

        String filename = UUID.randomUUID() + ".png";

        Path folder = Paths.get(uploadDir);

        Files.createDirectories(folder);

        ImageIO.write(image, "png",
                folder.resolve(filename).toFile());

        return filename;
    }


    public void deletePhoto(String filename)
            throws IOException {

        if (filename != null && !filename.isBlank()) {

            Files.deleteIfExists(
                    Paths.get(uploadDir).resolve(filename));
        }
    }


    public Path getPhoto(String filename) {

        return Paths.get(uploadDir).resolve(filename);
    }
}