package esun.backend.service;

import esun.backend.entity.Post;
import esun.backend.entity.User;
import esun.backend.repo.PostRepository;
import esun.backend.repo.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public ResponseEntity<?> createPost(String title, String content, MultipartFile image, String phone) {
        try {
            // 1. 找使用者
            User user = userRepository.findByPhone(phone)
                    .orElseThrow(() -> new RuntimeException("使用者不存在"));

            Post post = new Post();
            post.setTitle(title);
            post.setContent(content);
            post.setUser(user);
            post.setLikeCount(0);

            // 2. 處理圖片
            if (image != null && !image.isEmpty()) {
                String fileName = saveImageToDisk(image);
                post.setImage("/uploads/" + fileName);
            }

            postRepository.save(post);
            return ResponseEntity.ok("發文成功");

        } catch (Exception e) {
            return ResponseEntity.status(500).body("發文失敗：" + e.getMessage());
        }
    }

    private String saveImageToDisk(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get("uploads");
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        String fileName = UUID.randomUUID().toString() + ext;

        Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
        return fileName;
    }

    public List<Post> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        // 如果你的圖片路徑需要補上後端網域，可以在這裡處理
        // posts.forEach(post -> post.setImage("http://localhost:8080" + post.getImage()));
        return posts;
    }

    // 根據 ID 取得單一貼文
    public Optional<Post> getPostById(Integer id) {
        return postRepository.findById(id);
    }}
