package com.sober.dto.request;

import com.sober.model.ForumPost;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ForumPostRequest {
    @NotBlank
    private String title;
    @NotBlank
    private String content;
    private ForumPost.PostCategory category;
}