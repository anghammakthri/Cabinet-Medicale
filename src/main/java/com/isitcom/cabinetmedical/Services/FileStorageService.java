package com.isitcom.cabinetmedical.Services;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${file.upload-dir:uploads/images}")
    private String uploadDir;

    private Path fileStorageLocation;

    @PostConstruct
    public void init() {
        try {
            this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(this.fileStorageLocation);
            System.out.println("Dossier de stockage créé : " + this.fileStorageLocation);
        } catch (Exception ex) {
            throw new RuntimeException("Impossible de créer le dossier de stockage des fichiers.", ex);
        }
    }

    public String storeFile(MultipartFile file, String subDirectory) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("Le fichier est vide");
        }
        Path subDirPath = this.fileStorageLocation.resolve(subDirectory);
        if (!Files.exists(subDirPath)) {
            Files.createDirectories(subDirPath);
            System.out.println("Sous-dossier créé : " + subDirPath);
        }
        String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
        String fileExtension = FilenameUtils.getExtension(originalFileName);
        if (!isValidImageExtension(fileExtension)) {
            throw new IOException("Type de fichier non autorisé. Formats acceptés : jpg, jpeg, png, gif, webp");
        }
        String newFileName = UUID.randomUUID().toString() + "." + fileExtension;

        try {
            Path targetLocation = subDirPath.resolve(newFileName);
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, targetLocation, StandardCopyOption.REPLACE_EXISTING);
            }
            String relativePath = "/uploads/images/" + subDirectory + "/" + newFileName;
            System.out.println(" Fichier uploadé : " + relativePath);
            return relativePath;

        } catch (IOException ex) {
            System.err.println(" Erreur lors du stockage du fichier : " + ex.getMessage());
            throw new IOException("Impossible de stocker le fichier " + newFileName, ex);
        }
    }

    public void deleteFile(String fileUrl) {
        if (fileUrl == null || fileUrl.isEmpty()) {
            return;
        }
        if (fileUrl.startsWith("/images/")) {
            return;
        }
        try {
            String relativePath = fileUrl.replace("/uploads/images/", "");
            Path filePath = this.fileStorageLocation.resolve(relativePath).normalize();
            if (!filePath.startsWith(this.fileStorageLocation)) {
                System.err.println("Tentative d'accès à un fichier en dehors du répertoire de stockage");
                return;
            }
            Files.deleteIfExists(filePath);
            System.out.println("🗑Fichier supprimé : " + filePath);

        } catch (IOException e) {
            System.err.println("Erreur lors de la suppression du fichier : " + e.getMessage());
        }
    }

    public boolean isImageFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return false;
        }

        String contentType = file.getContentType();
        if (contentType == null) {
            return false;
        }
        return contentType.startsWith("image/");
    }

    private boolean isValidImageExtension(String extension) {
        if (extension == null || extension.isEmpty()) {
            return false;
        }
        String ext = extension.toLowerCase();
        return ext.equals("jpg") || ext.equals("jpeg") ||
                ext.equals("png") || ext.equals("gif") ||
                ext.equals("webp");
    }
}