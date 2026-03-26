package esun.backend.repo;

import esun.backend.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    List<Comment> findByPostPostIdOrderByCreatedAtAsc(Integer postId);

    int countByPostPostId(Integer postId);
}
