package com.dukaan;
import org.springframework.boot.*;import org.springframework.boot.autoconfigure.*;import org.springframework.context.annotation.Bean;import org.springframework.web.servlet.config.annotation.*;
@SpringBootApplication public class DukaanApplication { public static void main(String[] a){SpringApplication.run(DukaanApplication.class,a);} @Bean WebMvcConfigurer cors(){return new WebMvcConfigurer(){public void addCorsMappings(CorsRegistry r){r.addMapping("/api/**").allowedOrigins("*").allowedMethods("*");}};} }
