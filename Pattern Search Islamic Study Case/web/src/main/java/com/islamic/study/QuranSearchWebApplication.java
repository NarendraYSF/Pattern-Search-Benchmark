package com.islamic.study;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Aplikasi Web Pencarian Al-Quran dengan Enhanced Data Types
 * 
 * Main application class untuk Spring Boot
 */
@SpringBootApplication
public class QuranSearchWebApplication {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Quran Search Web Application");
        System.out.println("  Versi 2.0 - Enhanced Data Types");
        System.out.println("========================================");
        SpringApplication.run(QuranSearchWebApplication.class, args);
    }

    /**
     * Konfigurasi CORS untuk allow frontend development
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
