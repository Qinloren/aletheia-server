package com.zeeyeh.aletheia.user.service.impl;

import com.zeeyeh.aletheia.user.model.entity.User;
import com.zeeyeh.aletheia.user.model.entity.UserProfile;
import com.zeeyeh.aletheia.user.model.entity.UserSecurity;
import com.zeeyeh.aletheia.user.model.vo.InternalUserInfoVo;
import com.zeeyeh.aletheia.user.service.InternalUserService;
import com.zeeyeh.aletheia.user.service.UserProfileService;
import com.zeeyeh.aletheia.user.service.UserSecurityService;
import com.zeeyeh.aletheia.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class InternalUserServiceImpl implements InternalUserService {
    private final UserService userService;
    private final UserProfileService userProfileService;
    private final UserSecurityService userSecurityService;

    public InternalUserServiceImpl(UserService userService, UserProfileService userProfileService, UserSecurityService userSecurityService) {
        this.userService = userService;
        this.userProfileService = userProfileService;
        this.userSecurityService = userSecurityService;
    }

    @Override
    public InternalUserInfoVo byAccount(String account) {
        User user = userService.queryChain()
                .eq(User::getUsername, account)
                .one();
        if (user == null) {
            return null;
        }
        return buildInternalUserInfoVo(user);
    }

    @Override
    public InternalUserInfoVo byMobile(String mobile) {
        User user = userService.queryChain()
                .eq(User::getMobile, mobile)
                .one();
        if (user == null) {
            return null;
        }
        return buildInternalUserInfoVo(user);
    }

    @Override
    public InternalUserInfoVo byEmail(String email) {
        User user = userService.queryChain()
                .eq(User::getEmail, email)
                .one();
        if (user == null) {
            return null;
        }
        return buildInternalUserInfoVo(user);
    }

    private InternalUserInfoVo buildInternalUserInfoVo(User user) {
        UserProfile profile = userProfileService.queryChain()
                .eq(UserProfile::getUserId, user.getId())
                .one();
        UserSecurity security = userSecurityService.queryChain()
                .eq(UserSecurity::getUserId, user.getId())
                .one();
        return InternalUserInfoVo.builder()
                .user(user)
                .profile(profile)
                .security(security)
                .build();
    }
}
