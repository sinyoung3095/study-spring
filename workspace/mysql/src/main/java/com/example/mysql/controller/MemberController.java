package com.example.mysql.controller;

import com.example.mysql.enumeration.Status;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/member/**")
@Slf4j
public class MemberController {
    @GetMapping("test")
    public String test(Status memberStatus){
        log.info(memberStatus.getValue());
        return "";
    }
}
