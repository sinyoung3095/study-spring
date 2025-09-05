package com.example.test.controller;

import com.example.test.domain.PostVO;
import com.example.test.dto.PostDTO;
import com.example.test.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@RequiredArgsConstructor
@RequestMapping("/test/**")
@Slf4j
public class PostController {

    private final PostMapper postMapper;

    @GetMapping("/post")
    public String goPost() {
        return "/test/post";
    }
    @PostMapping("/post")
    public RedirectView write(PostDTO postDTO,Model model) {
        PostVO postVO = PostVO.builder()
                .postTitle(postDTO.getPostTitle())
                .postContent(postDTO.getPostContent())
                .build();
        postMapper.write(postVO);
        model.addAttribute("postVO", postVO);
        return new RedirectView("test/post-detail");
    }
    @GetMapping("/post-detail")
    public String goPostDetail(PostDTO postDTO) {
        return "test/post-detail";
    }

    @GetMapping("/post-select")
    public String goPostSelect() {
        return "/test/post-select";
    }

    @PostMapping("/post-select")
    public String select(PostDTO postDTO, Model model) {
        model.addAttribute("postDTO", postMapper.find(postDTO));
        return "/test/post-select-ok";
    }
    @GetMapping("/post-select-ok")
    public String toGoPostSelectOk() {
        return "/test/post-select-ok";
    }

    @GetMapping("/update")
    public String goUpdate(PostDTO postDTO, Model model) {
            postMapper.change(postDTO);
        return "/test/update";
    }

    @GetMapping("/find-all")
    public String goFindAll() {
        return "/test/find-all";
    }
    @PostMapping("/find-all")
    public RedirectView findAll( Model model) {

        return new RedirectView("/test/find-all-ok");
    }

    @GetMapping("/find-all-ok")
    public String goFindAllOk(Model model) {
        model.addAttribute("postDTO", postMapper.findAll());
        return "/test/find-all-ok";
    }


}
