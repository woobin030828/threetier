package com.app.threetier.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
@Schema(description = "회원 정보")
public class MemberVO {
    @Schema(description = "회원 고유 번호", required = true, example = "1")
    private Long id;
    @Schema(description = "회원 이메일", required = true, example = "world-tree__@naver.com")
    private String memberEmail;
    @Schema(description = "회원 비밀번호", required = true, example = "%$#@#@#!#!%$$#%^")
    private String memberPassword;
    @Schema(description = "회원 이름", required = true, example = "최우빈")
    private String memberName;
}
