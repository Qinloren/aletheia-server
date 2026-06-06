package com.zeeyeh.aletheia.notice.model.entity;

/**
 * 通知缓存key构建器
 */
public interface NoticeCacheKeys {
    String NOTICE = "notice:";
    String NOTICE_TEMPLATE_ID = "notice:template:id:";
    String NOTICE_TEMPLATE_CODE = "notice:template:id:";
    String NOTICE_USER = "notice:user:";
    String NOTICE_USER_UNREAD = "notice:user:unread:";

    static String noticeKey(Long noticeId) {
        return NOTICE + noticeId;
    }
    static String noticeTemplateIdKey(Long templateId) {
        return NOTICE_TEMPLATE_ID + templateId;
    }
    static String noticeTemplateCodeKey(String templateCode) {
        return NOTICE_TEMPLATE_CODE + templateCode;
    }
    static String noticeUserKey(Long noticeId) {
        return NOTICE_USER + noticeId;
    }
    static String noticeUserUnreadKey(Long userId) {
        return NOTICE_USER_UNREAD + userId;
    }
}
