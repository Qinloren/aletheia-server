package com.zeeyeh.aletheia.user.model.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关注数事件
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FollowCountEvent {

    /**
     * 关注者Id
     */
    private Long followerId;

    /**
     * 被关注者Id
     */
    private Long followeeId;

    /**
     * 关注动作
     */
    private Action action;

    /**
     * 关注动作
     */
    public static enum Action {
        FOLLOW,
        UNFOLLOW
    }
}
