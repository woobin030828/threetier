package com.app.threetier.service;

import com.app.threetier.domain.dto.PostMemberDTO;
import com.app.threetier.domain.vo.PostVO;

import java.util.List;

public interface PostService {
    public void writePost(PostVO postVO);
    public void updatePost(PostVO postVO);
    public void deletePost(Long id);
    public void updatePostReadCount(Long id);
    public PostMemberDTO selectPost(Long id);
    public List<PostMemberDTO> selectAllPost();

}
