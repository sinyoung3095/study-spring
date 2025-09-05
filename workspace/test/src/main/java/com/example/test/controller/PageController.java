package com.example.test.controller;

import ch.qos.logback.core.model.Model;
import com.example.test.domain.MemberVO;
import com.example.test.dto.MemberDTO;
import com.example.test.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/test/**")
@Slf4j
@RequiredArgsConstructor
public class PageController {
private final MemberMapper memberMapper;

    @GetMapping("page")
    public String page() {
        return "/test/page";
    }

    @PostMapping("page")
    public void goJoin(MemberDTO memberDTO) {
        MemberVO memberVO = MemberVO.builder()
                .memberName(memberDTO.getMemberName())
                .memberEmail(memberDTO.getMemberEmail())
                .build();
        log.info(memberVO.toString());

        memberMapper.join(memberVO);
    }


}
