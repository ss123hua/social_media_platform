package esun.backend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private static final String[] WHITE_LIST = {
            "/api/auth/**",      // 註冊、登入
            "/uploads/**",       // 讓前端可以直接讀取圖片檔案
            "/error",            // Spring Boot 預設錯誤路徑
            "/favicon.ico"
    };

    private static final String[] READ_ONLY_WHITE_LIST = {
            "/api/posts/**",     // 看貼文列表、貼文詳情
            "/api/comments/**"   // 看留言列表
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 啟用 CORS 並套用 WebConfig 的設定
                .cors(Customizer.withDefaults())
                // 🚩 必須關閉 CSRF，否則 Vue 的 POST 請求會被 403/401 拒絕
                .csrf(csrf -> csrf.disable())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(WHITE_LIST).permitAll()
                        .requestMatchers(HttpMethod.GET, READ_ONLY_WHITE_LIST).permitAll()
                        // 其他所有請求都必須登入後才能存取
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}