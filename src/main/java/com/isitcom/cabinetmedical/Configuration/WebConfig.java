package com.isitcom.cabinetmedical.Configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir:uploads/images}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        File uploadDirFile = new File(uploadDir);
        String uploadDirPath = uploadDirFile.getAbsolutePath();
        if (!uploadDirPath.endsWith(File.separator)) {
            uploadDirPath += File.separator;
        }
        String uploadDirUrl = "file:///" + uploadDirPath.replace("\\", "/");
        registry.addResourceHandler("/uploads/images/**").addResourceLocations(uploadDirUrl).setCachePeriod(0);
        System.out.println("Configuration upload:");
        System.out.println("Chemin: " + uploadDirPath);
        System.out.println("URL: " + uploadDirUrl);
        System.out.println("Pattern: /uploads/images/**");
        registry.addResourceHandler("/images/**").addResourceLocations("classpath:/static/images/").setCachePeriod(3600);
        System.out.println("Images statiques servies depuis : classpath:/static/images/");
    }
}