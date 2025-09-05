package com.example.test.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@ToString @EqualsAndHashCode(of = "id")
@SuperBuilder
public class PostVO {
    private Long id;
    private String postTitle;
    private String postContent;
}
