package com.zeeyeh.aletheia.auth.model.vo;

import com.zeeyeh.aletheia.auth.api.model.vo.UserInfoVo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResultVo {
    private String accessToken;
    private String refreshToken;
    private UserInfoVo userInfo;
}
