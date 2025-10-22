package com.app.threetier.service;

import com.app.threetier.domain.dto.MemberResponseDTO;
import com.app.threetier.domain.vo.MemberVO;

import java.util.Optional;

public interface MemberService {
    public boolean existMemberEmail(String memberEmail);
    public void register(MemberVO memberVO);
    public MemberResponseDTO login(MemberVO memberVO);
    public MemberResponseDTO modify(MemberVO memberVO);
    public void withdraw(Long id);
}
