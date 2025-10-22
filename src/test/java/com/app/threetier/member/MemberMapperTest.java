package com.app.threetier.member;

import com.app.threetier.mapper.MemberMapper;
import com.app.threetier.domain.vo.MemberVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class MemberMapperTest {
    @Autowired
    private MemberMapper memberMapper;

    @Test
    public void testInsert() {
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("world-tree__@naver.com");
        memberVO.setMemberPassword("a4810624!?~");
        memberVO.setMemberName("최우빈");

        memberMapper.insert(memberVO);
    }

    @Test
    public void testExsistEmail() {
        log.info("result: {}", memberMapper.exsistEmail("world-tree__@naver.com"));
    }

}
