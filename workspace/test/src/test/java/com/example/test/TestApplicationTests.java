package com.example.test;

import com.example.test.domain.PostVO;
import com.example.test.dto.MemberDTO;
import com.example.test.dto.PostDTO;
import com.example.test.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@RequiredArgsConstructor
@Slf4j
class TestApplicationTests {
    @Autowired
    private PostMapper  postMapper;
    @Autowired
    private PostDTO postDTO;

    @Test
    public void TestChange(){
        postDTO.setId(7L);
        postDTO.setPostTitle("수정");
        postDTO.setPostContent("수정 내역");
        postMapper.change(postDTO);
    }
    @Test
    public void TestFind(){
        postDTO.setId(7L);
        log.info(postMapper.find(postDTO).toString());
    }
    @Test
    public void TestFindAll(){
        postMapper.findAll().forEach((data)->{System.out.println(data);});
    }


}
