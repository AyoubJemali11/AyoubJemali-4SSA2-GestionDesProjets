package tn.esprit.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration(proxyBeanMethods = false)
public class WebCorsConfiguration implements WebMvcConfigurer {

    private final String[] allowedOrigins;

    public WebCorsConfiguration(
            @Value("${app.cors.allowed-origins:http://localhost:4200,http://127.0.0.1:4200}") String[] allowedOrigins) {
        this.allowedOrigins = allowedOrigins;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        for (String resource : List.of("entreprise", "equipe", "projet", "projet-detaille")) {
            registry.addMapping("/" + resource + "/**")
                    .allowedOrigins(allowedOrigins)
                    .allowedMethods("GET", "HEAD", "POST", "PUT", "DELETE");
        }
    }
}
