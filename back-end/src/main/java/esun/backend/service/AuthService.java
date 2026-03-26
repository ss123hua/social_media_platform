package esun.backend.service;

import esun.backend.dto.LoginRequest;
import esun.backend.dto.RegisterRequest;
import esun.backend.entity.User;
import esun.backend.repo.UserRepository;
import esun.backend.utils.JwtUtils;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    private JwtUtils jwtUtils;

    @Transactional
    public ResponseEntity<?> register(RegisterRequest req) {
        // 1. 檢查手機號是否已存在
        if (userRepository.existsByPhone(req.getPhone())) {
            return ResponseEntity.badRequest().body("手機號碼已存在");
        }

        // 2. 建立 User Entity 物件並填充資料
        User newUser = new User();
        newUser.setUserName(req.getUsername());
        newUser.setEmail(req.getEmail());
        newUser.setPhone(req.getPhone());
        newUser.setPassword(passwordEncoder.encode(req.getPassword()));
        userRepository.save(newUser);

        return ResponseEntity.ok("註冊成功");
    }

    public ResponseEntity<?> login(LoginRequest req) {
        User user = userRepository.findByPhone(req.getPhone()).orElse(null);

        if (user == null) {
            return ResponseEntity.status(401).body("手機號碼不存在");
        }

        if (passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            String token = jwtUtils.generateToken(user.getPhone());

            Map<String, Object> response = new HashMap<>();
            response.put("message", "登入成功");

            Map<String, Object> userData = new HashMap<>();
            userData.put("token", token);
            userData.put("userId", user.getUserId());
            userData.put("userName", user.getUserName());
            userData.put("phone", user.getPhone());

            response.put("user", userData);

            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(401).body("密碼錯誤");
    }
}