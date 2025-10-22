package com.app.threetier.service;

import com.app.threetier.domain.dto.MemberResponseDTO;
import com.app.threetier.domain.vo.MemberVO;
import com.app.threetier.exception.MemberException;
import com.app.threetier.repository.MemberDAO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Member;
import java.util.Optional;

@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
@Slf4j
public class MemberServiceImpl implements MemberService {
    private final MemberDAO memberDAO;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(MemberVO memberVO) {
        String encodedPassword = passwordEncoder.encode(memberVO.getMemberPassword());
        memberVO.setMemberPassword(encodedPassword);
        memberDAO.save(memberVO);
    }

    @Override
    public boolean existMemberEmail(String memberEmail){
        return memberDAO.existMemberEmail(memberEmail);
    }

    @Override
    public MemberResponseDTO login(MemberVO memberVO) {
        MemberResponseDTO memberResponse = new MemberResponseDTO();
        MemberVO foundMember = new MemberVO();
        Long id = 0L;

        if(!memberDAO.existMemberEmail(memberVO.getMemberEmail())) {
            throw new MemberException("이메일이 존재하지 않습니다.");
        }
        id = memberDAO.findIdByMemberEmail(memberVO.getMemberEmail());

        foundMember = memberDAO.findMemberById(id).orElseThrow(() -> new MemberException("유저를 찾을 수 없습니다"));

        if(!passwordEncoder.matches(memberVO.getMemberPassword(), foundMember.getMemberPassword())){
            throw new MemberException("비밀번호가 일치하지 않습니다");
        }

        memberResponse = new MemberResponseDTO(foundMember);
        return memberResponse;
    }
    @Override
    public MemberResponseDTO modify(MemberVO memberVO) {
        String encodedPassword = passwordEncoder.encode(memberVO.getMemberPassword());

        MemberVO foundMember = memberDAO.findMemberById(memberVO.getId()).orElseThrow(() -> new MemberException("유저를 찾을 수 없습니다."));
        memberVO.setMemberPassword(encodedPassword);
        memberDAO.updateByMember(memberVO);

        return new MemberResponseDTO(foundMember);

    }

    @Override
    public void withdraw(Long id) {
        memberDAO.deleteByid(id);
    }
}
