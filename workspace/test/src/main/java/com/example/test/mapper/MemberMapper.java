package com.example.test.mapper;

import com.example.test.domain.MemberVO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Mapper
public interface MemberMapper {
    public void join(MemberVO memberVO);
}
