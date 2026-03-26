package esun.backend.service;

import esun.backend.dto.PostDetailDTO;
import esun.backend.entity.Post;
import esun.backend.entity.User;
import esun.backend.repo.CommentRepository;
import esun.backend.repo.PostRepository;
import esun.backend.repo.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CommentRepository commentRepository;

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
        Path uploadPath = Paths.get("uploads").toAbsolutePath().normalize();
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        String originalName = file.getOriginalFilename();
        String ext = (originalName != null && originalName.contains("."))
                ? originalName.substring(originalName.lastIndexOf("."))
                : ".jpg";

        String fileName = UUID.randomUUID().toString() + ext;

        // 使用 try-with-resources 確保 InputStream 關閉
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
        }

        return fileName;
    }

    public List<PostDetailDTO> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        return posts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ResponseEntity<?> getPostById(Integer id) {
        return postRepository.findById(id)
                .map(post -> {
                    PostDetailDTO dto = convertToDTO(post);
                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    private PostDetailDTO convertToDTO(Post post) {
        PostDetailDTO dto = new PostDetailDTO();
        dto.setPostId(post.getPostId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setImage(post.getImage());
        dto.setLikeCount(post.getLikeCount());
        dto.setCreatedAt(post.getCreatedAt());

        int count = commentRepository.countByPostPostId(post.getPostId());
        dto.setCommentCount(count);

        // 只封裝 User 的 ID 和 Name
        dto.setUser(new PostDetailDTO.UserInfo(
                post.getUser().getUserId(),
                post.getUser().getUserName()
        ));
        return dto;
    }

    public ResponseEntity<?> getEditDetail(Integer postId, String phone) {
        return postRepository.findById(postId)
                .map(post -> {
                    // 檢查 Token (phone) 是否屬於這個作者
                    if (!post.getUser().getPhone().equals(phone)) {
                        return ResponseEntity.status(403).body("權限不足：Token 驗證失敗");
                    }

                    return ResponseEntity.ok(convertToDTO(post));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Transactional
    public ResponseEntity<?> updatePost(Integer postId, String title, String content, MultipartFile image, String phone) throws IOException {
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("找不到文章"));

        if (!post.getUser().getPhone().equals(phone)) {
            return ResponseEntity.status(403).body("權限不足");
        }

        post.setTitle(title);
        post.setContent(content);

        if (image != null && !image.isEmpty()) {
            if (post.getImage() != null) {
                deletePhysicalFile(post.getImage());
            }

            String fileName = saveImageToDisk(image);
            post.setImage("/uploads/" + fileName);
        }

        postRepository.save(post);
        return ResponseEntity.ok("更新成功");
    }

    @Transactional
    public ResponseEntity<?> deletePost(Integer postId, String phone) {
        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) return ResponseEntity.notFound().build();

        if (!post.getUser().getPhone().equals(phone)) {
            return ResponseEntity.status(403).body("權限不足");
        }

        // 刪除前先移除實體檔案，避免產生孤兒檔案
        if (post.getImage() != null) {
            deletePhysicalFile(post.getImage());
        }

        postRepository.delete(post);
        return ResponseEntity.ok("刪除成功");
    }

    // 刪除硬碟檔案
    private void deletePhysicalFile(String imagePath) {
        try {
            // 去掉開頭的 /uploads/ 轉換成實際路徑
            Path path = Paths.get(imagePath.substring(1));
            Files.deleteIfExists(path);
        } catch (IOException e) {
            System.err.println("檔案刪除失敗: " + e.getMessage());
        }
    }
}