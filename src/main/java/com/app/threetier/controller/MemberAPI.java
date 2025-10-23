package com.app.threetier.controller;

import com.app.threetier.domain.dto.ApiResonseDTO;
import com.app.threetier.domain.dto.MemberResponseDTO;
import com.app.threetier.domain.vo.MemberVO;
import com.app.threetier.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/members/*")
@RequiredArgsConstructor
public class MemberAPI {
    private final MemberService memberService;

    @Operation(summary = "이메일 중복 확인", description = "이메일을 중복 확인해서 결과를 알려주는 서비스")
    @ApiResponse(responseCode = "200", description = "이메일 중복 확인")
    @GetMapping("exist-email")
    public ResponseEntity<ApiResonseDTO> existMemberEmail(@RequestBody Map<String, String> requestBody) {
        boolean isExist = memberService.existMemberEmail(requestBody.get("memberEmail"));
        String message = isExist ? "이메일이 중복되었습니다." : "이메일이 사용 가능합니다.";
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of(message, isExist));
    }

    @Operation(summary = "회원가입", description = "회원가입을 할 수 있는 API")
    @ApiResponse(responseCode = "201", description = "회원가입 성공")
    @PostMapping("register")
    public ResponseEntity<ApiResonseDTO> register(@RequestBody MemberVO memberVO) {
        memberService.register(memberVO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResonseDTO.of("회원가입 완료", true));
    }

    @Operation(summary = "로그인", description = "로그인을 할 수 있는 API")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "로그인 성공"),
            @ApiResponse(responseCode = "403", description = "로그인 실패")
    })
    @PostMapping("login")
    public ResponseEntity<ApiResonseDTO> login(@RequestBody MemberVO memberVO) {
        MemberResponseDTO memberResponse = memberService.login(memberVO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("로그인 성공", memberResponse));
    }

    @Operation(summary = "회원탈퇴", description = "회원 탈퇴를 하는 API")
    @ApiResponse(responseCode = "409", description = "회원탈퇴 성공")
    @DeleteMapping("withdraw")
    public ResponseEntity<ApiResonseDTO> withdraw(@RequestBody Long id) {
        memberService.withdraw(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("탈퇴 완료", true));
    }


    @PutMapping("modify")
    public ResponseEntity<ApiResonseDTO> modify(@RequestBody MemberVO memberVO) {
        MemberResponseDTO modifiedMember = memberService.modify(memberVO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResonseDTO.of("회원 정보 수정 완료", modifiedMember));
    }

}
