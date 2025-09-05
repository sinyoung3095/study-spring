package com.example.test.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Getter@Setter
@ToString @EqualsAndHashCode(of = "id")
@NoArgsConstructor
public class PostDTO {
    private Long id;
    private String postTitle;
    private String postContent;
    private String createdDate;
    private String updatedDate;
}
