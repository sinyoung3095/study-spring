package com.example.test.domain;


import com.example.test.audit.period;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@ToString
@SuperBuilder
public class MemberVO extends period {
    private Long id;
    private String memberName;
    private String memberEmail;

}
