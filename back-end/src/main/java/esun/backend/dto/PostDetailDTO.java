package esun.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostDetailDTO {
    private Integer postId;
    private String title;
    private String content;
    private String image;
    private Integer likeCount;
    private LocalDateTime createdAt;
    private Integer commentCount;
    private UserInfo user;

    @Data
    @AllArgsConstructor
    public static class UserInfo {
        private Integer userId;
        private String userName;
    }
}
