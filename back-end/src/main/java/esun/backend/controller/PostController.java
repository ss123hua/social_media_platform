package esun.backend.controller;

import esun.backend.dto.CommentDTO;
import esun.backend.dto.PostDetailDTO;
import esun.backend.entity.Post;
import esun.backend.service.CommentService;
import esun.backend.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    @Autowired
    private PostService postService;
    @Autowired
    private CommentService commentService;

    @PostMapping("/create")
    public ResponseEntity<?> createPost(
            @RequestParam("title") String title,
            @RequestParam("content") String content,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @AuthenticationPrincipal String phone) {
        System.out.println("收到發文請求，手機號碼為: " + phone);
        return postService.createPost(title, content, image, phone);
    }

    @GetMapping
    public ResponseEntity<List<PostDetailDTO>> getAllPosts() {
        List<PostDetailDTO> posts = postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPostById(@PathVariable Integer id) {
        return postService.getPostById(id);
    }

    // 取得編輯頁面所需的資料
    @GetMapping("/{postId}/edit")
    public ResponseEntity<?> getUpdatePostDetail(
            @PathVariable Integer postId,
            @AuthenticationPrincipal String phone) {

        return postService.getEditDetail(postId, phone);
    }

    // 更新貼文
    @PutMapping("/{postId}")
    public ResponseEntity<?> updatePost(
            @PathVariable Integer postId,
            @RequestParam("title") String title,
            @RequestParam("content") String content,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @AuthenticationPrincipal String phone) throws IOException {
        return postService.updatePost(postId, title, content, image, phone);
    }

    // 刪除貼文
    @DeleteMapping("/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Integer postId, @AuthenticationPrincipal String phone) {
        return postService.deletePost(postId, phone);
    }

    // 新增留言
    @PostMapping("/{postId}/comments")
    public ResponseEntity<?> createComment(
            @PathVariable Integer postId,
            @RequestBody Map<String, String> req,
            @AuthenticationPrincipal String phone) {

        String content = req.get("content");

        if (content == null || content.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("留言內容不能為空");
        }

        return commentService.createComment(postId, content, phone);
    }

    // 取得留言清單
    @GetMapping("/{postId}/comments")
    public ResponseEntity<List<CommentDTO>> getCommentList(@PathVariable("postId") Integer postId) {
        return ResponseEntity.ok(commentService.getCommentsByPostId(postId));
    }
}
