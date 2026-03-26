package esun.backend.service;

import esun.backend.dto.CommentDTO;
import esun.backend.entity.Comment;
import esun.backend.entity.Post;
import esun.backend.entity.User;
import esun.backend.repo.CommentRepository;
import esun.backend.repo.PostRepository;
import esun.backend.repo.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PostRepository postRepository;

    // 新增留言
    @Transactional
    public ResponseEntity<?> createComment(Integer postId, String content, String phone) {
        User user = userRepository.findByPhone(phone).orElse(null);
        Post post = postRepository.findById(postId).orElse(null);

        if (user == null || post == null) {
            return ResponseEntity.badRequest().body("用戶或貼文不存在");
        }

        Comment comment = new Comment();
        comment.setUser(user);
        comment.setPost(post);
        comment.setContent(content);

        commentRepository.save(comment);
        return ResponseEntity.ok("留言成功");
    }

    // 取得留言清單
    public List<CommentDTO> getCommentsByPostId(Integer postId) {
        List<Comment> comments = commentRepository.findByPostPostIdOrderByCreatedAtAsc(postId);

        return comments.stream().map(c -> {
            CommentDTO dto = new CommentDTO();
            dto.setCommentId(c.getCommentId());
            dto.setContent(c.getContent());
            dto.setCreatedAt(c.getCreatedAt());
            dto.setUserName(c.getUser().getUserName());
            return dto;
        }).collect(Collectors.toList());
    }
}
