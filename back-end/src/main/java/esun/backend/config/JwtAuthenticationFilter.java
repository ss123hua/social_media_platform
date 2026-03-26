package esun.backend.config;

import esun.backend.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String jwt = authHeader.substring(7); // 裁掉 "Bearer " 字串
            String phone = jwtUtils.validateTokenAndGetPhone(jwt);

            // 3. 如果 Token 解析成功 (phone 不為 null) 且目前尚未通過驗證
            if (phone != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 建立一個代表該使用者的驗證物件
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(phone, null, new ArrayList<>());

                // 把驗證資訊存入 SecurityContext，這樣後端就認得你是誰了
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // 4. 繼續往下走 (進到 Controller)
        filterChain.doFilter(request, response);
    }
}