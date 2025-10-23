package com.app.threetier.service;

import com.app.threetier.domain.dto.PostMemberDTO;
import com.app.threetier.domain.vo.PostVO;
import com.app.threetier.exception.PostExecption;
import com.app.threetier.repository.PostDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class PostServicelmpl implements PostService{

    private final PostDAO postDAO;

    @Override
    public Long writePost(PostVO postVO) {
        return postDAO.writePost(postVO);
    }

    @Override
    public void updatePost(PostVO postVO) {
        postDAO.updatePost(postVO);
    }

    @Override
    public void deletePost(Long id) {
        postDAO.deletePost(id);
    }

    @Override
    public void updatePostReadCount(Long id) {
        postDAO.updatePostReadCount(id);
    }

    @Override
    public PostMemberDTO selectPost(Long id) {
        return postDAO.selectPostById(id).orElseThrow(() -> new PostExecption("존재하지 않는 글입니다."));
    }

    @Override
    public List<PostMemberDTO> selectAllPost() {
        return postDAO.selectAllPost();
    }
}
