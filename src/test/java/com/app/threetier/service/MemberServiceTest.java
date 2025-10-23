package com.app.threetier.service;

import com.app.threetier.domain.dto.MemberResponseDTO;
import com.app.threetier.domain.vo.MemberVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class MemberServiceTest {
    @Autowired
    private MemberService memberService;

    @Test
    public void testExistMemberEmail() {
        String memberEmail = "world-tree__1023@naver.com";
        boolean isExist = memberService.existMemberEmail(memberEmail);
        String message = isExist ? "이메일이 중복되었습니다." : "이메일이 사용 가능합니다.";

        log.info("isExist: {}, message: {}", isExist, message);
    }

    @Test
    public void testRegister() {
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("test789@gmail.com");
        memberVO.setMemberPassword("1234");
        memberVO.setMemberName("이순신");

        memberService.register(memberVO);
    }

    @Test
    public void findMemberByMember() {
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("world-tree__789@naver.com");
        memberVO.setMemberPassword("a4810624!?~");
        memberVO.setMemberName("최우빈");
        memberService.register(memberVO);
    }

    @Test
    public void loginTest(){
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("world-tree__789@naver.com");
        memberVO.setMemberPassword("a4810624!?~");
        memberVO.setMemberName("최우빈");
        MemberResponseDTO foundMember = memberService.login(memberVO);
        log.info("foundMember: {}", foundMember);
    }
}
