package com.app.threetier.mapper;

import com.app.threetier.domain.dto.PostMemberDTO;
import com.app.threetier.domain.vo.MemberVO;
import com.app.threetier.domain.vo.PostVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;


@Mapper
public interface PostMapper {
    public Long insert(PostVO postVO);
    public Optional<PostMemberDTO> select(Long id);
    public List<PostMemberDTO> selectAll();
    public void update(PostVO postVO);
    public void delete(Long id);
    public void updatePostReadCount(Long id);
}
