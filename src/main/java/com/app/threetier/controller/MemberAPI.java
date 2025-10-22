package com.app.threetier.controller;

import com.app.threetier.domain.dto.ApiResonseDTO;
import com.app.threetier.domain.dto.MemberResponseDTO;
import com.app.threetier.domain.vo.MemberVO;
import com.app.threetier.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/members/*")
@RequiredArgsConstructor
public class MemberAPI {
    private final MemberService memberService;

    @GetMapping("exist-email")
    public ResponseEntity<ApiResonseDTO> existMemberEmail(String memberEmail) {
        boolean isExist = memberService.existMemberEmail(memberEmail);
        String message = isExist ? "이메일이 중복되었습니다." : "이메일이 사용 가능합니다.";
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of(message, isExist));
    }

    @PostMapping("register")
    public ResponseEntity<ApiResonseDTO> register(MemberVO memberVO) {
        memberService.register(memberVO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResonseDTO.of("회원가입 완료", true));
    }

    @PostMapping("login")
    public ResponseEntity<ApiResonseDTO> login(MemberVO memberVO) {
        MemberResponseDTO memberResponse = memberService.login(memberVO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("로그인 성공", memberResponse));
    }

    @DeleteMapping("withdraw")
    public ResponseEntity<ApiResonseDTO> withdraw(Long id) {
        memberService.withdraw(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("탈퇴 완료", true));
    }


    @PutMapping("modify")
    public ResponseEntity<ApiResonseDTO> modify(MemberVO memberVO) {
        MemberResponseDTO modifiedMember = memberService.modify(memberVO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("회원 정보 수정 완료", modifiedMember));
    }

}
