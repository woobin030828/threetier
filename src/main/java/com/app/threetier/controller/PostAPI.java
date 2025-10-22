package com.app.threetier.controller;

import com.app.threetier.domain.dto.ApiResonseDTO;
import com.app.threetier.domain.dto.PostMemberDTO;
import com.app.threetier.domain.vo.PostVO;
import com.app.threetier.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/posts/*")
@RequiredArgsConstructor
public class PostAPI {
    private final PostService postService;

    @PostMapping("write")
    public ResponseEntity<ApiResonseDTO> writePost(PostVO postVO) {
        postService.writePost(postVO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResonseDTO.of("작성 완료"));
    }

    @GetMapping("read")
    public ResponseEntity<ApiResonseDTO> readPost(Long id) {
        PostMemberDTO foundPost = postService.selectPost(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("게시글 로딩 완료", foundPost));
    }

    @GetMapping("list")
    public ResponseEntity<ApiResonseDTO> listPost() {
        List<PostMemberDTO> postList = postService.selectAllPost();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("게시글 목록 로딩 완료", postList));
    }

    @PutMapping("update")
    public ResponseEntity<ApiResonseDTO> updatePost(PostVO postVO){
        postService.updatePost(postVO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("게시글 수정 완료"));
    }

    @PutMapping("update-read-count")
    public ResponseEntity<ApiResonseDTO> updatePostReadCount(Long id){
        postService.updatePostReadCount(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("게시글 조회수 증가 완료"));
    }

    @DeleteMapping("delete")
    public ResponseEntity<ApiResonseDTO> deletePost(Long id){
        postService.deletePost(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("게시글 삭제 완료"));
    }

}
