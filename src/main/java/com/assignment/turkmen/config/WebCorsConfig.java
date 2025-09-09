package com.assignment.turkmen.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebCorsConfig {


    /**
     * Configures global CORS (Cross-Origin Resource Sharing) settings for the application.
     *
     * - Allows all origins (`allowedOrigins("*")`) to access the application.
     * - Permits HTTP methods: GET, POST, PUT, PATCH, DELETE, and OPTIONS.
     * - Applies the CORS policy to all endpoints (`addMapping("/**")`).
     *
     * This configuration is useful for enabling cross-origin requests in development
     * environments or when the application needs to be accessed from different domains.
     *
     * Note: Allowing all origins and methods is not recommended for production environments
     * due to security concerns. It is better to restrict origins and methods as needed.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedMethods("GET","POST","PUT","PATCH","DELETE","OPTIONS")
                        .allowedOrigins("*");
            }
        };
    }
}
