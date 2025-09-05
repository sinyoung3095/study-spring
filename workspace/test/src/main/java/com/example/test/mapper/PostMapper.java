package com.example.test.mapper;

import com.example.test.domain.PostVO;
import com.example.test.dto.PostDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface PostMapper {
    public void write(PostVO postVO);
    public void change(PostDTO postDTO);
    public PostDTO find(PostDTO postDTO);
    public List<PostDTO> findAll();
}
