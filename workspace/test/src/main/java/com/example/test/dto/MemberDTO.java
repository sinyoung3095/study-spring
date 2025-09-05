package com.example.test.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Getter @Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode(of = "id")
public class MemberDTO {
    private Long id;
    private String memberName;
    private String memberEmail;
    private String createdDate;
    private String updatedDate;

}
