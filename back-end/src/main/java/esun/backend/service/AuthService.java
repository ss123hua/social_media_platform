package esun.backend.service;

import esun.backend.dto.LoginRequest;
import esun.backend.dto.RegisterRequest;
import esun.backend.entity.User;
import esun.backend.repo.UserRepository;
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

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Transactional
    public ResponseEntity<?> register(RegisterRequest req) {
        // 1. 檢查手機號是否已存在 (也可寫在 SP 內)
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
//        // 1. 透過 SP 找使用者
//        User user = userRepository.findUserByPhoneSP(req.getPhone());
//
//        if (user == null || !passwordEncoder.matches(req.getPassword(), user.getPassword())) {
//            return ResponseEntity.status(401).body("手機號碼或密碼錯誤");
//        }
//
//        // 2. 驗證成功，發放 JWT
//        String token = jwtUtils.generateToken(user.getTelephone());
//
//        Map<String, String> response = new HashMap<>();
//        response.put("token", token);
//        response.put("username", user.getUserName());

        return ResponseEntity.ok("登入成功");
    }
}