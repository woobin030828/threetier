package com.app.threetier.repository;

import com.app.threetier.domain.dto.PostMemberDTO;
import com.app.threetier.domain.vo.PostVO;
import com.app.threetier.exception.PostExecption;
import com.app.threetier.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PostDAO {
    private final PostMapper postMapper;

    public Long writePost(PostVO postVO){
        postMapper.insert(postVO);
        return postVO.getId();
    }
    public void updatePostReadCount(Long id){
        postMapper.updatePostReadCount(id);
    }
    public void deletePost(Long id){
        postMapper.delete(id);
    }

    public Optional<PostMemberDTO> selectPostById(Long id){
        return postMapper.select(id);
    }
    public List<PostMemberDTO> selectAllPost(){
        return postMapper.selectAll();
    }
    public void updatePost(PostVO postVO){
        postMapper.update(postVO);
    }

}
