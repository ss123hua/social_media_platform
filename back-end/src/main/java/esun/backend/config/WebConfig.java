package esun.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 允許所有路徑
                .allowedOrigins("http://localhost:8080") // Vue 前端位址
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允許的 HTTP 方法
                .allowedHeaders("*") // 允許所有的 Header
                .allowCredentials(true); // 是否允許傳送 Cookie (如果之後有需要)
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 將網址 /uploads/** 映射到專案根目錄下的 uploads 資料夾
        // 注意：file:後面接的是相對路徑或絕對路徑
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}