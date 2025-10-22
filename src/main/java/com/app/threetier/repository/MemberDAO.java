package com.app.threetier.repository;

import com.app.threetier.domain.vo.MemberVO;
import com.app.threetier.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MemberDAO {
    private final MemberMapper memberMapper;

    public void save(MemberVO memberVO) {
        memberMapper.insert(memberVO);
    }

    public boolean existMemberEmail(String memberEmail) {
        return memberMapper.exsistEmail(memberEmail);
    }

    public Optional<MemberVO> findMemberById(Long id) {
        return memberMapper.select(id);
    }

    public Long findIdByMemberEmail(String memberEmail) {
        return memberMapper.selectIdByMemberEmail(memberEmail);
    }

    public Optional<MemberVO> findMemberByMemberEmailAndMemberPassword(MemberVO memberVO) {
        return memberMapper.selectMemberByMemberEmailAndMemberPassword(memberVO);
    }

    public void updateByMember(MemberVO memberVO) {
        memberMapper.update(memberVO);
    }

    public void deleteByid(Long id) {
        memberMapper.delete(id);
    }

}
