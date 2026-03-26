package esun.backend.repo;

import esun.backend.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {

    List<Post> findAllByOrderByCreatedAtDesc();

    List<Post> findByUserUserId(Integer userId);
}
