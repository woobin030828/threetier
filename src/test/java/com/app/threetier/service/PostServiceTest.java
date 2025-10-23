package com.app.threetier.service;

import com.app.threetier.domain.vo.PostVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class PostServiceTest {

    @Autowired
    private PostService postService;

    public Long persnalUserId = 3L;

    @Test
    public void testWritePost() {
        PostVO postVO = new PostVO();
        postVO.setMemberId(persnalUserId);
        postVO.setPostTitle("첫번째 글!");
        postVO.setPostContent("테스트 글!");

        Long id = postService.writePost(postVO);
        log.info("id: {}", id);
    }

    @Test
    public void testUpdatePost() {

        for (int i = 0; i < 50; i++) {
            PostVO postVO = new PostVO();
            postVO.setMemberId(persnalUserId);
            postVO.setPostTitle(i + "번째 글");
            postVO.setPostContent(i + "번째 내용");

            postService.writePost(postVO);
        }
    }

    @Test
    public void testDeletePost() {
        postService.deletePost(2L);
    }

    @Test
    public void testUpdatePostReadCount() {
        postService.updatePostReadCount(5L);
    }

    @Test
    public void testSelectPost() {

        log.info("selectPost: {}", postService.selectPost(6L));
    }

    @Test
    public void testSelectAllPost() {
        log.info("selectAllPost: {}", postService.selectAllPost());
    }

    @Test
    public void updateTest(){
        PostVO postVO = new PostVO();
        postVO.setId(5L);
        postVO.setPostTitle("첫번째 글인데");
        postVO.setPostContent("편집된 글");

        postService.updatePost(postVO);
    }
}
