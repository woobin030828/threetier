package com.app.threetier.dao;

import com.app.threetier.domain.vo.MemberVO;
import com.app.threetier.repository.MemberDAO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class MemberDAOTests {

    @Autowired
    private MemberDAO memberDAO;

    @Test
    public void register(MemberVO memberVO) {
        memberDAO.save(memberVO);
    }

    @Test
    public void existMemberEmail() {
        log.info("existMemberEmail: {}", memberDAO.existMemberEmail("fpqk33@naver.com"));
    }

    @Test
    public void findMemberById(){
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("world-tree__@naver.com");
        memberVO.setMemberPassword("a4810624!?~");
        memberVO.setMemberName("최우빈");

//        log.info("memberVO: {}", memberDAO.findMemberByMember(memberVO));
    }

}
